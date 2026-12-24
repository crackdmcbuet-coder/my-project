package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import com.alquranicruqyahhealing.poralekha.feature.planner.data.PlannerDao
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

/**
 * What a student can do with a catalog page from a list (the long-press sheet). Every action
 * returns the short confirmation to show.
 */
class PageActions(
    private val study: StudyRepository,
    private val offline: OfflineManager,
    private val plannerDao: PlannerDao,
    private val clock: Clock,
) {
    constructor(container: AppContainer) : this(
        container.studyRepository,
        container.offlineManager,
        container.database.plannerDao(),
        container.clock,
    )

    suspend fun toggleBookmark(page: CatalogPage): String =
        if (study.toggleBookmark(page.url, page.name, page.sectionTitle, page.kind)) "বুকমার্কে রাখা হয়েছে"
        else "বুকমার্ক থেকে সরানো হয়েছে"

    suspend fun setDone(page: CatalogPage, done: Boolean): String {
        study.setDone(page.url, done, page.name, page.sectionTitle, page.kind)
        return if (done) "“শেষ” হিসেবে চিহ্ন দেওয়া হয়েছে" else "“শেষ” চিহ্ন তুলে নেওয়া হয়েছে"
    }

    suspend fun saveOffline(page: CatalogPage): String {
        offline.enqueue(page.url, page.name)
        return "অফলাইনে রাখার জন্য ডাউনলোডের তালিকায় যোগ হয়েছে"
    }

    suspend fun removeOffline(page: CatalogPage): String {
        offline.remove(page.url)
        return "অফলাইন কপি মুছে ফেলা হয়েছে"
    }

    /** Adds the page to today's plan unless today already has a task for it. */
    suspend fun addToTodayPlan(page: CatalogPage): String {
        val today = clock.todayKey()
        val key = page.key
        if (plannerDao.observeForDate(today).first().any { it.pageUrl == key }) return "এটা আগে থেকেই আজকের প্ল্যানে আছে"
        plannerDao.insert(
            PlannerTaskEntity(
                title = page.name,
                date = today,
                pageUrl = key,
                pageTitle = page.name,
                createdAt = clock.now(),
            ),
        )
        return "আজকের প্ল্যানে যোগ হয়েছে"
    }
}

/** Base for screens that list catalog pages: runs [PageActions] and queues their confirmations. */
abstract class PageActionViewModel(private val actions: PageActions) : ViewModel() {
    private val _messages = Channel<String>(Channel.BUFFERED)

    /** One-off confirmations for a snackbar. */
    val messages: Flow<String> = _messages.receiveAsFlow()

    fun toggleBookmark(page: CatalogPage) = act { actions.toggleBookmark(page) }
    fun setDone(page: CatalogPage, done: Boolean) = act { actions.setDone(page, done) }
    fun saveOffline(page: CatalogPage) = act { actions.saveOffline(page) }
    fun removeOffline(page: CatalogPage) = act { actions.removeOffline(page) }
    fun addToTodayPlan(page: CatalogPage) = act { actions.addToTodayPlan(page) }

    protected fun say(message: String) {
        _messages.trySend(message)
    }

    private fun act(block: suspend () -> String) {
        viewModelScope.launch {
            val message = try {
                block()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                "কাজটা করা যায়নি। আবার চেষ্টা করো।"
            }
            _messages.send(message)
        }
    }
}
