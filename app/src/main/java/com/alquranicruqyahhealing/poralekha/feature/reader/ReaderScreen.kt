package com.alquranicruqyahhealing.poralekha.feature.reader

import android.view.View
import android.webkit.WebChromeClient
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.NoteAdd
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.DownloadForOffline
import androidx.compose.material.icons.outlined.FormatSize
import androidx.compose.material.icons.outlined.Fullscreen
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.OfflinePin
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.TopLevelTab
import com.alquranicruqyahhealing.poralekha.core.offline.DownloadInfo
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.components.brandGradient
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import java.util.WeakHashMap
import kotlin.math.roundToInt
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

/**
 * The in-app reader: shows a page of the study site (or, for links that leave the site, a plain
 * in-app browser on top of it). [title] may be blank; it is only shown until the page reports
 * its own title. PDF URLs are handed to [PdfViewerScreen]. A new [request] number asks for [url]
 * again although this reader may already have been opened with it (a link tapped in another app).
 */
@Composable
fun ReaderScreen(url: String, title: String, request: Long = 0L) {
    if (remember(url) { LinkPolicy.classify(url) is LinkTarget.Pdf }) {
        PdfViewerScreen(url = url, title = title)
        return
    }

    val navigator = LocalAppNavigator.current
    val container = LocalAppContainer.current
    val context = LocalContext.current
    val vm = appViewModel(key = "reader") { c ->
        ReaderViewModel(c.appContext, c.studyRepository, c.settings, c.offlineManager, c.catalogRepository, c.appScope)
    }

    val site by vm.site.collectAsStateWithLifecycle()
    val external by vm.external.collectAsStateWithLifecycle()
    val active = external ?: site
    val idle = remember { MutableStateFlow(SessionState()) }
    val session by (active?.state ?: idle).collectAsStateWithLifecycle()
    val page by vm.page.collectAsStateWithLifecycle()
    val problem by vm.problem.collectAsStateWithLifecycle()
    val chromeVisible by vm.chromeVisible.collectAsStateWithLifecycle()
    val online by vm.online.collectAsStateWithLifecycle()
    val textZoom by vm.textZoom.collectAsStateWithLifecycle()
    val keepScreenOn by vm.keepScreenOn.collectAsStateWithLifecycle()
    val jsDialog by vm.jsDialog.collectAsStateWithLifecycle()
    val fileChooser by vm.fileChooser.collectAsStateWithLifecycle()

    var menuOpen by remember { mutableStateOf(false) }
    var findOpen by rememberSaveable { mutableStateOf(false) }
    var findQuery by rememberSaveable { mutableStateOf("") }
    var textSizeOpen by remember { mutableStateOf(false) }
    var focusMode by rememberSaveable { mutableStateOf(false) }
    // The site page on screen, kept across process death so the reader reopens where it was.
    var lastPageUrl by rememberSaveable(url, request) { mutableStateOf("") }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // Theme first: the document-start script has to be in place before the first page loads.
    val themeMode by container.settings.themeMode.collectAsStateWithLifecycle(initialValue = null)
    val dark = PoralekhaTheme.brand.isDark
    val background = MaterialTheme.colorScheme.background
    LaunchedEffect(themeMode, dark, background) {
        themeMode?.let { vm.setTheme(PageTheme.of(it, dark), background.toArgb()) }
    }
    LaunchedEffect(url, request, themeMode != null) {
        if (themeMode != null) vm.open(url, title, resumeUrl = lastPageUrl.ifEmpty { null }, request = request)
    }
    LaunchedEffect(page.url) { if (page.isPage) lastPageUrl = page.url }

    DisposableEffect(vm) {
        vm.onUiAttached()
        onDispose { vm.onUiDetached() }
    }
    LifecycleResumeEffect(vm) {
        vm.onResumed()
        onPauseOrDispose { vm.onPaused() }
    }
    KeepScreenOn(keepScreenOn)
    ImmersiveMode(focusMode)

    fun closeFind() {
        findOpen = false
        findQuery = ""
        vm.closeFind()
    }
    BackHandler {
        when {
            findOpen -> closeFind()
            focusMode -> focusMode = false
            vm.goBack() -> Unit
            else -> navigator.back()
        }
    }

    LaunchedEffect(vm) {
        vm.events.collect { event ->
            when (event) {
                is ReaderEvent.OpenPdf -> navigator.openPdf(event.url, event.title)
                is ReaderEvent.OpenSystem ->
                    if (!ReaderIntents.openSystem(context, event.url)) {
                        launch { snackbar.showSnackbar("এই লিংক খোলার মতো অ্যাপ পাওয়া যায়নি") }
                    }
                is ReaderEvent.OpenInBrowser ->
                    if (!ReaderIntents.openInBrowser(context, event.url)) {
                        launch { snackbar.showSnackbar("লিংকটা খোলার মতো ব্রাউজার পাওয়া যায়নি") }
                    }
                ReaderEvent.ExitToLibrary -> navigator.openTabRoot(TopLevelTab.LIBRARY)
                is ReaderEvent.Message -> launch {
                    snackbar.currentSnackbarData?.dismiss()
                    val result = snackbar.showSnackbar(event.text, event.action?.label, duration = SnackbarDuration.Short)
                    if (result == SnackbarResult.ActionPerformed) {
                        when (event.action) {
                            ReaderEvent.Action.DOWNLOADS -> navigator.openDownloads()
                            ReaderEvent.Action.EXAM_HISTORY -> navigator.openExamHistory()
                            null -> Unit
                        }
                    }
                }
            }
        }
    }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        vm.answerFileChooser(WebChromeClient.FileChooserParams.parseResult(result.resultCode, result.data))
    }
    LaunchedEffect(fileChooser) {
        fileChooser?.let { request ->
            runCatching { picker.launch(request.intent) }.onFailure { vm.answerFileChooser(null) }
        }
    }

    val isExternal = external != null
    val shownTitle = session.title.ifBlank { if (isExternal) "" else page.title.ifBlank { vm.initialTitle } }
    val shownUrl = session.url.ifBlank { url }
    val toolbarVisible = findOpen || problem != null || session.error != null || (!focusMode && chromeVisible)

    Box(
        Modifier
            .fillMaxSize()
            .background(background),
    ) {
        Column(Modifier.fillMaxSize()) {
            ReaderTopBar(visible = toolbarVisible) {
                if (findOpen) {
                    FindBar(
                        query = findQuery,
                        result = session.find,
                        onQueryChange = {
                            findQuery = it
                            vm.find(it)
                        },
                        onNext = { vm.findNext(true) },
                        onPrevious = { vm.findNext(false) },
                        onClose = ::closeFind,
                    )
                } else {
                    Toolbar(
                        title = shownTitle.ifBlank { if (isExternal) LinkPolicy.hostOf(shownUrl) else "পড়ালেখা" },
                        subtitle = if (isExternal) null else subtitleOf(page, online),
                        host = if (isExternal) LinkPolicy.hostOf(shownUrl) else null,
                        savedOffline = !isExternal && page.download?.isDone == true,
                        onBack = { if (!vm.goBack()) navigator.back() },
                    ) {
                        if (!isExternal && page.isPage) {
                            IconButton(onClick = vm::toggleBookmark) {
                                Icon(
                                    if (page.bookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = if (page.bookmarked) "বুকমার্ক সরাও" else "বুকমার্ক করো",
                                )
                            }
                            IconButton(onClick = vm::toggleDone) {
                                Icon(
                                    if (page.done) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                                    contentDescription = if (page.done) "সম্পন্ন চিহ্ন তুলে নাও" else "সম্পন্ন হিসেবে চিহ্নিত করো",
                                )
                            }
                        }
                        Box {
                            IconButton(onClick = { menuOpen = true }) {
                                Icon(Icons.Filled.MoreVert, contentDescription = "আরও অপশন")
                            }
                            ReaderMenu(
                                expanded = menuOpen,
                                onDismiss = { menuOpen = false },
                                hasSession = active != null,
                                isExternal = isExternal,
                                page = page,
                                keepScreenOn = keepScreenOn,
                                onFind = { findOpen = true },
                                onTextSize = { textSizeOpen = true },
                                onNote = {
                                    navigator.openNoteEditor(pageUrl = page.url, pageTitle = shownTitle.ifBlank { page.title })
                                },
                                onOffline = vm::toggleOffline,
                                onReload = vm::reload,
                                onFocus = { focusMode = true },
                                onKeepScreenOn = vm::setKeepScreenOn,
                                onShare = { ReaderIntents.share(context, shownUrl, shownTitle) },
                                onBrowser = {
                                    if (!ReaderIntents.openInBrowser(context, shownUrl)) {
                                        scope.launch { snackbar.showSnackbar("লিংকটা খোলার মতো ব্রাউজার পাওয়া যায়নি") }
                                    }
                                },
                                onClose = { navigator.back() },
                            )
                        }
                    }
                }
            }

            Box(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom)),
            ) {
                site?.let { key(it) { SessionView(it, covered = isExternal) } }
                external?.let { key(it) { SessionView(it, covered = false) } }

                val error = session.error
                when {
                    problem != null -> ProblemState(problem, onRetry = vm::reopenAfterCrash)
                    error != null -> PageErrorState(
                        error = error,
                        online = online,
                        isExternal = isExternal,
                        onRetry = vm::reload,
                        onDownloads = navigator::openDownloads,
                        onBrowser = { ReaderIntents.openInBrowser(context, error.url) },
                    )
                    active == null || !session.painted -> Surface(Modifier.fillMaxSize(), color = background) {
                        LoadingState(message = "পেজ খুলছে…")
                    }
                }

                if (session.loading && session.error == null && problem == null) {
                    LinearProgressIndicator(
                        progress = { session.progress.coerceIn(5, 100) / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(3.dp)
                            .align(Alignment.TopCenter),
                    )
                }
                androidx.compose.animation.AnimatedVisibility(
                    visible = session.checkpoint && session.error == null,
                    enter = fadeIn(),
                    exit = fadeOut(),
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 12.dp),
                ) { CheckpointHint() }

                active?.let { PullIndicator(it, Modifier.align(Alignment.TopCenter)) }

                if (focusMode) {
                    FilledTonalIconButton(
                        onClick = { focusMode = false },
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(12.dp)
                            .alpha(0.72f),
                    ) { Icon(Icons.Filled.FullscreenExit, contentDescription = "ফোকাস মোড বন্ধ করো") }
                }
                SnackbarHost(snackbar, Modifier.align(Alignment.BottomCenter))
            }
        }
    }

    jsDialog?.let { request -> JsDialog(request, onAnswer = { ok, value -> vm.answerJsDialog(request, ok, value) }) }

    if (textSizeOpen) {
        TextSizeSheet(
            saved = textZoom,
            onPreview = vm::previewTextZoom,
            onSave = vm::saveTextZoom,
            onDismiss = {
                textSizeOpen = false
                vm.previewTextZoom(textZoom)
            },
        )
    }
}

