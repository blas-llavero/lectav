// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
internal fun CatalogueCredits() {
    val context=LocalContext.current
    var open by remember { mutableStateOf(false) }
    Text(AppLanguageSupport.status(context,
        "Els plans estatals són referències generals. Comprova la normativa de la teva regió.",
        "National plans are references. Check regional requirements.",
        "Los planes estatales son referencias. Comprueba la normativa regional."),
        style=MaterialTheme.typography.bodySmall)
    TextButton(onClick={open=true}) { Text("Fonts · Fuentes · Sources") }
    if(open) {
        val text=remember { context.assets.open("catalogue-notices.txt").bufferedReader().use { it.readText() } }
        AlertDialog(onDismissRequest={open=false},confirmButton={
            TextButton(onClick={open=false}) { Text("OK") }
        },text={ androidx.compose.foundation.text.selection.SelectionContainer {
            Text(text,Modifier.verticalScroll(rememberScrollState()))
        }})
    }
}

@Composable
internal fun OwnProgrammeEditor(country:String,region:String,stage:String,selected:(RegionalProgramme)->Unit) {
    val ctx=LocalContext.current
    fun msg(ca:String,en:String,es:String)=AppLanguageSupport.status(ctx,ca,en,es)
    key(country,region,stage) {
        var open by remember { mutableStateOf(false) }
        val heading=msg("Afegeix un curs propi","Add your own course","Añade un curso propio")
        OutlinedButton(onClick={open=true},modifier=Modifier.fillMaxWidth()) { Text("+  $heading") }
        if(open) {
            var name by remember { mutableStateOf("") }
            var subjects by remember { mutableStateOf("") }
            var permitted by remember { mutableStateOf(false) }
            var error by remember { mutableStateOf(false) }
            val names=subjects.lines().map { it.trim() }.filter { it.isNotBlank() }.distinct()
            AlertDialog(onDismissRequest={open=false},title={Text(heading)},text={
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    OutlinedTextField(name,{name=it.take(140)},singleLine=true,
                        label={Text(msg("Curs o titulació","Course or degree","Curso o titulación"))})
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(subjects,{subjects=it.take(6100)},minLines=3,maxLines=7,
                        label={Text(msg("Matèries o mòduls","Subjects or modules","Materias o módulos"))})
                    Text(msg("Una per línia · 1–40 · mínim 3 caràcters. Títol de 4 o més.",
                        "One per line · 1–40 · 3+ characters. Title of 4 or more.",
                        "Una por línea · 1–40 · mínimo 3 caracteres. Título de 4 o más."))
                    Row {
                        Checkbox(permitted,{permitted=it})
                        Text(msg("Són dades pròpies o tinc permís per usar-les.",
                            "These are my data or I have permission to use them.",
                            "Son datos propios o tengo permiso para usarlos."))
                    }
                    if(error) Text(msg("No s’ha pogut desar.","Could not save.","No se ha podido guardar."))
                }
            },confirmButton={
                TextButton(enabled=permitted && name.trim().length>=4 && names.size in 1..40 &&
                    names.all { it.length in 3..150 },onClick={
                        runCatching { RegionalCurriculumCatalogue.createOwn(ctx,country,region,stage,name,names) }
                            .onSuccess { open=false;selected(it) }.onFailure { error=true }
                    }) { Text(msg("Desa","Save","Guardar")) }
            },dismissButton={TextButton(onClick={open=false}) { Text(msg("Cancel·la","Cancel","Cancelar")) }})
        }
    }
}
