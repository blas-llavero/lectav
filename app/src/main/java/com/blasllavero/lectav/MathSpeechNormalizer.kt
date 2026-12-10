/*
 * LECTAV — pedagogical math-to-speech conversion for local FOSS narration.
 * Original Markdown/LaTeX PDFs are NEVER modified.
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

/**
 * Deterministic offline normalization: no LLM, network, or OCR.
 * Converts common classroom LaTeX into Catalan speech. Unrecognized
 * constructs are left for teacher review in the preview.
 */
internal object MathSpeechNormalizer {
    private val ordinalSingular = mapOf(
        2 to "mig", 3 to "terç", 4 to "quart", 5 to "cinquè",
        6 to "sisè", 7 to "setè", 8 to "vuitè", 9 to "novè",
        10 to "desè", 11 to "onzè", 12 to "dotzè")
    private val ordinalPlural = mapOf(
        2 to "meitats", 3 to "terços", 4 to "quarts", 5 to "cinquens",
        6 to "sisens", 7 to "setens", 8 to "vuitens", 9 to "novens",
        10 to "desens", 11 to "onzens", 12 to "dotzens")

    private fun argument(text: String, begin: Int): Pair<String,Int>? {
        var i=begin
        while(i<text.length && text[i].isWhitespace()) i++
        if(i>=text.length) return null
        if(text[i]=='{') {
            val start=++i
            var depth=1
            while(i<text.length && depth>0) {
                if(text[i]=='{') depth++
                if(text[i]=='}') depth--
                i++
            }
            if(depth!=0) return null
            return text.substring(start,i-1) to i
        }
        // TeX allows single-character numerator/denominator: \frac34
        val start=i
        if(text[i]=='-' || text[i]=='−') i++
        if(i>=text.length) return null
        i++
        return text.substring(start,i) to i
    }

    private fun spokenFraction(numerator: String, denominator: String): String {
        val num=numerator.trim()
        val den=denominator.trim()
        val n=num.toIntOrNull()
        val d=den.toIntOrNull()
        if(n!=null && d!=null && d in 2..12 && n>=0) {
            val unit=if(n==1) ordinalSingular[d] else ordinalPlural[d]
            return num+" "+unit
        }
        return speakMath(num)+" sobre "+speakMath(den)
    }

    private fun fractions(input: String): String {
        val output=StringBuilder()
        var i=0
        while(i<input.length) {
            if(input.startsWith("\\frac",i)) {
                val first=argument(input,i+5)
                val second=first?.let { argument(input,it.second) }
                if(first!=null && second!=null) {
                    output.append(" ")
                    output.append(spokenFraction(first.first,second.first))
                    output.append(" ")
                    i=second.second
                    continue
                }
            }
            output.append(input[i])
            i++
        }
        return output.toString()
    }

    fun speakMath(input: String): String {
        var text=fractions(input)
        text=text
            .replace("\\left","")
            .replace("\\right","")
            .replace("\\qquad","; ")
            .replace("\\quad","; ")
            .replace("\\cdot"," multiplicat per ")
            .replace("\\times"," multiplicat per ")
            .replace("\\div"," dividit per ")
            .replace("\\pm"," més o menys ")
            .replace("\\geq"," més gran o igual que ")
            .replace("\\leq"," més petit o igual que ")
            .replace("\\neq"," diferent de ")
            .replace(Regex("""\^\{2\}|\^2""")," al quadrat ")
            .replace(Regex("""\^\{3\}|\^3""")," al cub ")
            .replace("\\%"," per cent ")
            .replace("\\\\","; ")
            .replace(Regex("""\\[A-Za-z]+""")," ")
            .replace('−','-')
            .replace("="," igual a ")
            .replace("+"," més ")
            .replace("-"," menys ")
            .replace("*"," multiplicat per ")
            .replace(":"," dividit per ")
            .replace("/"," dividit per ")
            .replace("("," obre parèntesi ")
            .replace(")"," tanca parèntesi ")
            .replace("{"," ").replace("}"," ")
            .replace(Regex("""\s+""")," ")
        return text.trim()
    }

