package com.alad.app.core.service

import android.content.Context
import android.graphics.PixelFormat
import android.view.GestureDetector
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import android.view.WindowManager
import android.widget.ScrollView
import android.widget.TextView
import com.alad.app.R
import kotlin.math.abs

/**
 * Two-line floating subtitle window: drag to move, pull the sides to change
 * the width, double-tap for text-only mode. Call from the main thread.
 */
class CaptionOverlayView(
    private val context: Context,
) {
    private val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    private val prefs = context.getSharedPreferences("caption_overlay", Context.MODE_PRIVATE)
    private val density = context.resources.displayMetrics.density
    private val touchSlop = ViewConfiguration.get(context).scaledTouchSlop
    private val minWidthPx = (110 * density).toInt()
    private val maxWidthPx = (720 * density).toInt()

    private val rootView = View.inflate(context, R.layout.overlay_caption, null)
    private val card: View = rootView.findViewById(R.id.overlayRoot)
    private val scroll: ScrollView = rootView.findViewById(R.id.overlayOutputScroll)
    private val outputView: TextView = rootView.findViewById(R.id.overlayOutput)

    private var caption = ""
    private var attached = false
    private var isGhostMode = false
    private val locker = TwoLineLocker()

    private val layoutParams = WindowManager.LayoutParams(
        prefs.getInt("width", (280 * density).toInt()),
        (68 * density).toInt(),
        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
        PixelFormat.TRANSLUCENT,
    ).apply {
        gravity = Gravity.TOP or Gravity.START
        x = prefs.getInt("x", 40)
        y = prefs.getInt("y", 200)
    }

    init {
        card.background?.mutate()?.alpha = CARD_ALPHA
        installBodyGestureHandler(scroll)
        rootView.findViewById<View>(R.id.overlayResizeLeft)
            .setOnTouchListener(makeEdgeResizeListener(Edge.LEFT))
        rootView.findViewById<View>(R.id.overlayResizeRight)
            .setOnTouchListener(makeEdgeResizeListener(Edge.RIGHT))
    }

    fun attach() {
        if (attached) return
        keepOnScreen()
        windowManager.addView(rootView, layoutParams)
        attached = true
        rootView.post { render() }
    }

    fun detach() {
        if (!attached) return
        windowManager.removeView(rootView)
        attached = false
    }

    fun setCaption(text: String) {
        caption = text
        render()
    }

    private fun render() {
        var text = caption.replace(Regex("\\s+"), " ")
            .replace(Regex("\\s+([،؛؟!.…,:])"), "$1")
            .trim()
        if (text.isEmpty()) text = "—"
        val width = outputView.width - outputView.paddingLeft - outputView.paddingRight
        val visible = if (width > 0) locker.update(text, outputView.paint, width) else text
        if (outputView.text.toString() == visible) return
        outputView.text = visible
        scroll.post { scroll.fullScroll(View.FOCUS_DOWN) }
    }

    /** Call after rotation or a screen size change. */
    fun onScreenChanged() {
        if (!attached) return
        keepOnScreen()
        updateWindowLayout()
        rootView.post { render() }
    }

    private fun keepOnScreen() {
        val metrics = context.resources.displayMetrics
        layoutParams.width = layoutParams.width.coerceAtMost(metrics.widthPixels)
        layoutParams.x = layoutParams.x.coerceIn(0, (metrics.widthPixels - layoutParams.width).coerceAtLeast(0))
        layoutParams.y = layoutParams.y.coerceIn(0, (metrics.heightPixels - layoutParams.height).coerceAtLeast(0))
    }

    private fun updateWindowLayout() {
        if (attached) windowManager.updateViewLayout(rootView, layoutParams)
    }

    private fun saveGeometry() {
        prefs.edit()
            .putInt("x", layoutParams.x)
            .putInt("y", layoutParams.y)
            .putInt("width", layoutParams.width)
            .apply()
    }

    private fun installBodyGestureHandler(view: View) {
        var initialX = 0
        var initialY = 0
        var touchX = 0f
        var touchY = 0f
        var dragging = false
        val detector = GestureDetector(context, object : GestureDetector.SimpleOnGestureListener() {
            override fun onDoubleTap(e: MotionEvent): Boolean {
                toggleGhostMode()
                return true
            }
        })
        view.setOnTouchListener { _, event ->
            detector.onTouchEvent(event)
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    initialX = layoutParams.x
                    initialY = layoutParams.y
                    touchX = event.rawX
                    touchY = event.rawY
                    dragging = false
                }
                MotionEvent.ACTION_MOVE -> {
                    val dx = event.rawX - touchX
                    val dy = event.rawY - touchY
                    if (dragging || abs(dx) >= touchSlop || abs(dy) >= touchSlop) {
                        dragging = true
                        layoutParams.x = initialX + dx.toInt()
                        layoutParams.y = initialY + dy.toInt()
                        updateWindowLayout()
                    }
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> if (dragging) saveGeometry()
            }
            true
        }
    }

    private fun toggleGhostMode() {
        isGhostMode = !isGhostMode
        if (isGhostMode) {
            card.background = null
            card.elevation = 0f
        } else {
            card.setBackgroundResource(R.drawable.overlay_card_bg)
            card.background?.mutate()?.alpha = CARD_ALPHA
            card.elevation = 16f * density
        }
    }

    private enum class Edge { LEFT, RIGHT }

    private fun makeEdgeResizeListener(edge: Edge): View.OnTouchListener {
        var initX = 0
        var initW = 0
        var startRawX = 0f
        return View.OnTouchListener { _, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    initX = layoutParams.x
                    initW = layoutParams.width
                    startRawX = event.rawX
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    val dx = (event.rawX - startRawX).toInt()
                    when (edge) {
                        Edge.LEFT -> {
                            val w = (initW - dx).coerceIn(minWidthPx, maxWidthPx)
                            layoutParams.x = initX + initW - w; layoutParams.width = w
                        }
                        Edge.RIGHT -> layoutParams.width = (initW + dx).coerceIn(minWidthPx, maxWidthPx)
                    }
                    updateWindowLayout()
                    render()
                    true
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    saveGeometry()
                    render()
                    true
                }
                else -> false
            }
        }
    }

    /**
     * Stateful 2-line broadcast-style subtitle locker:
     * - Words fill the bottom line one by one while the top line stays
     *   completely locked and motionless.
     * - Only when the bottom line is full and the next word does not fit
     *   does the ENTIRE bottom line promote to the top line (dropping the
     *   previous top line) and a fresh bottom line begins.
     * - Automatically repacks only if the user resizes the overlay width
     *   or the stream resets/clears.
     */
    private class TwoLineLocker {
        private var lockedTop = ""
        private var activeBottom = ""
        private var lastText = ""
        private var lastWidth = 0

        fun reset() {
            lockedTop = ""
            activeBottom = ""
            lastText = ""
            lastWidth = 0
        }

        fun update(rawText: String, paint: android.graphics.Paint, widthPx: Int): String {
            if (rawText.isEmpty() || widthPx <= 0) {
                reset()
                return rawText
            }
            val clean = rawText.replace(Regex("[\\r\\n]+"), " ")
                .replace(Regex("\\s{2,}"), " ")
                .trim()
            if (clean.isEmpty()) {
                reset()
                return ""
            }

            // Placeholder texts ("—", connecting...) should not pollute the locker.
            val isSingleTokenPlaceholder = clean == "—"
            if (isSingleTokenPlaceholder) {
                reset()
                return clean
            }

            val usableWidth = (widthPx - 4).coerceAtLeast(1).toFloat()
            val canAppend = lastWidth == widthPx &&
                lastText.isNotEmpty() &&
                clean.startsWith(lastText)

            if (canAppend) {
                val delta = clean.substring(lastText.length).trim()
                if (delta.isNotEmpty()) {
                    // If the last stream chunk continued without a leading space,
                    // attach the suffix directly to the last word before wrapping.
                    val startsWithSpace = clean.length > lastText.length &&
                        clean[lastText.length].isWhitespace()
                    if (!startsWithSpace && activeBottom.isNotEmpty()) {
                        val parts = delta.split(Regex("\\s+")).filter { it.isNotEmpty() }
                        if (parts.isNotEmpty()) {
                            val merged = activeBottom + parts[0]
                            if (paint.measureText(merged) <= usableWidth) {
                                activeBottom = merged
                            } else {
                                val lastSpace = activeBottom.lastIndexOf(' ')
                                if (lastSpace > 0) {
                                    val prefix = activeBottom.substring(0, lastSpace).trimEnd()
                                    val carryWord = activeBottom.substring(lastSpace + 1) + parts[0]
                                    lockedTop = prefix
                                    activeBottom = carryWord
                                } else {
                                    lockedTop = activeBottom
                                    activeBottom = parts[0]
                                }
                            }
                            for (i in 1 until parts.size) {
                                pushWord(parts[i], paint, usableWidth)
                            }
                        }
                    } else {
                        for (word in delta.split(Regex("\\s+")).filter { it.isNotEmpty() }) {
                            pushWord(word, paint, usableWidth)
                        }
                    }
                }
            } else {
                // Full repack (first render, clear/reset, or width resize).
                lockedTop = ""
                activeBottom = ""
                val words = clean.split(Regex("\\s+")).filter { it.isNotEmpty() }
                for (word in words) {
                    pushWord(word, paint, usableWidth)
                }
            }

            lastText = clean
            lastWidth = widthPx
            return formatOutput()
        }

        private fun pushWord(word: String, paint: android.graphics.Paint, usableWidth: Float) {
            if (activeBottom.isEmpty()) {
                activeBottom = word
                return
            }
            val candidate = "$activeBottom $word"
            if (paint.measureText(candidate) <= usableWidth) {
                activeBottom = candidate
            } else {
                // Promote the FULL completed line to the top and lock it;
                // old top line disappears completely and a fresh bottom line starts.
                lockedTop = activeBottom
                activeBottom = word
            }
        }

        private fun formatOutput(): String {
            fun withRtl(line: String): String {
                val stripped = line.removePrefix("\u200F").trim()
                if (stripped.isEmpty()) return ""
                val hasArabic = stripped.any { it in '\u0600'..'\u06FF' || it in '\u0750'..'\u077F' }
                return if (hasArabic) "\u200F$stripped" else stripped
            }
            val top = withRtl(lockedTop)
            val bottom = withRtl(activeBottom)
            return when {
                top.isEmpty() -> bottom
                bottom.isEmpty() -> top
                else -> "$top\n$bottom"
            }
        }
    }

    private companion object {
        const val CARD_ALPHA = 153 // 60%
    }
}
