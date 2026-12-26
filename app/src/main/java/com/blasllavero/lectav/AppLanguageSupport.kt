/*
 * LECTAV — independent UI language and course content language.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import java.util.Locale

internal object AppLanguageSupport {
    private val supported = mapOf(
        "en" to "English",
        "ca" to "Català",
        "es" to "Español",
        "fr" to "Français",
        "pt" to "Português",
        "de" to "Deutsch",
        "ar" to "العربية",
        "hi" to "हिन्दी",
        "zh" to "中文",
        "ja" to "日本語"
    )

    val contentNames = CountryLanguage.names + supported

    fun languageCode(context: Context): String {
        val chosen = AppCompatDelegate.getApplicationLocales()
            .toLanguageTags().takeIf { it.isNotBlank() }
            ?.let { Locale.forLanguageTag(it.substringBefore(",")).language }
        val system = context.resources.configuration.locales
            .takeIf { !it.isEmpty }?.get(0)?.language
        val code = (chosen ?: system ?: "en").lowercase(Locale.ROOT)
        return if (code in supported) code else "en"
    }

    /** A separate course-material language, independent from the display locale.
     * "interface" preserves the behavior of older LECTAV installations. */
    fun resolveContentLanguageCode(preference:String?,interfaceCode:String):String =
        preference?.takeIf { it in contentNames } ?:
            interfaceCode.takeIf { it in supported } ?: "en"

    fun contentLanguageCode(context: Context): String {
        val chosen=context.applicationContext.getSharedPreferences(
            "lectav_generator",Context.MODE_PRIVATE
        ).getString("contentLanguageCode","interface")
        return resolveContentLanguageCode(chosen,languageCode(context))
    }

    fun selectedContentLanguage(context:Context):String =
        context.applicationContext.getSharedPreferences(
            "lectav_generator",Context.MODE_PRIVATE
        ).getString("contentLanguageCode","interface").orEmpty()
            .takeIf { it in contentNames } ?: "interface"

    fun setContentLanguage(context:Context,code:String) {
        require(code=="interface" || code in contentNames)
        check(context.applicationContext.getSharedPreferences(
            "lectav_generator",Context.MODE_PRIVATE
        ).edit().putString("contentLanguageCode",code).commit()) {
            "No s'ha pogut desar l'idioma del contingut."
        }
    }

    fun contentLanguage(context: Context): String =
        contentNames.getValue(contentLanguageCode(context))

    /** Fast-path for runtime status messages that include dynamic task names. */
    fun status(context: Context, catalan: String, english: String,
        spanish: String = english): String = when(languageCode(context)) {
        "ca" -> catalan
        "es" -> spanish
        else -> english
    }
}
