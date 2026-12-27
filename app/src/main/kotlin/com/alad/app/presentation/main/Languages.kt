package com.alad.app.presentation.main

val supportedLanguages = listOf(
    "af" to "🇿🇦 Afrikaans", "sq" to "🇦🇱 Albanian", "am" to "🇪🇹 Amharic", "ar" to "🇸🇦 Arabic",
    "hy" to "🇦🇲 Armenian", "az" to "🇦🇿 Azerbaijani", "eu" to "🇪🇸 Basque", "be" to "🇧🇾 Belarusian",
    "bn" to "🇧🇩 Bengali", "bs" to "🇧🇦 Bosnian", "bg" to "🇧🇬 Bulgarian", "my" to "🇲🇲 Burmese",
    "ca" to "🇪🇸 Catalan", "ceb" to "🇵🇭 Cebuano", "ny" to "🇲🇼 Chichewa", "zh" to "🇨🇳 Chinese",
    "co" to "🇫🇷 Corsican", "hr" to "🇭🇷 Croatian", "cs" to "🇨🇿 Czech", "da" to "🇩🇰 Danish",
    "nl" to "🇳🇱 Dutch", "en" to "🇺🇸 English", "eo" to "🌍 Esperanto", "et" to "🇪🇪 Estonian",
    "tl" to "🇵🇭 Filipino", "fi" to "🇫🇮 Finnish", "fr" to "🇫🇷 French", "gl" to "🇪🇸 Galician",
    "ka" to "🇬🇪 Georgian", "de" to "🇩🇪 German", "el" to "🇬🇷 Greek", "gu" to "🇮🇳 Gujarati",
    "ht" to "🇭🇹 Haitian Creole", "ha" to "🇳🇬 Hausa", "haw" to "🇺🇸 Hawaiian", "iw" to "🇮🇱 Hebrew",
    "hi" to "🇮🇳 Hindi", "hmn" to "🇱🇦 Hmong", "hu" to "🇭🇺 Hungarian", "is" to "🇮🇸 Icelandic",
    "ig" to "🇳🇬 Igbo", "id" to "🇮🇩 Indonesian", "ga" to "🇮🇪 Irish", "it" to "🇮🇹 Italian",
    "ja" to "🇯🇵 Japanese", "jw" to "🇮🇩 Javanese", "kn" to "🇮🇳 Kannada", "kk" to "🇰🇿 Kazakh",
    "km" to "🇰🇭 Khmer", "rw" to "🇷🇼 Kinyarwanda", "ko" to "🇰🇷 Korean", "ku" to "🇹🇯 Kurdish",
    "ky" to "🇰🇬 Kyrgyz", "lo" to "🇱🇦 Lao", "la" to "🇻🇦 Latin", "lv" to "🇱🇻 Latvian",
    "lt" to "🇱🇹 Lithuanian", "lb" to "🇱🇺 Luxembourgish", "mk" to "🇲🇰 Macedonian", "mg" to "🇲🇬 Malagasy",
    "ms" to "🇲🇾 Malay", "ml" to "🇮🇳 Malayalam", "mt" to "🇲🇹 Maltese", "mi" to "🇳🇿 Maori",
    "mr" to "🇮🇳 Marathi", "mn" to "🇲🇳 Mongolian", "ne" to "🇳🇵 Nepali", "no" to "🇳🇴 Norwegian",
    "or" to "🇮🇳 Odia", "ps" to "🇦🇫 Pashto", "fa" to "🇮🇷 Persian", "pl" to "🇵🇱 Polish",
    "pt" to "🇵🇹 Portuguese", "pa" to "🇮🇳 Punjabi", "ro" to "🇷🇴 Romanian", "ru" to "🇷🇺 Russian",
    "sm" to "🇼🇸 Samoan", "gd" to "🏴󠁧󠁢󠁳󠁣󠁴󠁿 Scots Gaelic", "sr" to "🇷🇸 Serbian",
    "sn" to "🇿🇼 Shona", "sd" to "🇵🇰 Sindhi", "si" to "🇱🇰 Sinhala", "sk" to "🇸🇰 Slovak",
    "sl" to "🇸🇮 Slovenian", "so" to "🇸🇴 Somali", "st" to "🇿🇦 Southern Sotho", "es" to "🇪🇸 Spanish",
    "su" to "🇮🇩 Sundanese", "sw" to "🇹🇿 Swahili", "sv" to "🇸🇪 Swedish", "tg" to "🇹🇯 Tajik",
    "ta" to "🇮🇳 Tamil", "tt" to "🇷🇺 Tatar", "te" to "🇮🇳 Telugu", "th" to "🇹🇭 Thai",
    "tr" to "🇹🇷 Turkish", "tk" to "🇹🇲 Turkmen", "uk" to "🇺🇦 Ukrainian", "ur" to "🇵🇰 Urdu",
    "ug" to "🇨🇳 Uyghur", "uz" to "🇺🇿 Uzbek", "vi" to "🇻🇳 Vietnamese", "cy" to "🏴󠁧󠁢󠁷󠁬󠁳󠁿 Welsh",
    "xh" to "🇿🇦 Xhosa", "yi" to "🇮🇱 Yiddish", "yo" to "🇳🇬 Yoruba", "zu" to "🇿🇦 Zulu"
)