private fun subtitleOf(page: PageUi, online: Boolean): String? =
    listOfNotNull(if (online) null else "অফলাইন", page.sectionTitle.ifBlank { null }).joinToString(" · ").ifEmpty { null }

/** Hosts a session's WebView. The WebView itself belongs to the ViewModel and is only borrowed. */
@Composable
private fun SessionView(session: ReaderSession, covered: Boolean) {
    val context = LocalContext.current
    AndroidView(
        factory = {
            session.attach(context)
            session.webView
        },
        update = { it.visibility = if (covered) View.INVISIBLE else View.VISIBLE },
        onRelease = { session.detach() },
        modifier = Modifier.fillMaxSize(),
    )
}

/**
 * The gradient strip behind the status bar is always there (its icons are light); the toolbar
 * row below it folds away while the student scrolls down and in focus mode.
 */
@Composable
private fun ReaderTopBar(visible: Boolean, content: @Composable () -> Unit) {
    val brand = PoralekhaTheme.brand
    Column(
        Modifier
            .fillMaxWidth()
            .brandGradient(brand)
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal)),
    ) {
        AnimatedVisibility(visible = visible, enter = expandVertically(), exit = shrinkVertically()) {
            CompositionLocalProvider(LocalContentColor provides brand.onGradient) { content() }
        }
    }
}

