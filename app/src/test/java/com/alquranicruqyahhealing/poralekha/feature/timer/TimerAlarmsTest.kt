package com.alquranicruqyahhealing.poralekha.feature.timer

import android.app.AlarmManager
import android.app.Notification
import android.app.NotificationManager
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationChannels
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationIds
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.shadows.ShadowAlarmManager

/** The Android side of the timer: the wake-up alarm and the finish notification. */
@RunWith(RobolectricTestRunner::class)
class TimerAlarmsTest {
    private val context: Context = ApplicationProvider.getApplicationContext()
    private val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    private val notifications = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    private val endAt = 1_900_000_000_000L

    @After
    fun tearDown() {
        TimerNotifier.from(context).screenVisible = false
    }

    /** The one that wakes the phone in Doze, and the one with a short window beside it. */
    private fun dozeAlarm() = timerAlarms().single { it.isAllowWhileIdle }
    private fun windowAlarm() = timerAlarms().single { !it.isAllowWhileIdle }

    private fun timerAlarms() = shadowOf(alarmManager).scheduledAlarms.filter {
        shadowOf(it.operation).savedIntent.component?.className == TimerAlarmReceiver::class.java.name
    }

    @Test
    fun `without the exact-alarm grant the alarm is inexact but still wakes the phone in Doze`() {
        ShadowAlarmManager.setCanScheduleExactAlarms(false)
        AndroidTimerAlarms(context).schedule(endAt)

        assertFalse(WakeAlarm.isExact(context))
        val window = windowAlarm()
        assertEquals(AlarmManager.RTC_WAKEUP, window.type)
        assertEquals(endAt, window.triggerAtMs)
        assertEquals(WakeAlarm.WINDOW_MILLIS, window.windowLengthMs)
        val alarm = dozeAlarm()
        assertEquals(AlarmManager.RTC_WAKEUP, alarm.type)
        assertEquals(endAt, alarm.triggerAtMs)
        assertTrue(alarm.isAllowWhileIdle)
        assertTrue(shadowOf(alarm.operation).isBroadcast)
        assertEquals(WakeAlarm.Mode.INEXACT, WakeAlarm.set(context, endAt, alarm.operation!!))
    }

    @Test
    fun `with the grant the alarm is exact`() {
        ShadowAlarmManager.setCanScheduleExactAlarms(true)
        ShadowAlarmManager.setCanScheduleExactAlarms(false)
        AndroidTimerAlarms(context).schedule(endAt - 60_000)
        ShadowAlarmManager.setCanScheduleExactAlarms(true) // granted meanwhile: no window alarm is left over
        AndroidTimerAlarms(context).schedule(endAt)
        val alarm = timerAlarms().single()
        assertEquals(endAt, alarm.triggerAtMs)
        assertEquals(0L, alarm.windowLengthMs)
        assertEquals(WakeAlarm.Mode.EXACT, WakeAlarm.set(context, endAt, alarm.operation!!))
    }

    @Test
    fun `rescheduling replaces the alarm and cancel removes it`() {
        ShadowAlarmManager.setCanScheduleExactAlarms(false)
        val alarms = AndroidTimerAlarms(context)
        alarms.schedule(endAt)
        alarms.schedule(endAt + 60_000)
        assertEquals(endAt + 60_000, dozeAlarm().triggerAtMs)
        assertEquals(endAt + 60_000, windowAlarm().triggerAtMs)
        alarms.cancel()
        assertTrue(timerAlarms().isEmpty())
        alarms.cancel() // cancelling nothing is fine
    }

    private val finishedFocus = FinishedPhase(TimerPhase.FOCUS, completed = true, seconds = 1500, startedAt = 0, endedAt = 1_500_000)
    private val breakNext = TimerState(phase = TimerPhase.SHORT_BREAK, focusesInCycle = 1)

    @Test
    fun `away from the timer screen a finished period becomes a notification that opens the app`() {
        TimerNotifier.from(context).onFinished(finishedFocus, breakNext, TimerConfig(), now = 1_500_100)

        val posted: Notification = shadowOf(notifications).getNotification(NotificationIds.TIMER)
        assertEquals("ফোকাস শেষ!", posted.extras.getString(Notification.EXTRA_TITLE))
        assertEquals(
            "দারুণ! ২৫ মিনিট মন দিয়ে পড়েছ। এবার ৫ মিনিট বিরতি নাও।",
            posted.extras.getCharSequence(Notification.EXTRA_TEXT).toString(),
        )
        assertEquals(NotificationChannels.TIMER, posted.channelId)
        assertTrue(posted.flags and Notification.FLAG_AUTO_CANCEL != 0)
        val open = shadowOf(posted.contentIntent)
        assertTrue(open.isActivity)
        assertEquals(context.packageName, open.savedIntent.component?.packageName)

        TimerNotifier.from(context).cancelNotification()
        assertNull(shadowOf(notifications).getNotification(NotificationIds.TIMER))
    }

    @Test
    fun `on the timer screen nothing is posted`() {
        val notifier = TimerNotifier.from(context)
        notifier.screenVisible = true
        notifier.onFinished(finishedFocus, breakNext, TimerConfig(), now = 1_500_100)
        assertNull(shadowOf(notifications).getNotification(NotificationIds.TIMER))
    }

    @Test
    fun `blocked notifications are respected without a crash`() {
        assertTrue(TimerNotifier.canNotify(context))
        shadowOf(notifications).setNotificationsEnabled(false)
        assertFalse(TimerNotifier.canNotify(context))
        TimerNotifier.from(context).onFinished(finishedFocus, breakNext, TimerConfig(), now = 1_500_100)
        assertNull(shadowOf(notifications).getNotification(NotificationIds.TIMER))
    }

    @Test
    fun `the open-app intent is the launcher intent`() {
        assertNotNull(TimerNotifier.openAppIntent(context, NotificationIds.TIMER))
    }
}
