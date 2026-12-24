package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.NoteAdd
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Downloading
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.CatalogSection
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.KindChip
import com.alquranicruqyahhealing.poralekha.core.ui.components.PageBadges
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

/** Pages from this size up ask before being downloaded on a metered connection. */
private const val HEAVY_PAGE_BYTES = 3L * 1_048_576L

/** [text] with every match of the search [words] emphasised. */
@Composable
fun highlighted(text: String, words: List<String>): AnnotatedString {
    val style = SpanStyle(
        background = MaterialTheme.colorScheme.tertiaryContainer,
        color = MaterialTheme.colorScheme.onTertiaryContainer,
        fontWeight = FontWeight.Bold,
    )
    return remember(text, words, style) {
        val ranges = SearchHighlighter.ranges(text, words)
        if (ranges.isEmpty()) AnnotatedString(text)
        else buildAnnotatedString {
            append(text)
            ranges.forEach { addStyle(style, it.first, it.last + 1) }
        }
    }
}

/**
 * A catalog page in a list: tap opens it, long-press (or the ⋮ button) opens its actions. Shows
 * the kind, size and the done / bookmark / offline marks; [highlight] emphasises search words.
 */
@OptIn(ExperimentalFoundationApi::class, ExperimentalLayoutApi::class)
@Composable
fun LibraryPageRow(
    page: CatalogPage,
    onClick: () -> Unit,
    onMore: () -> Unit,
    modifier: Modifier = Modifier,
    badges: PageBadges = PageBadges.None,
    downloading: Boolean = false,
    showSection: Boolean = false,
    highlight: List<String> = emptyList(),
) {
    Column(
        modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = onClick,
                onLongClick = onMore,
                onLongClickLabel = "আরও অপশন",
                role = Role.Button,
            ),
    ) {
        Row(
            modifier = Modifier
                .heightIn(min = 64.dp)
                .padding(start = 16.dp, top = 10.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = highlighted(page.name, highlight),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                if (page.desc.isNotBlank()) {
                    Text(
                        text = highlighted(page.desc, highlight),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Spacer(Modifier.height(4.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    KindChip(page.kind, page.type)
                    val meta = listOfNotNull(
                        page.sectionTitle.takeIf { showSection && it.isNotBlank() },
                        page.sizeLabel.takeIf { it.isNotBlank() },
                    ).joinToString(" · ")
                    if (meta.isNotEmpty()) MetaText(meta, Modifier.align(Alignment.CenterVertically))
                    MarkIcons(badges, downloading, Modifier.align(Alignment.CenterVertically))
                }
            }
            IconButton(onClick = onMore) {
                Icon(
                    Icons.Filled.MoreVert,
                    contentDescription = "${page.name}: আরও অপশন",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        ReadingProgress(badges)
    }
}

/**
 * A page the app stored by URL (bookmark, history entry): it may have left the catalog, so it is
 * drawn from the stored title and kind. [meta] is the small grey line ("সাধারণ জ্ঞান · গতকাল").
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StoredPageRow(
    title: String,
    kind: String,
    type: ContentType,
    meta: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    badges: PageBadges = PageBadges.None,
    trailing: @Composable RowScope.() -> Unit = {},
) {
    Column(
        modifier
            .fillMaxWidth()
            .clickable(onClick = onClick, role = Role.Button),
    ) {
        Row(
            modifier = Modifier
                .heightIn(min = 64.dp)
                .padding(start = 16.dp, end = 4.dp, top = 10.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(4.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    KindChip(kind, type)
                    if (meta.isNotBlank()) MetaText(meta, Modifier.align(Alignment.CenterVertically))
                    MarkIcons(badges, downloading = false, Modifier.align(Alignment.CenterVertically))
                }
            }
            trailing()
        }
        ReadingProgress(badges)
    }
}

@Composable
private fun MetaText(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier,
    )
}

@Composable
private fun MarkIcons(badges: PageBadges, downloading: Boolean, modifier: Modifier = Modifier) {
    if (!badges.done && !badges.bookmarked && !badges.downloaded && !downloading) return
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        if (badges.done) MarkIcon(Icons.Filled.CheckCircle, "পড়া শেষ", PoralekhaTheme.brand.success)
        if (badges.bookmarked) MarkIcon(Icons.Filled.Bookmark, "বুকমার্ক করা", MaterialTheme.colorScheme.tertiary)
        if (badges.downloaded) MarkIcon(Icons.Filled.DownloadDone, "অফলাইনে আছে", MaterialTheme.colorScheme.secondary)
        else if (downloading) MarkIcon(Icons.Outlined.Downloading, "ডাউনলোড হচ্ছে", MaterialTheme.colorScheme.secondary)
    }
}

@Composable
private fun MarkIcon(icon: ImageVector, description: String, tint: Color) {
    Icon(imageVector = icon, contentDescription = description, tint = tint, modifier = Modifier.size(16.dp))
}

@Composable
private fun ReadingProgress(badges: PageBadges) {
    if (badges.scrollPercent in 1..99 && !badges.done) {
        LinearProgressIndicator(
            progress = { badges.scrollPercent / 100f },
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp),
            drawStopIndicator = {},
        )
    }
}

/** A subject section as a compact tile for two-column grids. */
@Composable
fun SectionTile(
    section: CatalogSection,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    doneCount: Int = 0,
    countLabel: String = LibraryLogic.pageCountLabel(section),
) {
    val total = section.pages.size
    Card(
        onClick = onClick,
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .heightIn(min = 116.dp)
                .padding(12.dp),
        ) {
            Text(text = section.emoji.ifBlank { "📄" }, style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(4.dp))
            Text(
                text = section.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = if (doneCount > 0) "$countLabel · ${Bn.fraction(doneCount.coerceAtMost(total), total)} শেষ" else countLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (doneCount > 0 && total > 0) {
                Spacer(Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { (doneCount.toFloat() / total).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp),
                    drawStopIndicator = {},
                )
            }
        }
    }
}

/** Shows each message of [messages] in [host]; a newer message replaces the one on screen. */
@Composable
fun SnackbarMessages(messages: Flow<String>, host: SnackbarHostState) {
    LaunchedEffect(messages, host) {
        messages.collect { message ->
            host.currentSnackbarData?.dismiss()
            launch { host.showSnackbar(message) }
        }
    }
}

/**
 * The long-press sheet of a catalog page: open, bookmark, mark done, save offline, add to today's
 * plan, write a note. Shown while [page] is not null.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PageActionSheet(page: CatalogPage?, marks: PageMarks, viewModel: PageActionViewModel, onDismiss: () -> Unit) {
    val navigator = LocalAppNavigator.current
    val context = LocalContext.current
    var confirmHeavy by remember { mutableStateOf<CatalogPage?>(null) }

    if (page != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val scope = rememberCoroutineScope()
        fun close(then: () -> Unit) {
            scope.launch { sheetState.hide() }.invokeOnCompletion {
                onDismiss()
                then()
            }
        }
        ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState) {
            Column(Modifier.navigationBarsPadding()) {
                Column(Modifier.padding(horizontal = 24.dp)) {
                    Text(
                        text = page.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = listOf(page.sectionTitle, page.kind, page.sizeLabel).filter { it.isNotBlank() }.joinToString(" · "),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Spacer(Modifier.height(8.dp))
                HorizontalDivider()
                val done = marks.isDone(page)
                val bookmarked = marks.isBookmarked(page)
                SheetAction(Icons.AutoMirrored.Filled.OpenInNew, if (page.isPractice) "শুরু করো" else "পড়া শুরু করো") {
                    close { navigator.openPage(page) }
                }
                SheetAction(
                    if (bookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                    if (bookmarked) "বুকমার্ক থেকে সরাও" else "বুকমার্কে রাখো",
                ) { close { viewModel.toggleBookmark(page) } }
                SheetAction(
                    if (done) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                    if (done) "“শেষ” চিহ্ন তুলে নাও" else "“শেষ” হিসেবে চিহ্ন দাও",
                ) { close { viewModel.setDone(page, !done) } }
                when {
                    marks.isDownloaded(page) -> SheetAction(Icons.Outlined.Delete, "অফলাইন কপি মুছে ফেলো") {
                        close { viewModel.removeOffline(page) }
                    }
                    marks.isDownloading(page) -> SheetAction(Icons.Outlined.Downloading, "ডাউনলোড বাতিল করো") {
                        close { viewModel.removeOffline(page) }
                    }
                    else -> SheetAction(Icons.Outlined.Download, "অফলাইনে পড়ার জন্য সেভ করো") {
                        close {
                            val heavy = (page.approxBytes ?: 0L) >= HEAVY_PAGE_BYTES
                            if (heavy && Connectivity.isMetered(context)) confirmHeavy = page else viewModel.saveOffline(page)
                        }
                    }
                }
                SheetAction(Icons.Outlined.EventAvailable, "আজকের প্ল্যানে যোগ করো") {
                    close { viewModel.addToTodayPlan(page) }
                }
                SheetAction(Icons.AutoMirrored.Filled.NoteAdd, "এই পেজ নিয়ে নোট লেখো") {
                    close { navigator.openNoteEditor(pageUrl = page.url, pageTitle = page.name) }
                }
                Spacer(Modifier.height(8.dp))
            }
        }
    }

    confirmHeavy?.let { heavy ->
        AlertDialog(
            onDismissRequest = { confirmHeavy = null },
            title = { Text("বড় পেজ") },
            text = {
                Text("“${heavy.name}” পেজটা বেশ বড় (${heavy.sizeLabel})। তুমি এখন মোবাইল ডেটায় আছ — তবুও ডাউনলোড করবে?")
            },
            confirmButton = {
                TextButton(onClick = {
                    confirmHeavy = null
                    viewModel.saveOffline(heavy)
                }) { Text("ডাউনলোড করো") }
            },
            dismissButton = { TextButton(onClick = { confirmHeavy = null }) { Text("এখন না") } },
        )
    }
}

@Composable
private fun SheetAction(icon: ImageVector, label: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick, role = Role.Button)
            .heightIn(min = 56.dp)
            .padding(horizontal = 24.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.width(20.dp))
        Text(text = label, style = MaterialTheme.typography.bodyLarge)
    }
}