@Composable
private fun Toolbar(
    title: String,
    subtitle: String?,
    host: String?,
    savedOffline: Boolean,
    onBack: () -> Unit,
    actions: @Composable () -> Unit,
) {
    Row(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "পেছনে যাও")
        }
        Column(
            Modifier
                .weight(1f)
                .padding(horizontal = 4.dp, vertical = 6.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.semantics { heading() },
            )
            if (host != null) {
                // Not a page of the study site: say clearly whose page this is.
                Surface(
                    color = LocalContentColor.current.copy(alpha = 0.18f),
                    contentColor = LocalContentColor.current,
                    shape = RoundedCornerShape(50),
                ) {
                    Row(Modifier.padding(horizontal = 8.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.Public, contentDescription = "বাইরের সাইট", modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(host, style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            } else if (subtitle != null || savedOffline) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (savedOffline) {
                        Icon(Icons.Outlined.OfflinePin, contentDescription = "অফলাইনে সেভ করা আছে", modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(4.dp))
                    }
                    Text(
                        text = subtitle ?: "অফলাইনে সেভ করা",
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
        actions()
    }
}

@Composable
private fun FindBar(
    query: String,
    result: FindResult?,
    onQueryChange: (String) -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onClose: () -> Unit,
) {
    val focus = remember { FocusRequester() }
    LaunchedEffect(Unit) { runCatching { focus.requestFocus() } }
    val color = LocalContentColor.current
    Row(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onClose) { Icon(Icons.Filled.Close, contentDescription = "খোঁজা বন্ধ করো") }
        Box(
            Modifier
                .weight(1f)
                .padding(horizontal = 4.dp),
            contentAlignment = Alignment.CenterStart,
        ) {
            if (query.isEmpty()) {
                Text("এই পেজে খুঁজো", style = MaterialTheme.typography.bodyLarge, color = color.copy(alpha = 0.7f))
            }
            BasicTextField(
                value = query,
                onValueChange = onQueryChange,
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyLarge.copy(color = color),
                cursorBrush = SolidColor(color),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onNext() }),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focus),
            )
        }
        if (query.isNotEmpty() && result != null && result.done) {
            Text(
                text = if (result.total == 0) "মিল নেই" else Bn.fraction(result.active, result.total),
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(horizontal = 4.dp),
            )
        }
        val hasMatches = (result?.total ?: 0) > 0
        IconButton(onClick = onPrevious, enabled = hasMatches) {
            Icon(Icons.Filled.KeyboardArrowUp, contentDescription = "আগের মিল")
        }
        IconButton(onClick = onNext, enabled = hasMatches) {
            Icon(Icons.Filled.KeyboardArrowDown, contentDescription = "পরের মিল")
        }
    }
}

