// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

// Derived from Unicode CLDR 49 supplemental/territoryInfo.json, languagePopulation.
// Highest populationPercent (including second languages), official status breaks ties.
// https://github.com/unicode-org/cldr-json — see assets/UNICODE-LICENSE.txt
internal object CountryLanguage {
    val names = mapOf(
        "en" to "English",
        "ca" to "Catalan",
        "ar" to "Arabic",
        "fa" to "Persian",
        "sq" to "Albanian",
        "hy" to "Armenian",
        "pt" to "Portuguese",
        "es" to "Spanish",
        "sm" to "Samoan",
        "de" to "German",
        "nl" to "Dutch",
        "sv" to "Swedish",
        "az" to "Azerbaijani",
        "bs" to "Bosnian",
        "bn" to "Bangla",
        "mos" to "Mossi",
        "bg" to "Bulgarian",
        "rn" to "Rundi",
        "fr" to "French",
        "ms" to "Malay",
        "pap" to "Papiamento",
        "dz" to "Dzongkha",
        "no" to "Norwegian",
        "ru" to "Russian",
        "ms-Arab" to "Malay (Arabic script)",
        "sg" to "Sango",
        "zh" to "Chinese",
        "kea" to "Kabuverdianu",
        "el" to "Greek",
        "cs" to "Czech",
        "da" to "Danish",
        "arq" to "Algerian Arabic",
        "et" to "Estonian",
        "ti" to "Tigrinya",
        "fi" to "Finnish",
        "fo" to "Faroese",
        "ka" to "Georgian",
        "ak" to "Akan",
        "kl" to "Kalaallisut",
        "zh-Hant" to "Traditional Chinese",
        "hr" to "Croatian",
        "ht" to "Haitian Creole",
        "hu" to "Hungarian",
        "id" to "Indonesian",
        "he" to "Hebrew",
        "hi" to "Hindi",
        "is" to "Icelandic",
        "it" to "Italian",
        "ja" to "Japanese",
        "sw" to "Swahili",
        "ky" to "Kyrgyz",
        "km" to "Khmer",
        "ko" to "Korean",
        "lo" to "Lao",
        "apc" to "Levantine Arabic",
        "si" to "Sinhala",
        "st" to "Southern Sotho",
        "lt" to "Lithuanian",
        "lv" to "Latvian",
        "ary" to "Moroccan Arabic",
        "ro" to "Romanian",
        "sr-Latn" to "Serbian (Latin script)",
        "mg" to "Malagasy",
        "mk" to "Macedonian",
        "bm" to "Bambara",
        "my" to "Burmese",
        "mn" to "Mongolian",
        "mey" to "Hassaniya Arabic",
        "mt" to "Maltese",
        "mfe" to "Morisyen",
        "dv" to "Divehi",
        "af" to "Afrikaans",
        "ha" to "Hausa",
        "nb" to "Norwegian Bokmål",
        "ne" to "Nepali",
        "tpi" to "Tok Pisin",
        "ur" to "Urdu",
        "pl" to "Polish",
        "pau" to "Palauan",
        "gn" to "Guarani",
        "sr" to "Serbian",
        "rw" to "Kinyarwanda",
        "crs" to "Seselwa Creole French",
        "sl" to "Slovenian",
        "sk" to "Slovak",
        "kri" to "Krio",
        "wo" to "Wolof",
        "so" to "Somali",
        "th" to "Thai",
        "tg" to "Tajik",
        "tkl" to "Tokelauan",
        "tk" to "Turkmen",
        "to" to "Tongan",
        "tr" to "Turkish",
        "tvl" to "Tuvalu",
        "uk" to "Ukrainian",
        "uz" to "Uzbek",
        "vi" to "Vietnamese",
        "bi" to "Bislama",
        "swb" to "Comorian",
        "bem" to "Bemba",
        "sn" to "Shona"
    )

