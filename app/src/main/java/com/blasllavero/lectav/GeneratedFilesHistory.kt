/*
 * LECTAV — live generated-material history with non-fabricated dates.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * The list is derived from MaterialLibrary's observable DataStore index.
 * It refreshes as soon as the repository finishes saving a file. Original
 * timestamps are kept through encrypted backups; older versions have no
 * reliable creation dates and are identified as such.
 */
@Composable
internal fun GeneratedFilesHistory(
    files: List<LocalMaterial>,
    courses: List<SavedCourse>,
    plans: List<CoursePlan>,
    onOpen:(LocalMaterial)->Unit,
    onOpenFolder:(LocalMaterial)->Unit
) {
    val generated = files.asSequence()
        .filter { it.origin == "generated" }
        .sortedWith(compareBy<LocalMaterial> { it.createdAt }.thenBy { it.name })
        .toList()
    HorizontalDivider()
    Text(stringResource(R.string.history_heading), style = MaterialTheme.typography.titleMedium)
    Text(
        stringResource(R.string.history_explanation),
        style = MaterialTheme.typography.bodySmall
    )
    if(generated.isEmpty()) {
        Text(stringResource(R.string.history_empty))
        return
    }
    Text(stringResource(R.string.history_count,generated.size),
        style=MaterialTheme.typography.labelMedium)
    if(generated.size > 80) {
        Text(stringResource(R.string.history_limit),
            style=MaterialTheme.typography.bodySmall)
    }
    val last=generated.takeLast(80)
    val formatter=SimpleDateFormat("dd/MM/yyyy · HH:mm", Locale.getDefault())
    last.forEach { file ->
        val course=courses.firstOrNull { courseKey(it)==file.courseKey }
        val plan=plans.firstOrNull { it.courseKey==file.courseKey }
        val session=file.sessionKey.split('|')
        val topic=if(session.size==3 && plan!=null) {
            val unit=plan.topics.firstOrNull {
                it.id==session[1] && it.trimester.toString()==session[0]
            }
            val number=session[2].toIntOrNull()
            if(unit!=null && number!=null && number in 1..unit.sessions)
                unit.sessionTitle(number)
            else null
        } else null
        val subject=course?.let { c ->
            catalogueSubjectsFor(c.course).firstOrNull { it.id==c.subject }
                ?.displayName(androidx.compose.ui.platform.LocalContext.current) ?: c.subject
        } ?: file.courseKey.substringAfterLast('|',stringResource(R.string.history_unknown_subject))
        val level=course?.course ?: file.courseKey.split('|').getOrNull(2)
            ?: stringResource(R.string.history_unknown_course)
        val date=if(file.createdAt>0L)
            formatter.format(Date(file.createdAt))
        else stringResource(R.string.history_unknown_date)
        Card(modifier=Modifier.fillMaxWidth()) {
            Column(modifier=Modifier.padding(12.dp),
                verticalArrangement=Arrangement.spacedBy(4.dp)) {
                Text(file.name, style=MaterialTheme.typography.titleSmall)
                Text(date, style=MaterialTheme.typography.bodySmall)
                Text(stringResource(R.string.history_course_subject,level,subject),
                    style=MaterialTheme.typography.bodySmall)
                Text(stringResource(R.string.history_topic,topic ?: stringResource(R.string.history_no_session)),
                    style=MaterialTheme.typography.bodySmall)
                Text(stringResource(R.string.history_content,stringResource(when(file.type){
                    "lesson" -> R.string.auto_type_theory
                    "exercise" -> R.string.auto_type_exercises
                    "solutions" -> R.string.auto_type_solutions
                    "transcript" -> R.string.auto_type_transcript
                    "audio" -> R.string.auto_type_audio
                    "video" -> R.string.auto_type_avatar
                    else -> R.string.auto_type_podcast
                })),
                    style=MaterialTheme.typography.bodySmall)
                MaterialQuickActions(file,
                    onOpen={onOpen(file)},
                    onOpenFolder={onOpenFolder(file)})
            }
        }
    }
}
