package com.mooscles

import android.os.Looper
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertFalse
import org.junit.FixMethodOrder
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.MethodSorters
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.LooperMode

/**
 * DataStore runs an edit's transform on the caller's dispatcher while it holds the store's write lock. A write from
 * `Dispatchers.Main` (the app scope, a view model) whose transform is still queued when a test ends is dropped with
 * the main looper, and the lock stays held. The first test leaves such a write behind; the second must still write,
 * which it can only because [FreshPreferencesStorePlugin] gives every test its own store.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
@LooperMode(LooperMode.Mode.PAUSED)
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
class PreferencesStoreIsolationHostTest {
    private val key = intPreferencesKey("isolation_probe")

    @Test fun a_mainThreadWriteIsStillQueuedWhenTheTestEnds() {
        val app = ApplicationProvider.getApplicationContext<MoosclesApplication>()
        val write = CoroutineScope(Dispatchers.Main).launch { app.moosclesStore.edit { it[key] = 1 } }
        val looper = shadowOf(Looper.getMainLooper())
        looper.idle() // starts the write; the store then posts its transform back to the main looper
        val deadline = System.currentTimeMillis() + 10_000
        while (looper.isIdle && System.currentTimeMillis() < deadline) Thread.sleep(10)
        assertFalse("the transform must wait on the main looper", looper.isIdle)
        assertFalse(write.isCompleted)
    }

    @Test fun b_theNextTestCanStillWrite() = runBlocking(Dispatchers.IO) {
        val app = ApplicationProvider.getApplicationContext<MoosclesApplication>()
        withTimeout(10_000) { app.moosclesStore.edit { it[key] = 2 } }
        Unit
    }
}