    /**
     * Use the same language as the selected local voice. Original PDF text
     * is untouched; only the speech-friendly script is transformed.
     */
    fun normalize(text: String, language: String): String {
        val catalan=normalize(text)
        if(language=="ca") return catalan
        val dictionary=when(language) {
            "en" -> linkedMapOf(
                "més gran o igual que" to "greater than or equal to",
                "més petit o igual que" to "less than or equal to",
                "obre parèntesi" to "open parenthesis",
                "tanca parèntesi" to "close parenthesis",
                "multiplicat per" to "multiplied by",
                "dividit per" to "divided by",
                "més o menys" to "plus or minus",
                "al quadrat" to "squared", "al cub" to "cubed",
                "per cent" to "percent", "diferent de" to "not equal to",
                "igual a" to "equals", "sobre" to "over",
                "més" to "plus", "menys" to "minus",
                "meitats" to "halves", "terços" to "thirds",
                "quarts" to "fourths", "cinquens" to "fifths",
                "sisens" to "sixths", "setens" to "sevenths",
                "vuitens" to "eighths", "novens" to "ninths",
                "desens" to "tenths", "onzens" to "elevenths",
                "dotzens" to "twelfths",
                "mig" to "half", "terç" to "third",
                "quart" to "fourth", "cinquè" to "fifth",
                "sisè" to "sixth", "setè" to "seventh",
                "vuitè" to "eighth", "novè" to "ninth",
                "desè" to "tenth", "onzè" to "eleventh",
                "dotzè" to "twelfth"
            )
            "es" -> linkedMapOf(
                "més gran o igual que" to "mayor o igual que",
                "més petit o igual que" to "menor o igual que",
                "obre parèntesi" to "abre paréntesis",
                "tanca parèntesi" to "cierra paréntesis",
                "multiplicat per" to "multiplicado por",
                "dividit per" to "dividido entre",
                "més o menys" to "más o menos",
                "al quadrat" to "al cuadrado", "al cub" to "al cubo",
                "per cent" to "por ciento", "diferent de" to "distinto de",
                "igual a" to "igual a", "sobre" to "sobre",
                "més" to "más", "menys" to "menos",
                "meitats" to "medios", "terços" to "tercios",
                "quarts" to "cuartos", "cinquens" to "quintos",
                "sisens" to "sextos", "setens" to "séptimos",
                "vuitens" to "octavos", "novens" to "novenos",
                "desens" to "décimos", "onzens" to "onceavos",
                "dotzens" to "doceavos",
                "mig" to "medio", "terç" to "tercio",
                "quart" to "cuarto", "cinquè" to "quinto",
                "sisè" to "sexto", "setè" to "séptimo",
                "vuitè" to "octavo", "novè" to "noveno",
                "desè" to "décimo", "onzè" to "onceavo",
                "dotzè" to "doceavo"
            )
            else -> return catalan
        }
        var result=catalan
        for((from,to) in dictionary) {
            result=Regex("(?<![\\p{L}])"+Regex.escape(from)+"(?![\\p{L}])",
                RegexOption.IGNORE_CASE).replace(result,to)
        }
        return result
    }

    fun normalize(text: String): String {
        // Apply maths *before* interpreting Markdown: preserve LaTeX grouping.
        var oral=text
            .replace(Regex("""(?s)\\\[(.*?)\\\]""")) { " "+speakMath(it.groupValues[1])+". " }
            .replace(Regex("""(?s)\\\((.*?)\\\)""")) { " "+speakMath(it.groupValues[1])+" " }
        // Standalone TeX math in an older extracted PDF without delimiters.
        if("\\frac" in oral || "\\cdot" in oral) {
            oral=oral.replace(Regex("""\\frac(?:\{[^{}]+\}|.)(?:\{[^{}]+\}|.)""")) {
                speakMath(it.value)
            }.replace("\\cdot"," multiplicat per ")
        }
        oral=oral.lines().filterNot { line ->
            line.trim().matches(Regex("""\|?[\s:|-]{3,}\|?"""))
        }.joinToString("\n")
            .replace(Regex("""(?m)^\s{0,3}#{1,6}\s*"""),"")
            .replace(Regex("""\*\*|__|[*]"""),"")
            .replace(Regex("""(?m)^\s*[-•]\s+"""),"")
            .replace("|","; ")
            .replace(Regex("""(?m)^\s*\d+\.\s*""")) { it.value.trim()+" " }
            .replace(Regex("""\s+""")," ")
            .trim()
        return oral
    }
}