    private val byCountry = buildMap<String,String> {
        fun add(language:String, countries:String) {
            countries.split(' ').forEach { put(it,language) }
        }
        add("en", "AG AI AU BB BE BM BS BW BZ CA CK CX DM ET FJ FK FM GB GD GG GI GM GS GU GY IE IM IO JE JM KI KN KY LC LR MH MP MS MW NF NG NR NU NZ PH PN SB SG SH SS SX SZ TC TT UM US VC VG VI ZA")
        add("ca", "AD")
        add("ar", "AE BH EG EH IQ JO KM KW LY OM PS QA SA SD TD TN YE")
        add("fa", "AF IR")
        add("sq", "AL XK")
        add("hy", "AM")
        add("pt", "AO BR GW MZ PT ST TL")
        add("es", "AR BO CL CO CR CU DO EC ES GQ GT HN MX NI PA PE PR SV UY VE")
        add("sm", "AS WS")
        add("de", "AT CH DE LI")
        add("nl", "AW NL SR")
        add("sv", "AX SE")
        add("az", "AZ")
        add("bs", "BA")
        add("bn", "BD")
        add("mos", "BF")
        add("bg", "BG")
        add("rn", "BI")
        add("fr", "BJ BL CD CG CI CM DJ FR GA GF GN GP LU MC MF MQ NC PF PM RE TF TG WF")
        add("ms", "BN MY")
        add("pap", "BQ CW")
        add("dz", "BT")
        add("no", "BV")
        add("ru", "BY KZ RU")
        add("ms-Arab", "CC")
        add("sg", "CF")
        add("zh", "CN")
        add("kea", "CV")
        add("el", "CY GR")
        add("cs", "CZ")
        add("da", "DK")
        add("arq", "DZ")
        add("et", "EE")
        add("ti", "ER")
        add("fi", "FI")
        add("fo", "FO")
        add("ka", "GE")
        add("ak", "GH")
        add("kl", "GL")
        add("zh-Hant", "HK MO TW")
        add("hr", "HR")
        add("ht", "HT")
        add("hu", "HU")
        add("id", "ID")
        add("he", "IL")
        add("hi", "IN")
        add("is", "IS")
        add("it", "IT SM VA")
        add("ja", "JP")
        add("sw", "KE TZ UG")
        add("ky", "KG")
        add("km", "KH")
        add("ko", "KP KR")
        add("lo", "LA")
        add("apc", "LB SY")
        add("si", "LK")
        add("st", "LS")
        add("lt", "LT")
        add("lv", "LV")
        add("ary", "MA")
        add("ro", "MD RO")
        add("sr-Latn", "ME")
        add("mg", "MG")
        add("mk", "MK")
        add("bm", "ML")
        add("my", "MM")
        add("mn", "MN")
        add("mey", "MR")
        add("mt", "MT")
        add("mfe", "MU")
        add("dv", "MV")
        add("af", "NA")
        add("ha", "NE")
        add("nb", "NO")
        add("ne", "NP")
        add("tpi", "PG")
        add("ur", "PK")
        add("pl", "PL")
        add("pau", "PW")
        add("gn", "PY")
        add("sr", "RS")
        add("rw", "RW")
        add("crs", "SC")
        add("sl", "SI")
        add("sk", "SK")
        add("kri", "SL")
        add("wo", "SN")
        add("so", "SO")
        add("th", "TH")
        add("tg", "TJ")
        add("tkl", "TK")
        add("tk", "TM")
        add("to", "TO")
        add("tr", "TR")
        add("tvl", "TV")
        add("uk", "UA")
        add("uz", "UZ")
        add("vi", "VN")
        add("bi", "VU")
        add("swb", "YT")
        add("bem", "ZM")
        add("sn", "ZW")
    }

    // No suggestion when only the region changes or CLDR reports an undetermined language.
    fun change(previous:String, next:String):String? =
        if(previous==next) null else byCountry[next]
}
