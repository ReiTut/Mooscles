package com.mooscles

import org.robolectric.pluginapi.TestEnvironmentLifecyclePlugin

/**
 * Runs before every Robolectric test in :app, before the test's Application and files directory exist, and empties
 * the `moosclesStore` delegate so the test opens a store of its own, over its own files directory.
 *
 * Without it, all tests in a Gradle fork share one store. DataStore runs an edit's transform on the caller's
 * dispatcher while it holds the store's write lock, and the app writes from `Dispatchers.Main`. When a test ends with
 * such a transform still queued, Robolectric drops it with the main looper, the lock is never released, and every
 * later write in the fork waits forever (see [PreferencesStoreIsolationHostTest]). One store at a time stays true:
 * the old one is left on its own, earlier file.
 */
class FreshPreferencesStorePlugin : TestEnvironmentLifecyclePlugin {
    override fun onSetupApplicationState() {
        val delegate = Class.forName("com.mooscles.AppPreferencesKt")
            .getDeclaredField("moosclesStore\$delegate").apply { isAccessible = true }.get(null)
        delegate.javaClass.getDeclaredField("INSTANCE").apply { isAccessible = true }.set(delegate, null)
    }
}
