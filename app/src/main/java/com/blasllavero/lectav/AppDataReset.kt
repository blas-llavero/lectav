/*
 * LECTAV — independent, confirmable reset actions.
 * Public Download/Lectav exports are NEVER modified or deleted here.
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
import kotlinx.coroutines.CancellationException

/** Explicit, testable scopes. None permits deleting public files. */
internal enum class AppResetMode(
    val clearsOptions:Boolean,val clearsVisibleContent:Boolean,
    val clearsCurriculumCache:Boolean,val clearsSavedCourses:Boolean
) {
    OPTIONS_ONLY(true,false,false,false),
    CONTENT_ONLY(false,true,false,false),
    EVERYTHING(true,true,true,true)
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
        if(mode.clearsVisibleContent) {
            MaterialLibrary(ctx).clearVisibleMaterials()
            CoursePlanningRepository(ctx).clearVisiblePlans()
            AutomaticExportFolder.clearExportTracking(ctx)
            AutoGenerationConfig.clearLastContentProgress(ctx)
            check(ctx.getSharedPreferences(
                "lectav_study_answers",Context.MODE_PRIVATE
            ).edit().clear().commit())
            check(ctx.getSharedPreferences(
                "lectav_teacher_exam_drafts",Context.MODE_PRIVATE
            ).edit().clear().commit())
            // Content-only intentionally leaves course bookmarks, curriculum
            // regulations and user options unchanged. No file deletion calls.
            if(mode.clearsCurriculumCache) {
                RegionalCurriculumCatalogue.clearCached(ctx)
                TerritoryCurriculumPolicy.clearCachedPolicies(ctx)
                CurriculumDocumentLoader.clearCachedSources(ctx)
            }
        }
        if(mode.clearsOptions) {
            val settings=SettingsRepository(ctx)
            if(mode.clearsSavedCourses)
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
