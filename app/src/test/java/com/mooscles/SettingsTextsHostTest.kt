package com.mooscles

import androidx.compose.ui.test.junit4.v2.createComposeRule
import com.mooscles.backup.ImportSummary
import com.mooscles.designsystem.i18n.ProvideAppLocale
import com.mooscles.ui.BackupNotice
import com.mooscles.ui.UiError
import com.mooscles.ui.UpdateNotice
import com.mooscles.ui.UpdatePhase
import com.mooscles.ui.UpdateProblem
import com.mooscles.ui.backupNoticeText
import com.mooscles.ui.importSummaryText
import com.mooscles.ui.updateNoticeText
import com.mooscles.ui.updateSizeText
import com.mooscles.ui.updateStatusTitleText
import java.io.File
import java.text.DateFormat
import java.util.Date
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.LooperMode

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
@LooperMode(LooperMode.Mode.PAUSED)
class SettingsTextsHostTest {
    @get:Rule val compose = createComposeRule()

    private fun summary(workouts: Int, routines: Int, custom: Int, kept: Int, prefs: Boolean) = ImportSummary(
        workoutsAdded = workouts, workoutsKept = kept, routinesAdded = routines, routinesKept = 0,
        customExercisesAdded = custom, restoresPreferences = prefs, nothingToAdd = false,
    )

    /** Composes once (optionally in [locale]) and returns every text [content] produces. */
    private fun render(locale: String? = null, content: @androidx.compose.runtime.Composable () -> List<String>): List<String> {
        var result = emptyList<String>()
        compose.setContent {
            val body = @androidx.compose.runtime.Composable { result = content() }
            if (locale == null) body() else ProvideAppLocale(locale, body)
        }
        compose.waitForIdle()
        return result
    }

    @Test
    fun englishImportSummaryEqualsToday() {
        val cases = listOf(
            summary(180, 4, 3, 28, false), summary(1, 1, 1, 1, true), summary(0, 0, 0, 0, true),
            summary(2, 0, 1, 0, false), summary(0, 1, 0, 5, false),
        )
        val rendered = render { cases.map { importSummaryText(it) } }
        assertEquals(
            listOf(
                "Add 180 workouts, 4 routines and 3 custom exercises. 28 workouts are already on this phone and will be kept as they are.",
                "Add 1 workout, 1 routine and 1 custom exercise. 1 workout is already on this phone and will be kept as it is. " +
                    "Your units, theme and rest settings will also be restored.",
                "Add 0 workouts, 0 routines and 0 custom exercises. Your units, theme and rest settings will also be restored.",
                "Add 2 workouts, 0 routines and 1 custom exercise.",
                "Add 0 workouts, 1 routine and 0 custom exercises. 5 workouts are already on this phone and will be kept as they are.",
            ),
            rendered,
        )
    }

    @Test
    fun englishStatusTitlesEqualToday() {
        val today = mapOf(
            UpdatePhase.IDLE to "Ready to check",
            UpdatePhase.CHECKING to "Checking GitHub Releases",
            UpdatePhase.AVAILABLE to "Update available",
            UpdatePhase.WAITING_FOR_WIFI to "Waiting for Wi-Fi",
            UpdatePhase.DOWNLOADING to "Downloading update",
            UpdatePhase.VERIFYING to "Verifying update",
            UpdatePhase.READY to "Update ready",
            UpdatePhase.DEFERRED to "Update ready · installation deferred",
            UpdatePhase.PERMISSION_REQUIRED to "Installation permission needed",
            UpdatePhase.APPROVAL_REQUIRED to "Update ready · approval needed",
            UpdatePhase.INSTALLING to "Installing update",
            UpdatePhase.SUCCEEDED to "Update successful",
            UpdatePhase.FAILED to "Update could not finish",
            UpdatePhase.CANCELLED to "Update cancelled",
        )
        assertEquals(UpdatePhase.entries.toSet(), today.keys)
        var titles = emptyMap<UpdatePhase, String>()
        compose.setContent {
            titles = UpdatePhase.entries.associateWith { updateStatusTitleText(it) }
        }
        compose.waitForIdle()
        assertEquals(today, titles)
    }

