package com.alquranicruqyahhealing.poralekha.feature.planner

import android.app.AlarmManager
import android.app.Notification
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.PoralekhaApp
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationChannels
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationIds
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.today
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import kotlinx.coroutines.Job
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.shadows.ShadowAlarmManager

/** The daily reminder: when the alarm is armed, and what the notification says. */
@RunWith(RobolectricTestRunner::class)
class ReminderSchedulerTest {
    private val context: Context = ApplicationProvider.getApplicationContext()
    private val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    private val notifications = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    private val clock = TestClock() // 2026-12-24 10:00 in Dhaka
    private lateinit var container: AppContainer
    private lateinit var scheduler: ReminderScheduler

    @Before
    fun setUp() = runBlocking {
        // The application under test re-arms its own (disabled) reminder at start; let that finish
        // first so it cannot cancel the alarm this test is about.
        val app = context.applicationContext as PoralekhaApp
        app.container.appScope.coroutineContext[Job]!!.children.forEach { it.join() }

        container = AppContainer(context, testMode = true)
        scheduler = ReminderScheduler(context, container.settings, clock)
    }

    @After
    fun tearDown() = container.database.close()

    private fun reminderAlarms() = shadowOf(alarmManager).scheduledAlarms.filter {
        shadowOf(it.operation).savedIntent.component?.className == ReminderReceiver::class.java.name
    }

    private fun at(day: Long, hour: Int, minute: Int): Long =
        Days.startMillis(day, clock.zone()) + hour * 3_600_000L + minute * 60_000L

    @Test
    fun `nothing is armed while reminders are off`() = runBlocking {
        scheduler.schedule()
        assertTrue(reminderAlarms().isEmpty())
    }

    @Test
    fun `turning reminders on arms a single alarm for the next reminder time`() = runBlocking {
        container.settings.setReminderEnabled(true)
        scheduler.schedule()
        scheduler.schedule() // app start, settings screen, boot… any number of calls

        val alarm = reminderAlarms().single()
        assertEquals(at(clock.today(), 20, 0), alarm.triggerAtMs)
        assertEquals(AlarmManager.RTC_WAKEUP, alarm.type)
        assertTrue(alarm.isAllowWhileIdle)
        assertTrue(shadowOf(alarm.operation).isBroadcast)
    }

    @Test
    fun `changing the time re-arms and a time already past today waits for tomorrow`() = runBlocking {
        container.settings.setReminderEnabled(true)
        container.settings.setReminderTime(7, 30)
        scheduler.schedule()
        assertEquals(at(clock.today() + 1, 7, 30), reminderAlarms().single().triggerAtMs)

        container.settings.setReminderTime(10, 5)
        scheduler.schedule()
        assertEquals(at(clock.today(), 10, 5), reminderAlarms().single().triggerAtMs)
    }

    @Test
    fun `after the reminder fired the next one is a day later`() = runBlocking {
        container.settings.setReminderEnabled(true)
        scheduler.schedule()
        val today = clock.today()
        clock.millis = at(today, 20, 0) + 400 // the alarm was delivered 0.4 s after eight
        assertTrue(scheduler.takeDue())
        scheduler.schedule()
        assertEquals(at(today + 1, 20, 0), reminderAlarms().single().triggerAtMs)
    }

    @Test
    fun `turning reminders off or cancelling removes the alarm`() = runBlocking {
        container.settings.setReminderEnabled(true)
        scheduler.schedule()
        container.settings.setReminderEnabled(false)
        scheduler.schedule()
        assertTrue(reminderAlarms().isEmpty())

        container.settings.setReminderEnabled(true)
        scheduler.schedule()
        scheduler.cancel()
        assertTrue(reminderAlarms().isEmpty())
    }

    @Test
    fun `without the exact-alarm grant scheduling still works`() = runBlocking {
        ShadowAlarmManager.setCanScheduleExactAlarms(false)
        container.settings.setReminderEnabled(true)
        scheduler.schedule()
        assertEquals(at(clock.today(), 20, 0), reminderAlarms().single().triggerAtMs)
    }