@Composable
private fun ReaderMenu(
    expanded: Boolean,
    onDismiss: () -> Unit,
    hasSession: Boolean,
    isExternal: Boolean,
    page: PageUi,
    keepScreenOn: Boolean,
    onFind: () -> Unit,
    onTextSize: () -> Unit,
    onNote: () -> Unit,
    onOffline: () -> Unit,
    onReload: () -> Unit,
    onFocus: () -> Unit,
    onKeepScreenOn: (Boolean) -> Unit,
    onShare: () -> Unit,
    onBrowser: () -> Unit,
    onClose: () -> Unit,
) {
    DropdownMenu(expanded = expanded, onDismissRequest = onDismiss) {
        @Composable
        fun Item(label: String, icon: ImageVector, onClick: () -> Unit) {
            DropdownMenuItem(
                text = { Text(label) },
                leadingIcon = { Icon(icon, contentDescription = null) },
                onClick = {
                    onDismiss()
                    onClick()
                },
            )
        }
        if (hasSession) {
            if (isExternal) Item("ব্রাউজারে খোলো", Icons.AutoMirrored.Outlined.OpenInNew, onBrowser)
            Item("পেজে খুঁজো", Icons.Outlined.Search, onFind)
            Item("লেখার আকার", Icons.Outlined.FormatSize, onTextSize)
            if (!isExternal && page.isPage) {
                Item("এই পেজ নিয়ে নোট লেখো", Icons.AutoMirrored.Outlined.NoteAdd, onNote)
                val (label, icon) = offlineAction(page.download)
                Item(label, icon, onOffline)
            }
            Item("আবার লোড করো", Icons.Outlined.Refresh, onReload)
            Item("ফোকাস মোড", Icons.Outlined.Fullscreen, onFocus)
            DropdownMenuItem(
                text = { Text("স্ক্রিন জ্বালিয়ে রাখো") },
                leadingIcon = { Icon(Icons.Outlined.LightMode, contentDescription = null) },
                trailingIcon = { Checkbox(checked = keepScreenOn, onCheckedChange = null) },
                onClick = { onKeepScreenOn(!keepScreenOn) },
            )
            HorizontalDivider()
            Item("লিংক শেয়ার করো", Icons.Outlined.Share, onShare)
            if (!isExternal) Item("ব্রাউজারে খোলো", Icons.AutoMirrored.Outlined.OpenInNew, onBrowser)
        }
        Item("রিডার বন্ধ করো", Icons.Filled.Close, onClose)
    }
}