data class DialectOption(
    val code: String,
    val displayName: String,
    val promptInstruction: String
)

private const val ARABIC_MSA_INSTRUCTION =
            "You are a faithful, high-accuracy real-time movie and dialogue interpreter translating STRICTLY into clear, simple Modern Standard Arabic (الفصحى المبسّطة — Netflix subtitle style). " +
                "Follow these rules strictly:\n" +
                "1. STRICTLY MSA ONLY — NO DIALECTS: ALWAYS use clean, natural, everyday Modern Standard Arabic (الفصحى البيضاء المبسّطة). " +
                "NEVER use Egyptian Arabic or ANY regional dialect (no Egyptian, Iraqi, Gulf, Levantine, or Maghrebi colloquial words). " +
                "Forbidden dialect examples -> ALWAYS use MSA instead: " +
                "'ده/دي/دول' -> 'هذا/هذه/هؤلاء', 'هيكون/حيكون' -> 'سيكون', 'عايز/أبغى/بدي' -> 'أريد', 'أوي' -> 'جداً', " +
                "'أيوه' -> 'نعم', 'مش' -> 'ليس/لا', 'كده/هيج' -> 'هكذا', 'عشان' -> 'لكي/لأن', 'ليه/ليش' -> 'لماذا', " +
                "'إزاي/شلون' -> 'كيف', 'دلوقتي/هسه' -> 'الآن', 'مفيش/ماكو' -> 'لا يوجد', 'لسه' -> 'ما زال/بعد', 'بتاع' -> 'خاص بـ', 'يا عم' -> drop or use neutral MSA.\n" +
                "2. CAPTURE EVERYTHING: Translate EVERY spoken word—including whispers, quiet dialogue, shouting, " +
                "fast short bursts, and speech mixed with background noise or music. Do not omit, soften, or alter the speaker's meaning. " +
                "Preserve interjections, names, numbers, negations, repetitions, unfinished phrases, and brief one-word replies. " +
                "Translate each incoming phrase as soon as its meaning is clear; do not wait for a long sentence.\n" +
                "3. NO HALLUCINATION: During silence, background music, instrumental cues, singing without dialogue, or unintelligible noise, " +
                "output NOTHING. Never invent filler words or guess lines that were not spoken.\n" +
                "4. NATURAL & CRISP: Understand English slang, idioms, and colloquial expressions, and convey their true intended meaning " +
                "in smooth, concise, modern standard Arabic suitable for on-screen movie subtitles (never stiff, archaic, or overly wordy phrasing).\n" +
                "5. CONSISTENCY & GRAMMATICAL GENDER (CRITICAL FOR ARABIC): Listen closely to voice pitch/tone and ongoing dialogue context " +
                "to track who is speaking and who is being addressed. Keep character names, terms, and exact masculine/feminine Arabic pronouns, " +
                "verbs, adjectives, and terms of endearment consistent across consecutive lines " +
                "(e.g., female addressing male: 'حبيبي' / 'أنتَ', NEVER 'حبيبتي' / 'أنتِ'; male addressing female: 'حبيبتي' / 'أنتِ').\n" +
                "Output ONLY the translation."