    @Test
    fun `a clock or time zone change re-arms the reminder`() = runBlocking {
        // The receiver works on the application's own scheduler (real clock).
        val app = (context.applicationContext as PoralekhaApp).container
        val zone = java.util.TimeZone.getDefault()
        val calendar = java.util.Calendar.getInstance(zone)
        val hour = (calendar.get(java.util.Calendar.HOUR_OF_DAY) + 12) % 24
        val minute = calendar.get(java.util.Calendar.MINUTE)
        app.settings.setReminderEnabled(true)
        app.settings.setReminderTime(hour, minute)
        app.reminderScheduler.schedule()
        val first = reminderAlarms().single().triggerAtMs
        assertEquals(ReminderTime.nextTrigger(System.currentTimeMillis(), zone, hour, minute), first)

        // The setting changes without anybody calling schedule(): only the broadcast can move the alarm.
        val laterHour = (hour + 1) % 24
        app.settings.setReminderTime(laterHour, minute)
        BootReceiver().onReceive(context, Intent(Intent.ACTION_TIMEZONE_CHANGED))
        shadowOf(android.os.Looper.getMainLooper()).idle()

        val expected = ReminderTime.nextTrigger(System.currentTimeMillis(), zone, laterHour, minute)
        val deadline = System.currentTimeMillis() + 10_000
        while (reminderAlarms().singleOrNull()?.triggerAtMs != expected && System.currentTimeMillis() < deadline) Thread.sleep(20)
        assertEquals(expected, reminderAlarms().single().triggerAtMs)
    }

    @Test
    fun `an app start between the reminder time and a late alarm still brings today's reminder`() = runBlocking {
        container.settings.setReminderEnabled(true)
        scheduler.schedule()
        val today = clock.today()
        clock.millis = at(today, 20, 25)
        scheduler.schedule()
        assertEquals(clock.now() + ReminderScheduler.CATCH_UP_DELAY_MILLIS, reminderAlarms().single().triggerAtMs)

        assertTrue(scheduler.takeDue())
        assertFalse("only once a day", scheduler.takeDue())
        scheduler.schedule()
        assertEquals(at(today + 1, 20, 0), reminderAlarms().single().triggerAtMs)
    }

    @Test
    fun `a reminder missed by many hours is not brought at night`() = runBlocking {
        container.settings.setReminderEnabled(true)
        scheduler.schedule()
        val today = clock.today()
        clock.millis = at(today + 1, 1, 0)
        assertFalse(scheduler.takeDue())
        scheduler.schedule()
        assertEquals(at(today + 1, 20, 0), reminderAlarms().single().triggerAtMs)
    }

    @Test
    fun `an alarm at the wrong local time shows nothing`() = runBlocking {
        container.settings.setReminderEnabled(true)
        scheduler.schedule()
        clock.millis = at(clock.today(), 15, 0) // the zone changed under the alarm
        assertFalse(scheduler.takeDue())
    }

    @Test
    fun `the boot receiver is registered for clock and zone changes`() {
        for (action in listOf(Intent.ACTION_BOOT_COMPLETED, Intent.ACTION_TIME_CHANGED, Intent.ACTION_TIMEZONE_CHANGED)) {
            val receivers = context.packageManager.queryBroadcastReceivers(Intent(action).setPackage(context.packageName), 0)
            assertTrue(action, receivers.any { it.activityInfo.name == BootReceiver::class.java.name })
        }
    }

    // ---- the notification ------------------------------------------------------------------------

    @Test
    fun `the reminder shows today's progress and the planned tasks and opens the app`() = runBlocking {
        container.settings.setReminderEnabled(true)
        container.settings.setUserName("তাসনিম")
        container.studyRepository.logSession(StudySource.READING, 20 * 60)
        val today = container.clock.todayKey()
        container.database.plannerDao().insertAll(
            listOf(
                PlannerTaskEntity(title = "ক", date = today, createdAt = 1),
                PlannerTaskEntity(title = "খ", date = today, createdAt = 2),
                PlannerTaskEntity(title = "গ", date = today, createdAt = 3, done = true),
                PlannerTaskEntity(title = "অন্য দিন", date = "2000-01-01", createdAt = 4),
            ),
        )

        assertTrue(StudyReminder.show(container))

        val posted: Notification = shadowOf(notifications).getNotification(NotificationIds.REMINDER)
        assertEquals("তাসনিম, পড়তে বসার সময় হয়েছে", posted.extras.getString(Notification.EXTRA_TITLE))
        assertEquals(
            "আজ ২০ মি পড়েছ, লক্ষ্যে পৌঁছাতে আর ৪০ মিনিট। প্ল্যানে ২টি কাজ বাকি।",
            posted.extras.getCharSequence(Notification.EXTRA_TEXT).toString(),
        )
        assertEquals(NotificationChannels.REMINDER, posted.channelId)
        assertTrue(shadowOf(posted.contentIntent).isActivity)
    }

    @Test
    fun `no reminder is shown when it is switched off or notifications are blocked`() = runBlocking {
        assertFalse(StudyReminder.show(container))
        assertNull(shadowOf(notifications).getNotification(NotificationIds.REMINDER))

        container.settings.setReminderEnabled(true)
        shadowOf(notifications).setNotificationsEnabled(false)
        assertFalse(StudyReminder.show(container))
        assertNull(shadowOf(notifications).getNotification(NotificationIds.REMINDER))
    }
}