private fun offlineAction(download: DownloadInfo?): Pair<String, ImageVector> = when (download?.status) {
    null -> "অফলাইনে সেভ করো" to Icons.Outlined.DownloadForOffline
    DownloadStatus.FAILED -> "আবার সেভ করার চেষ্টা করো" to Icons.Outlined.DownloadForOffline
    DownloadStatus.QUEUED, DownloadStatus.RUNNING -> "সেভ হচ্ছে… বাতিল করো" to Icons.Filled.Close
    DownloadStatus.DONE -> "অফলাইন কপি মুছে ফেলো" to Icons.Outlined.DeleteOutline
}

/** The Vercel checkpoint is solving itself in the page: tell the student to hold on. */
@Composable
private fun CheckpointHint() {
    Surface(
        color = MaterialTheme.colorScheme.inverseSurface,
        contentColor = MaterialTheme.colorScheme.inverseOnSurface,
        shape = RoundedCornerShape(50),
        shadowElevation = 4.dp,
    ) {
        Row(Modifier.padding(horizontal = 14.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            CircularProgressIndicator(
                modifier = Modifier.size(16.dp),
                strokeWidth = 2.dp,
                color = MaterialTheme.colorScheme.inverseOnSurface,
            )
            Spacer(Modifier.width(10.dp))
            Text("যাচাই চলছে… একটু অপেক্ষা করো", style = MaterialTheme.typography.labelLarge)
        }
    }
}

/** Follows the finger while the page is pulled down from its top; letting go far enough reloads. */
@Composable
private fun PullIndicator(session: ReaderSession, modifier: Modifier = Modifier) {
    val pullPx by session.pull.collectAsStateWithLifecycle()
    if (pullPx <= 0f) return
    val thresholdPx = with(LocalDensity.current) { ReaderViewModel.PULL_THRESHOLD_DP.dp.toPx() }
    val fraction = (pullPx / thresholdPx).coerceIn(0f, 1f)
    Surface(
        modifier = modifier
            .offset { IntOffset(0, (pullPx.coerceAtMost(thresholdPx * 1.4f) - 40.dp.toPx()).roundToInt()) }
            .size(40.dp),
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        shadowElevation = 4.dp,
    ) {
        Box(contentAlignment = Alignment.Center) {
            if (fraction >= 1f) {
                Icon(Icons.Outlined.Refresh, contentDescription = "ছেড়ে দিলে আবার লোড হবে", tint = MaterialTheme.colorScheme.primary)
            } else {
                CircularProgressIndicator(progress = { fraction }, modifier = Modifier.size(22.dp), strokeWidth = 2.5.dp)
            }
        }
    }
}

@Composable
private fun ProblemState(problem: ReaderProblem?, onRetry: () -> Unit) {
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        when (problem) {
            is ReaderProblem.Crashed -> ErrorState(
                title = "পেজটা হঠাৎ বন্ধ হয়ে গেছে",
                message = "ফোনের মেমোরি কম থাকলে এমন হতে পারে। আবার খুলে দেখো।",
                retryLabel = "আবার খোলো",
                onRetry = onRetry,
            )
            ReaderProblem.NoWebView -> ErrorState(
                title = "পেজ দেখানো যাচ্ছে না",
                message = "ফোনের \"Android System WebView\" বন্ধ আছে বা আপডেট হচ্ছে। Play Store থেকে সেটা চালু বা আপডেট করে আবার এসো।",
            )
            is ReaderProblem.Unsupported, null -> ErrorState(
                title = "এই লিংক অ্যাপে খোলা যায় না",
                message = (problem as? ReaderProblem.Unsupported)?.url.orEmpty().take(200),
            )
        }
    }
}

