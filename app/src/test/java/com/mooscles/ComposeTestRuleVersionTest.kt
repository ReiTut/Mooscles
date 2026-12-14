package com.mooscles

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Every Compose test uses the v2 test APIs. The v1 rules (`junit4.createComposeRule` and friends, `runComposeUiTest`
 * outside `v2`) run effects on an unconfined dispatcher: an effect waiting for work on `Dispatchers.Default` resumes on
 * that worker and can recompose off the main thread ("removeObserver must be called on the main thread", #38).
 */
class ComposeTestRuleVersionTest {
    private val v1 = Regex(
        """^import androidx\.compose\.ui\.test\.(junit4\.(\*|create\w+)|run\w*ComposeUiTest)$""",
        RegexOption.MULTILINE,
    )

    @Test fun noTestSourceImportsTheV1ComposeTestApis() {
        // Gradle runs :app's host tests from app/; an IDE may run them from the repository root.
        val root = if (File("settings.gradle.kts").isFile) File(".") else File("..")
        val sources = listOf("app", "designsystem", "screens").flatMap { module ->
            File(root, "$module/src").listFiles().orEmpty().filter { it.name != "main" && it.name != "commonMain" && it.name != "androidMain" }
                .flatMap { set -> set.walkTopDown().filter { it.isFile && it.extension == "kt" }.toList() }
        }
        assertTrue("found no test sources under ${root.absoluteFile}", sources.size > 100)
        val offenders = sources.filter { v1.containsMatchIn(it.readText()) }.map { it.relativeTo(root).invariantSeparatorsPath }
        assertEquals("Use the androidx.compose.ui.test[.junit4].v2 APIs instead of v1 in:", emptyList<String>(), offenders)
    }
}