    @Test
    fun portugueseImportSummaryUsesPluralsAndZeroStaysPlural() {
        val rendered = render("pt-BR") {
            listOf(importSummaryText(summary(180, 4, 3, 28, false)), importSummaryText(summary(1, 1, 0, 1, true)))
        }
        assertEquals(
            listOf(
                "Adicionar 180 treinos, 4 rotinas e 3 exercícios personalizados. " +
                    "28 treinos já estão neste celular e serão mantidos como estão.",
                "Adicionar 1 treino, 1 rotina e 0 exercícios personalizados. " +
                    "1 treino já está neste celular e será mantido como está. " +
                    "Suas unidades, tema e configurações de descanso também serão restaurados.",
            ),
            rendered,
        )
    }

    private val backupNotices = listOf(
        BackupNotice.Exported(12, 1, 0), BackupNotice.Imported(1, 2, 1), BackupNotice.ExportFileFailed, BackupNotice.ImportFileFailed,
        BackupNotice.NotABackup, BackupNotice.NewerVersion, BackupNotice.Damaged, BackupNotice.InvalidData,
        BackupNotice.Failed(UiError.GENERIC), BackupNotice.Failed(UiError.BLOCKED_BY_UPDATE),
    )

    @Test
    fun englishBackupNoticesKeepTheirWording() {
        assertEquals(
            listOf(
                "Exported 12 workouts, 1 routine and 0 custom exercises", "Imported 1 workout, 2 routines and 1 custom exercise",
                "Couldn't save the backup. Try another location.", "Couldn't open the file. Try again or pick another file.",
                "This file is not a Mooscles backup.",
                "This backup was made by a newer version of Mooscles. Update the app and try again.",
                "This backup file is damaged or incomplete.", "This backup contains invalid data.",
                "Couldn't save the last change. Your data is still on this phone.",
                "An update is installing. Training will be back in a moment.",
            ),
            render("en") { backupNotices.map { backupNoticeText(it) } },
        )
    }

    @Test
    fun portugueseBackupNoticesAreTranslated() {
        assertEquals(
            listOf(
                "Exportado: 12 treinos, 1 rotina e 0 exercícios personalizados", "Importado: 1 treino, 2 rotinas e 1 exercício personalizado",
                "Não foi possível salvar o backup. Tente outro local.", "Não foi possível abrir o arquivo. Tente de novo ou escolha outro.",
                "Este arquivo não é um backup do Mooscles.",
                "Este backup foi feito por uma versão mais nova do Mooscles. Atualize o app e tente de novo.",
                "Este arquivo de backup está danificado ou incompleto.", "Este backup contém dados inválidos.",
                "Não foi possível salvar a última mudança. Seus dados continuam no aparelho.",
                "Uma atualização está sendo instalada. O treino volta em instantes.",
            ),
            render("pt-BR") { backupNotices.map { backupNoticeText(it) } },
        )
    }

    /** Every notice with every reason has words in both languages, with every argument filled in. */
    @Test
    fun everyUpdateNoticeHasWordsInBothLanguages() {
        lateinit var english: List<String>
        lateinit var portuguese: List<String>
        compose.setContent {
            ProvideAppLocale("en") { english = UpdateNoticeSamples.all.map { updateNoticeText(it) } }
            ProvideAppLocale("pt-BR") { portuguese = UpdateNoticeSamples.all.map { updateNoticeText(it) } }
        }
        compose.waitForIdle()
        UpdateNoticeSamples.all.forEachIndexed { index, notice ->
            for (text in listOf(english[index], portuguese[index])) {
                assertTrue("$notice: $text", text.isNotBlank() && '%' !in text)
            }
            assertNotEquals("$notice is not translated", english[index], portuguese[index])
        }
        assertEquals("Two notices read the same", english.size, english.toSet().size)
        assertEquals("Two notices read the same", portuguese.size, portuguese.toSet().size)
    }