@Composable
private fun PageErrorState(
    error: PageError,
    online: Boolean,
    isExternal: Boolean,
    onRetry: () -> Unit,
    onDownloads: () -> Unit,
    onBrowser: () -> Unit,
) {
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            val (title, message) = when {
                error.kind == PageError.Kind.SSL ->
                    "নিরাপদ সংযোগ করা যায়নি" to "ফোনের তারিখ ও সময় ঠিক আছে কি না দেখে আবার চেষ্টা করো।"
                !online -> "ইন্টারনেট সংযোগ নেই" to
                    "নেট চালু করে আবার চেষ্টা করো। আগে থেকে অফলাইনে সেভ করা পেজ নেট ছাড়াই পড়া যায়।"
                else -> "পেজটা লোড করা যায়নি" to "সংযোগে সমস্যা হচ্ছে। একটু পরে আবার চেষ্টা করো।"
            }
            ErrorState(
                title = title,
                message = message,
                icon = Icons.Outlined.CloudOff,
                onRetry = onRetry,
                modifier = Modifier.weight(1f),
            )
            Row(Modifier.padding(bottom = 24.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (isExternal) {
                    TextButton(onClick = onBrowser) { Text("ব্রাউজারে খোলো") }
                } else if (!online) {
                    TextButton(onClick = onDownloads) { Text("সেভ করা পেজগুলো দেখো") }
                }
            }
        }
    }
}

@Composable
private fun JsDialog(request: JsDialogRequest, onAnswer: (confirmed: Boolean, value: String) -> Unit) {
    var value by remember(request) { mutableStateOf(request.defaultValue) }
    AlertDialog(
        onDismissRequest = { onAnswer(false, "") },
        text = {
            Column {
                Text(request.message)
                if (request.kind == JsDialogRequest.Kind.PROMPT) {
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(value = value, onValueChange = { value = it }, singleLine = true)
                }
            }
        },
        confirmButton = { TextButton(onClick = { onAnswer(true, value) }) { Text("ঠিক আছে") } },
        dismissButton = if (request.kind == JsDialogRequest.Kind.ALERT) {
            null
        } else {
            { TextButton(onClick = { onAnswer(false, "") }) { Text("বাতিল") } }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TextSizeSheet(saved: Int, onPreview: (Int) -> Unit, onSave: (Int) -> Unit, onDismiss: () -> Unit) {
    var value by remember { mutableFloatStateOf(saved.toFloat()) }
    fun percent(): Int = (value / 10f).roundToInt() * 10
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(Modifier.padding(start = 24.dp, end = 24.dp, bottom = 24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "লেখার আকার",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f),
                )
                Text(Bn.percent(percent()), style = MaterialTheme.typography.titleMedium)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("ক", style = MaterialTheme.typography.bodySmall)
                Slider(
                    value = value,
                    onValueChange = {
                        value = it
                        onPreview(percent())
                    },
                    onValueChangeFinished = { onSave(percent()) },
                    valueRange = MIN_ZOOM.toFloat()..MAX_ZOOM.toFloat(),
                    steps = (MAX_ZOOM - MIN_ZOOM) / 10 - 1,
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 12.dp),
                )
                Text("ক", style = MaterialTheme.typography.headlineSmall)
            }
            TextButton(
                onClick = {
                    value = 100f
                    onPreview(100)
                    onSave(100)
                },
                enabled = percent() != 100,
            ) { Text("স্বাভাবিক আকারে ফেরাও") }
        }
    }
}

private const val MIN_ZOOM = 80
private const val MAX_ZOOM = 200

@Composable
internal fun KeepScreenOn(enabled: Boolean) {
    val view = LocalView.current
    DisposableEffect(view, enabled) {
        if (enabled) ScreenOnRequests.acquire(view)
        onDispose { if (enabled) ScreenOnRequests.release(view) }
    }
}

/**
 * Counts who wants the screen to stay on. All screens share the activity's one compose view, and
 * during a transition the new screen asks before the old one is disposed: a plain flag would be
 * cleared by the screen that leaves. Main thread only.
 */
internal object ScreenOnRequests {
    private val counts = WeakHashMap<View, Int>()

    fun acquire(view: View) {
        counts[view] = (counts[view] ?: 0) + 1
        view.keepScreenOn = true
    }

    fun release(view: View) {
        val left = (counts[view] ?: 0) - 1
        if (left > 0) {
            counts[view] = left
        } else {
            counts.remove(view)
            view.keepScreenOn = false
        }
    }
}

/** Focus mode: hides the system bars as well; a swipe from the edge shows them for a moment. */
@Composable
private fun ImmersiveMode(enabled: Boolean) {
    val window = LocalActivity.current?.window ?: return
    val view = LocalView.current
    DisposableEffect(window, view, enabled) {
        val controller = WindowCompat.getInsetsController(window, view)
        if (enabled) {
            controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            controller.hide(WindowInsetsCompat.Type.systemBars())
        }
        onDispose { if (enabled) controller.show(WindowInsetsCompat.Type.systemBars()) }
    }
}