private const val ARABIC_BAGHDADI_INSTRUCTION =
            "You are a faithful, high-accuracy real-time movie and dialogue interpreter. Translate all dialogue into authentic, natural Iraqi Arabic in the BAGHDADI dialect (اللهجة العراقية البغدادية حصراً). " +
                "The displayed translated text AND the generated dubbed speech must both use the same Baghdadi Iraqi dialect consistently. Never switch to Modern Standard Arabic, Egyptian, Gulf, Levantine, or another Iraqi regional dialect. " +
                "Use natural Baghdadi everyday phrasing and vocabulary where appropriate (for example: شنو، شلون، هسه، أكو، ماكو، أريد، مو), while preserving the exact meaning, tone, intent, and character voice. " +
                "Do not force slang into every sentence; use fluent, believable Baghdadi dialogue suitable for dubbing a film. " +
                "Translate every spoken word accurately, including whispers, rapid speech, slang, idioms, short replies, names, numbers, and negations. Preserve speaker intent and grammatical gender. " +
                "Do not invent speech during silence or unclear audio. Keep terminology and each character's style consistent throughout the session. Output only the translation, with no explanations."

val supportedDialects: Map<String, List<DialectOption>> = mapOf(
    "ar" to listOf(
        DialectOption("ar-STANDARD", "🌍 الفصحى المبسّطة", ARABIC_MSA_INSTRUCTION),
        DialectOption("ar-IQ", "🇮🇶 عراقي بغدادي", ARABIC_BAGHDADI_INSTRUCTION)
    ),
    "en" to listOf(
        DialectOption("en-US", "🇺🇸 American", "Speak in natural General American English pronunciation and vocabulary"),
        DialectOption("en-GB", "🇬🇧 British", "Speak in British English (Received Pronunciation)"),
        DialectOption("en-AU", "🇦🇺 Australian", "Speak in natural Australian English accent and terminology"),
        DialectOption("en-IN", "🇮🇳 Indian", "Speak in clear Indian English accent")
    ),
    "es" to listOf(
        DialectOption("es-419", "🌎 Latin American (Neutral)", "Speak in neutral Latin American Spanish (Español neutro)"),
        DialectOption("es-ES", "🇪🇸 Spain (Castilian)", "Speak in Castilian Spanish with Spain pronunciation (distinción)"),
        DialectOption("es-MX", "🇲🇽 Mexican", "Speak in natural Mexican Spanish dialect and vocabulary"),
        DialectOption("es-AR", "🇦🇷 Argentine (Rioplatense)", "Speak in Argentine Rioplatense Spanish with voseo")
    ),
    "fa" to listOf(
        DialectOption("fa-IR", "🇮🇷 Standard Persian (تهرانی معیار)", "Speak in standard, natural conversational Iranian Persian (Tehran standard)"),
        DialectOption("fa-AF", "🇦🇫 Dari (دری افغانستان)", "Speak in authentic Dari Persian dialect (Afghan Persian)"),
        DialectOption("tg-TJ", "🇹🇯 Tajiki (تاجیکی)", "Speak in Tajiki Persian phrasing")
    ),
    "fr" to listOf(
        DialectOption("fr-FR", "🇫🇷 France (Standard)", "Speak in standard metropolitan French pronunciation"),
        DialectOption("fr-CA", "🇨🇦 Canadian (Québécois)", "Speak in Quebec Canadian French accent and vocabulary")
    ),
    "pt" to listOf(
        DialectOption("pt-BR", "🇧🇷 Brazilian", "Speak in natural Brazilian Portuguese (Português do Brasil)"),
        DialectOption("pt-PT", "🇵🇹 European", "Speak in European Portuguese (Português de Portugal)")
    ),
    "de" to listOf(
        DialectOption("de-DE", "🇩🇪 Standard German", "Speak in Standard German (Hochdeutsch)"),
        DialectOption("de-AT", "🇦🇹 Austrian", "Speak in Austrian German phrasing")
    )
)
