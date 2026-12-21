package com.mooscles.updates

import android.Manifest
import android.app.Application
import android.app.Notification
import android.app.NotificationManager
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class UpdateNotificationsHostTest {
    @Test @Config(qualifiers = "pt-rBR")
    fun readyIsPortugueseAndKeepsItsIdAndChannel() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        shadowOf(app).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
        val manager = app.getSystemService(NotificationManager::class.java)
        UpdateNotifications(app).ready("1.6.3")
        val posted = shadowOf(manager).getNotification(2)!!
        assertEquals("Atualização do Mooscles pronta", posted.extras.getString(Notification.EXTRA_TITLE))
        assertEquals("A versão 1.6.3 está pronta. Abra as Configurações quando terminar o treino.",
            posted.extras.getString(Notification.EXTRA_TEXT))
        val channel = manager.getNotificationChannel("updates")
        assertEquals("updates", posted.channelId)
        assertEquals("Atualizações do app", channel.name)
        assertEquals(NotificationManager.IMPORTANCE_LOW, channel.importance)
    }
}