    /** The sentences the updater wrote itself until Build 46: English users see no change. */
    @Test
    fun fixedEnglishUpdateNoticesEqualToday() {
        val today = mapOf(
        UpdateNotice.PermissionNotEnabled to "Install permission was not enabled. You can keep training and allow it later.",
        UpdateNotice.ReadyForApproval to "Update ready. Android needs your installation approval.",
        UpdateNotice.ReadyWorkoutSaved to "Update ready. Your workout is saved.",
        UpdateNotice.CheckJustRan to "An update check just ran. Please wait a moment before checking again.",
        UpdateNotice.CheckQueued to "Update check queued. A connection is required; your workouts remain available offline.",
        UpdateNotice.Checking to "Checking GitHub Releases…",
        UpdateNotice.NoCompatibleUpdate to "No compatible update found. Some releases lack valid update.json metadata.",
        UpdateNotice.UpToDate to "You have the latest compatible version in this channel.",
        UpdateNotice.WaitingForWifi to "Waiting for unmetered Wi-Fi to download the update.",
        UpdateNotice.DownloadQueued to "Download queued.",
        UpdateNotice.Downloading to "Downloading update…",
        UpdateNotice.Verifying to "Verifying APK integrity and signing identity…",
        UpdateNotice.Verified to "Update verified and ready to install.",
        UpdateNotice.DownloadRetrying to "Download paused after a connection problem. It will retry with backoff.",
        UpdateNotice.Cancelled to "Update cancelled. It will wait for you to retry.",
        UpdateNotice.AutoDownloadPaused to "Automatic download paused.",
        UpdateNotice.AllowInstalls to "Allow Mooscles to install its updates, then return here. Android may still ask you to confirm each update.",
        UpdateNotice.WaitingForConfirmation to "Waiting for Android's installation confirmation.",
        UpdateNotice.ConfirmationClosed to "Installation confirmation was closed. Tap Install when you are ready.",
        UpdateNotice.Deferred to "Update ready. Installation will wait until your workout is saved and your rest timer has stopped.",
        UpdateNotice.ApkMissing to "The verified APK is missing. Download the update again.",
        UpdateNotice.ReadyAllowWhenAsked to "Update ready. Tap Install to allow updates from Mooscles when Android asks.",
        UpdateNotice.Installing to "Installing the verified update…",
        UpdateNotice.ReadyFinishWorkout to "Update ready. Finish your workout before approving installation.",
        UpdateNotice.Installed to "Update installed successfully.",
        UpdateNotice.InstallCancelled to "Installation cancelled. Your data is unchanged; retry when ready.",
        UpdateNotice.PreviousInstallIncomplete to "The previous installation did not complete. Tap Install to retry.",
        UpdateNotice.SettingsUnreadable to "Update settings could not be read. Your workout data is unaffected.",
        UpdateNotice.StateUnreadable to "Saved update state was unreadable. Check again to recover; workout data is preserved.",
        )
        assertEquals(UpdateNoticeSamples.plain.toSet(), today.keys)
        assertEquals(today.values.toList(), render("en") { today.keys.map { updateNoticeText(it) } })
    }

    @Test
    fun updateNoticesFillInTheirArguments() {
        val notices = listOf(UpdateNotice.ChecksPaused(UpdateNoticeSamples.PAUSED_UNTIL), UpdateNotice.UpdatedTo("1.6.3"),
            UpdateNotice.CheckFailed(UpdateProblem.RATE_LIMITED))
        val time = DateFormat.getTimeInstance(DateFormat.SHORT).format(Date(UpdateNoticeSamples.PAUSED_UNTIL))
        assertEquals(
            listOf(
                "GitHub checks are paused until $time. Please retry afterward.",
                "Updated to 1.6.3. Your workout data is preserved.",
                "The update check could not finish. GitHub has limited update requests; the app will retry later. " +
                    "Training remains available offline.",
            ),
            render("en") { notices.map { updateNoticeText(it) } },
        )
    }

    /** Boundary at 1 MiB, and half-up rounding around 1.05 MB (1_101_004.8 bytes). */
    @androidx.compose.runtime.Composable
    private fun sizes() = listOf(13_107_200L, 524_288L, 1_048_576L, 1_048_575L, 1_101_005L, 1_101_004L).map { updateSizeText(it) }

    @Test
    fun englishUpdateSizesKeepTheDot() {
        assertEquals(listOf("12.5 MB", "512 KB", "1.0 MB", "1023 KB", "1.1 MB", "1.0 MB"), render("en") { sizes() })
    }

    @Test
    fun portugueseUpdateSizesUseTheComma() {
        assertEquals(listOf("12,5 MB", "512 KB", "1,0 MB", "1023 KB", "1,1 MB", "1,0 MB"), render("pt-BR") { sizes() })
    }

    @Test
    fun everySettingsKeyIsUsed() {
        val xml = File("../designsystem/src/commonMain/composeResources/values/strings_settings.xml").readText()
        val keys = Regex("<(?:string|plurals)\\s+name=\"(settings_[a-z_]+)\"").findAll(xml).map { it.groupValues[1] }.toList()
        val sources = File("src/main/java/com/mooscles/ui").walkTopDown().filter { it.extension == "kt" }.joinToString("\n") { it.readText() }
        val orphans = keys.filter { !Regex("\\b$it\\b").containsMatchIn(sources) }
        assertTrue("Unused settings keys: $orphans", orphans.isEmpty())
    }
}
