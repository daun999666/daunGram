package com.exteragram.messenger.utils.ui

import android.content.Context
import org.telegram.messenger.ApplicationLoader

/** Corner radius of VovaGram dialogs, chosen by the user in Appearance. */
object VovaCorners {
    enum class Style(val dialogRadiusDp: Float) {
        COMPACT(20f),
        STANDARD(28f),
        EXPRESSIVE(36f)
    }

    private const val PREFERENCES = "VovaGramAppearance"
    private const val KEY = "dialog_corner_style"

    @Volatile
    private var cached: Style? = null

    private fun preferences() =
        ApplicationLoader.applicationContext.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)

    @JvmStatic
    fun style(): Style = cached ?: run {
        val name = preferences().getString(KEY, null)
        (Style.entries.firstOrNull { it.name == name } ?: Style.STANDARD).also { cached = it }
    }

    @JvmStatic
    fun setStyle(style: Style) {
        cached = style
        preferences().edit().putString(KEY, style.name).apply()
    }

    @JvmStatic
    fun dialogRadiusDp(): Float = style().dialogRadiusDp
}
