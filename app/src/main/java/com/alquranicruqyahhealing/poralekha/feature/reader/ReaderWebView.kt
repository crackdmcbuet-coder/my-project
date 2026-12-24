package com.alquranicruqyahhealing.poralekha.feature.reader

import android.annotation.SuppressLint
import android.content.Context
import android.view.MotionEvent
import android.webkit.WebView

/**
 * The reader's WebView. On top of the platform view it reports:
 * - a pull-down gesture at the very top of the page (pull-to-refresh). The pull only starts
 *   after the page itself refused to scroll further up ([onOverScrolled] with a clamped Y), so
 *   pages that handle touches themselves (the pannable mind maps) never trigger a reload;
 * - touches, as a sign that the student is still reading;
 * - the full height of the document, for the scroll percentage.
 */
@SuppressLint("ViewConstructor")
class ReaderWebView(context: Context) : WebView(context) {
    /** Pull distance in px while the finger is down; 0 when the pull is abandoned. */
    var onPull: ((Float) -> Unit)? = null

    /** The finger was lifted after a pull of this many px. */
    var onPullEnd: ((Float) -> Unit)? = null
    var onUserTouch: (() -> Unit)? = null

    private var touching = false
    private var overscrolledTop = false
    private var pulling = false
    private var pullStartY = 0f
    private var pullDistance = 0f

    /** Height of the whole document in px (the protected View API made readable). */
    val contentHeightPx: Int get() = computeVerticalScrollRange()

    override fun onOverScrolled(scrollX: Int, scrollY: Int, clampedX: Boolean, clampedY: Boolean) {
        super.onOverScrolled(scrollX, scrollY, clampedX, clampedY)
        if (touching && clampedY && scrollY <= 0) overscrolledTop = true
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                touching = true
                overscrolledTop = false
                endPull(completed = false)
                onUserTouch?.invoke()
            }
            MotionEvent.ACTION_MOVE -> trackPull(event)
            MotionEvent.ACTION_POINTER_DOWN -> endPull(completed = false)
            MotionEvent.ACTION_UP -> {
                touching = false
                endPull(completed = true)
            }
            MotionEvent.ACTION_CANCEL -> {
                touching = false
                endPull(completed = false)
            }
        }
        return super.onTouchEvent(event)
    }

    private fun trackPull(event: MotionEvent) {
        if (event.pointerCount != 1 || scrollY > 0) {
            endPull(completed = false)
            return
        }
        if (!pulling) {
            if (!overscrolledTop) return
            pulling = true
            pullStartY = event.rawY
        }
        pullDistance = ((event.rawY - pullStartY) * PULL_RESISTANCE).coerceAtLeast(0f)
        onPull?.invoke(pullDistance)
    }

    private fun endPull(completed: Boolean) {
        if (!pulling) return
        val distance = pullDistance
        pulling = false
        pullDistance = 0f
        overscrolledTop = false
        if (completed) onPullEnd?.invoke(distance) else onPull?.invoke(0f)
    }

    private companion object {
        const val PULL_RESISTANCE = 0.5f
    }
}
