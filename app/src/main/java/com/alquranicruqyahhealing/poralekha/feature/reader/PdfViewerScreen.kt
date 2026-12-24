package com.alquranicruqyahhealing.poralekha.feature.reader

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculateCentroid
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import kotlin.math.roundToInt
import kotlinx.coroutines.launch

/**
 * Shows a PDF inside the app: downloaded once into the cache, then rendered page by page with
 * the platform PdfRenderer. Pinch (or double-tap) to zoom. [title] may be blank.
 */
@Composable
fun PdfViewerScreen(url: String, title: String) {
    val navigator = LocalAppNavigator.current
    val context = LocalContext.current
    val vm = appViewModel(key = "pdf:$url") { c ->
        PdfViewModel(
            c.appContext, url, title, c.httpClient, c.siteHttp, c.offlineManager,
            c.studyRepository, c.catalogRepository, c.settings, c.appScope,
        )
    }
    val state by vm.state.collectAsStateWithLifecycle()
    val keepScreenOn by vm.keepScreenOn.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var menuOpen by remember { mutableStateOf(false) }
    val webUrl = remember(url) { LinkPolicy.toHttps(url) }

    LifecycleResumeEffect(vm) {
        vm.onResumed()
        onPauseOrDispose { vm.onPaused() }
    }
    KeepScreenOn(keepScreenOn)
    LaunchedEffect(vm) { vm.messages.collect { snackbar.showSnackbar(it) } }

    fun tell(message: String) {
        scope.launch { snackbar.showSnackbar(message) }
    }

    Scaffold(
        topBar = {
            GradientTopBar(
                title = vm.displayTitle,
                subtitle = (state as? PdfState.Ready)?.let { "PDF · ${Bn.num(it.pageCount)} পৃষ্ঠা" } ?: "PDF",
                onBack = { navigator.back() },
                actions = {
                    IconButton(onClick = { ReaderIntents.share(context, webUrl, vm.displayTitle) }) {
                        Icon(Icons.Outlined.Share, contentDescription = "লিংক শেয়ার করো")
                    }
                    Box {
                        IconButton(onClick = { menuOpen = true }) {
                            Icon(Icons.Filled.MoreVert, contentDescription = "আরও অপশন")
                        }
                        DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                            @Composable
                            fun Item(label: String, icon: ImageVector, onClick: () -> Unit) {
                                DropdownMenuItem(
                                    text = { Text(label) },
                                    leadingIcon = { Icon(icon, contentDescription = null) },
                                    onClick = {
                                        menuOpen = false
                                        onClick()
                                    },
                                )
                            }
                            (state as? PdfState.Ready)?.let { ready ->
                                Item("অন্য অ্যাপে খোলো", Icons.Outlined.Apps) {
                                    if (!ReaderIntents.viewFile(context, ready.file, "application/pdf")) {
                                        tell("PDF খোলার মতো অ্যাপ পাওয়া যায়নি")
                                    }
                                }
                            }
                            Item("আবার নামাও", Icons.Outlined.Refresh) { vm.load(forceDownload = true) }
                            Item("ব্রাউজারে খোলো", Icons.AutoMirrored.Outlined.OpenInNew) {
                                if (!ReaderIntents.openInBrowser(context, webUrl)) tell("লিংকটা খোলার মতো ব্রাউজার পাওয়া যায়নি")
                            }
                        }
                    }
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            when (val current = state) {
                is PdfState.Loading -> DownloadProgress(current)
                is PdfState.Failed -> PdfError(
                    failure = current,
                    onRetry = { vm.load(forceDownload = current.reason == PdfState.Reason.DAMAGED) },
                    onBrowser = { if (!ReaderIntents.openInBrowser(context, webUrl)) tell("লিংকটা খোলার মতো ব্রাউজার পাওয়া যায়নি") },
                )
                is PdfState.Ready -> key(current) {
                    PdfPageList(
                        pageCount = current.pageCount,
                        startPage = current.startPage,
                        sharpZoomAllowed = vm.sharpZoomAllowed,
                        onPageVisible = vm::onPageVisible,
                        onUserActivity = vm::onUserActivity,
                    ) { index, renderWidth ->
                        PdfPage(vm, index, current.document.aspectRatios[index], renderWidth)
                    }
                }
            }
        }
    }
}

@Composable
private fun DownloadProgress(state: PdfState.Loading) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        val total = state.total
        if (total != null && state.bytes > 0) {
            LinearProgressIndicator(
                progress = { (state.bytes.toFloat() / total).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxWidth(0.7f),
            )
        } else {
            CircularProgressIndicator()
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text = when {
                state.checkpoint -> "যাচাই চলছে… একটু অপেক্ষা করো"
                total != null && state.bytes > 0 -> "PDF নামছে… ${Bn.bytes(state.bytes)} / ${Bn.bytes(total)}"
                state.bytes > 0 -> "PDF নামছে… ${Bn.bytes(state.bytes)}"
                else -> "PDF খুলছে…"
            },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun PdfError(failure: PdfState.Failed, onRetry: () -> Unit, onBrowser: () -> Unit) {
    val (title, message) = when (failure.reason) {
        PdfState.Reason.NETWORK -> "PDF নামানো যায়নি" to "ইন্টারনেট সংযোগ দেখে আবার চেষ্টা করো।"
        PdfState.Reason.BLOCKED -> "সাইট এখন যাচাই করছে" to
            "একটু পরে আবার চেষ্টা করো। না হলে সাইটের যেকোনো একটা পেজ একবার খুলে তারপর এখানে এসো।"
        PdfState.Reason.HTTP -> "ফাইলটা পাওয়া যায়নি" to "সার্ভার ফাইলটা দিতে পারেনি (${Bn.num(failure.httpCode)})।"
        PdfState.Reason.NOT_PDF -> "এটা PDF ফাইল নয়" to "লিংকটা ব্রাউজারে খুলে দেখতে পারো।"
        PdfState.Reason.DAMAGED -> "PDF খোলা যায়নি" to "ফাইলটা নষ্ট অথবা পাসওয়ার্ড দেওয়া। আবার নামিয়ে দেখো।"
        PdfState.Reason.TOO_LARGE -> "ফাইলটা অনেক বড়" to "এত বড় PDF অ্যাপের ভেতরে খোলা যায় না। ব্রাউজারে খুলে দেখো।"
        PdfState.Reason.UNSUPPORTED -> "এই লিংক অ্যাপে খোলা যায় না" to "শুধু ওয়েব লিংকের PDF এখানে খোলে।"
    }
    val canRetry = failure.reason != PdfState.Reason.UNSUPPORTED && failure.reason != PdfState.Reason.TOO_LARGE
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        ErrorState(
            title = title,
            message = message,
            retryLabel = if (failure.reason == PdfState.Reason.DAMAGED) "আবার নামাও" else "আবার চেষ্টা করো",
            onRetry = if (canRetry) onRetry else null,
            modifier = Modifier.weight(1f),
        )
        if (failure.reason != PdfState.Reason.UNSUPPORTED) {
            TextButton(onClick = onBrowser, modifier = Modifier.padding(bottom = 24.dp)) { Text("ব্রাউজারে খোলো") }
        }
    }
}

private const val MAX_ZOOM = 4f
private const val DOUBLE_TAP_ZOOM = 2f
private const val MAX_BASE_WIDTH_PX = 1440
private const val SHARP_FACTOR = 1.6f
internal const val PDF_PAGES_TAG = "pdf-pages"

/**
 * The pages, one under the other. Zoom scales the whole list around its top centre: the list
 * keeps scrolling vertically as usual, a two-finger pinch zooms around the fingers, and one
 * finger pans sideways while zoomed in.
 */
@Composable
internal fun PdfPageList(
    pageCount: Int,
    startPage: Int,
    sharpZoomAllowed: Boolean,
    onPageVisible: (Int) -> Unit,
    onUserActivity: () -> Unit,
    page: @Composable (index: Int, renderWidth: Int) -> Unit,
) {
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = startPage)
    var zoom by remember { mutableFloatStateOf(1f) }
    var offsetX by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(listState) {
        snapshotFlow { listState.firstVisibleItemIndex }.collect { onPageVisible(it) }
    }

    BoxWithConstraints(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceContainerHighest)
            .clipToBounds(),
    ) {
        val density = LocalDensity.current
        val widthPx = constraints.maxWidth.toFloat()
        val heightPx = constraints.maxHeight.toFloat()
        val baseWidth = constraints.maxWidth.coerceIn(1, MAX_BASE_WIDTH_PX)
        val sharp by remember { derivedStateOf { sharpZoomAllowed && zoom > 1.4f } }
        val renderWidth = if (sharp) (baseWidth * SHARP_FACTOR).roundToInt() else baseWidth

        /** Applies a new zoom keeping the point under ([focusX], [focusY]) where it is. */
        fun zoomTo(target: Float, focusX: Float, focusY: Float, panX: Float = 0f) {
            val old = zoom
            val new = target.coerceIn(1f, MAX_ZOOM)
            val fromCentre = focusX - widthPx / 2f
            val limit = widthPx * (new - 1f) / 2f
            offsetX = (fromCentre - (fromCentre - offsetX) * new / old + panX).coerceIn(-limit, limit)
            zoom = new
            if (new != old) listState.dispatchRawDelta(focusY / old - focusY / new)
        }

        // After a rotation the old sideways offset may lie outside the page.
        LaunchedEffect(widthPx) {
            val limit = widthPx * (zoom - 1f) / 2f
            offsetX = offsetX.coerceIn(-limit, limit)
        }

        // The gestures live on the parent of the list, never on a sibling drawn over it: a sibling
        // on top would receive every touch and the list below none at all. In the Initial pass the
        // parent sees events first: two fingers are taken before the list gets them; one finger
        // is only watched for a sideways pan while zoomed in, the list keeps the vertical scroll.
        // Keyed on the width, which [zoomTo] captures and which changes on rotation.
        Box(
            Modifier
                .fillMaxSize()
                .pointerInput(widthPx) {
                    awaitEachGesture {
                        awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                        onUserActivity()
                        do {
                            val event = awaitPointerEvent(PointerEventPass.Initial)
                            val fingers = event.changes.count { it.pressed }
                            if (fingers >= 2) {
                                val centroid = event.calculateCentroid(useCurrent = true)
                                val pan = event.calculatePan()
                                if (centroid != Offset.Unspecified) {
                                    zoomTo(zoom * event.calculateZoom(), centroid.x, centroid.y, pan.x)
                                    listState.dispatchRawDelta(-pan.y / zoom)
                                }
                                event.changes.forEach { it.consume() }
                            } else if (fingers == 1 && zoom > 1f) {
                                val limit = widthPx * (zoom - 1f) / 2f
                                offsetX = (offsetX + event.calculatePan().x).coerceIn(-limit, limit)
                            }
                        } while (event.changes.any { it.pressed })
                    }
                }
                .pointerInput(widthPx) {
                    detectTapGestures(
                        onDoubleTap = { tap -> zoomTo(if (zoom > 1.05f) 1f else DOUBLE_TAP_ZOOM, tap.x, tap.y) },
                    )
                },
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .testTag(PDF_PAGES_TAG)
                    .graphicsLayer {
                        scaleX = zoom
                        scaleY = zoom
                        translationX = offsetX
                        transformOrigin = TransformOrigin(0.5f, 0f)
                    },
                // Only the top 1/zoom of the list is on screen: let the last page scroll into it.
                contentPadding = PaddingValues(
                    top = 8.dp,
                    bottom = with(density) { (heightPx * (1f - 1f / zoom)).toDp() } + 72.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(count = pageCount, key = { it }) { index -> page(index, renderWidth) }
            }
        }

        PageIndicator(listState, pageCount, Modifier.align(Alignment.BottomCenter))
    }
}

