package com.nemo.ai

import android.content.Context
import android.content.SharedPreferences

object Cfg {
    fun p(c: Context): SharedPreferences = c.getSharedPreferences("nemo", Context.MODE_PRIVATE)
    val defaults = mapOf("subject" to "all", "level" to "JEE and CBSE", "len" to "clear and complete, about 100-150 words (more for multi-step problems)",
        "lang" to "en-IN", "size" to "1", "sound" to "on", "voice" to "wake", "speed" to "smart", "pattern" to "hex",
        "format" to "pdf", "mode" to "chill", "persona" to "jovial", "emoji" to "lots", "vspeed" to "1", "nick" to "vats",
        "brief" to "06:30", "classrem" to "on", "tiruppavai" to "on", "festrem" to "on", "alvarrem" to "on", "alvarday" to "on")
    val rows: List<Triple<String, String, List<Pair<String, String>>>> = listOf(
        Triple("Mode", "mode", listOf("Chill 😎" to "chill", "Study 📚" to "study")),
        Triple("Personality", "persona", listOf("Jovial 😄" to "jovial", "Witty 😏" to "witty", "Hype 🔥" to "hype", "Calm 🧘" to "calm")),
        Triple("Emojis", "emoji", listOf("Few" to "few", "Lots 😊" to "lots", "Max 🤩" to "max")),
        Triple("Call me", "nick", listOf("vats" to "vats", "sir" to "sir", "bro" to "bro", "boss" to "boss", "champ" to "champ")),
        Triple("Subject", "subject", listOf("All" to "all", "Physics" to "Physics", "Chemistry" to "Chemistry", "Maths" to "Mathematics")),
        Triple("Exam", "level", listOf("JEE" to "JEE Main/Advanced", "CBSE" to "CBSE boards", "Both" to "JEE and CBSE")),
        Triple("Answers", "len", listOf("Short" to "under 80 words", "Standard" to "clear and complete, about 100-150 words (more for multi-step problems)", "Detailed" to "detailed, step by step, up to 250 words")),
        Triple("Answer as", "format", listOf("PDF" to "pdf", "Picture" to "picture", "Chat only" to "chat")),
        Triple("Language", "lang", listOf("English" to "en-IN", "தமிழ்" to "ta-IN", "हिन्दी" to "hi-IN", "Tanglish" to "tanglish")),
        Triple("Ball size", "size", listOf("S" to "0.75", "M" to "1", "L" to "1.3")),
        Triple("Voice speed", "vspeed", listOf("Slow" to "0.85", "Normal" to "1", "Fast" to "1.2")),
        Triple("Voice replies", "sound", listOf("On" to "on", "Off" to "off")),
        Triple("Voice mode", "voice", listOf("Wake word" to "wake", "Tap to talk" to "tap")),
        Triple("Answer speed", "speed", listOf("Fast" to "fast", "Smart" to "smart")),
        Triple("Morning brief", "brief", listOf("Off" to "off", "6:00 AM" to "06:00", "6:30 AM" to "06:30", "7:00 AM" to "07:00")),
        Triple("Class reminders", "classrem", listOf("On" to "on", "Off" to "off")),
        Triple("Tiruppavai (Margazhi)", "tiruppavai", listOf("On" to "on", "Off" to "off")),
        Triple("Festival and Ekadashi", "festrem", listOf("On" to "on", "Off" to "off")),
        Triple("Alvar star days", "alvarrem", listOf("On" to "on", "Off" to "off")),
        Triple("Alvar of the day", "alvarday", listOf("On" to "on", "Off" to "off"))
    )
    fun get(c: Context, k: String): String = p(c).getString(k, defaults[k]) ?: defaults[k]!!
    fun color(c: Context): Int = p(c).getInt("color", 0xFF4F7CFF.toInt())
    fun color2(c: Context): Int = p(c).getInt("color2", 0)
    fun glow(c: Context): Float = p(c).getInt("glow", 70) / 100f
}

fun mixColor(a: Int, b: Int, t: Float): Int = android.graphics.Color.rgb(
    (android.graphics.Color.red(a) * (1 - t) + android.graphics.Color.red(b) * t).toInt(),
    (android.graphics.Color.green(a) * (1 - t) + android.graphics.Color.green(b) * t).toInt(),
    (android.graphics.Color.blue(a) * (1 - t) + android.graphics.Color.blue(b) * t).toInt())
