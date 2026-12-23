/*
 * LECTAV — independent, confirmable reset actions.
 * Public Download/Lectav exports are NEVER modified or deleted here.
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
import kotlinx.coroutines.CancellationException

internal enum class AppResetMode {
    OPTIONS_ONLY, CONTENT_ONLY, EVERYTHING
}

internal object AppDataReset {
    suspend fun apply(context:Context,mode:AppResetMode) {
        require(!AutomaticRunControl.running && !AutomaticRunControl.planning) {
            "Atura la generació abans de reiniciar l'aplicació."
        }
        val ctx=context.applicationContext
        // Cancel any paused queue and remove the saved "resume automatically"
        // intent before editing the library, preventing regeneration races.
        AutomaticRunControl.resetVisibleProgress()
        if(mode!=AppResetMode.OPTIONS_ONLY) {
            MaterialLibrary(ctx).clearVisibleMaterials()
            CoursePlanningRepository(ctx).clearVisiblePlans()
            AutomaticExportFolder.clearExportTracking(ctx)
            check(ctx.getSharedPreferences(
                "lectav_study_answers",Context.MODE_PRIVATE
            ).edit().clear().commit())
            check(ctx.getSharedPreferences(
                "lectav_teacher_exam_drafts",Context.MODE_PRIVATE
            ).edit().clear().commit())
            // Content-only intentionally leaves course bookmarks, curriculum
            // regulations and user options unchanged. No file deletion calls.
            if(mode==AppResetMode.EVERYTHING) {
                RegionalCurriculumCatalogue.clearCached(ctx)
                TerritoryCurriculumPolicy.clearCachedPolicies(ctx)
                CurriculumDocumentLoader.clearCachedSources(ctx)
            }
        }
        if(mode!=AppResetMode.CONTENT_ONLY) {
            val settings=SettingsRepository(ctx)
            if(mode==AppResetMode.EVERYTHING)
                settings.resetOptionsAndSavedCourses()
            else settings.resetOptionsKeepingCourses()
            AutoGenerationConfig.resetUserOptions(ctx)
            GenerationSelectionStore.resetUserSelections(ctx)
            TerritoryCurriculumPolicy.resetOptions(ctx)
            AutomaticExportFolder.clear(ctx)
            // Installed offline voice assets, signed-in accounts and
            // cached curriculum/legal references remain for next use.
        }
    }
}