@Composable
private fun PdfPage(vm: PdfViewModel, index: Int, aspectRatio: Float, renderWidth: Int) {
    // The previous bitmap stays on screen while a sharper one is being rendered.
    var bitmap by remember(index) { mutableStateOf<ImageBitmap?>(null) }
    LaunchedEffect(index, renderWidth) {
        vm.bitmap(index, renderWidth)?.let { bitmap = it.asImageBitmap() }
    }
    Box(
        Modifier
            .fillMaxWidth()
            .aspectRatio(1f / aspectRatio)
            .background(Color.White),
        contentAlignment = Alignment.Center,
    ) {
        val image = bitmap
        if (image != null) {
            Image(
                bitmap = image,
                contentDescription = "পৃষ্ঠা ${Bn.num(index + 1)}",
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize(),
            )
        } else {
            CircularProgressIndicator(Modifier.size(28.dp), strokeWidth = 2.5.dp, color = Color(0xFF15803D))
        }
    }
}

@Composable
private fun PageIndicator(listState: LazyListState, pageCount: Int, modifier: Modifier = Modifier) {
    val current by remember { derivedStateOf { listState.firstVisibleItemIndex + 1 } }
    Surface(
        modifier = modifier.padding(bottom = 16.dp),
        color = MaterialTheme.colorScheme.inverseSurface.copy(alpha = 0.88f),
        contentColor = MaterialTheme.colorScheme.inverseOnSurface,
        shape = RoundedCornerShape(50),
    ) {
        Text(
            text = "পৃষ্ঠা ${Bn.fraction(current.coerceAtMost(pageCount), pageCount)}",
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
        )
    }
}
