package com.alquranicruqyahhealing.poralekha.core.ui.components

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.CatalogSection
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/** The small state marks shown next to a page: bookmarked, finished, saved offline, progress. */
data class PageBadges(
    val bookmarked: Boolean = false,
    val done: Boolean = false,
    val downloaded: Boolean = false,
    /** 1..99 shows a thin progress bar; anything else hides it. */
    val scrollPercent: Int = 0,
) {
    companion object {
        val None = PageBadges()
    }
}

/** Kind label of a page ("ফুল মডেল টেস্ট"), tinted by its content type. */
@Composable
fun KindChip(kind: String, type: ContentType, modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    val (container, content) = when (type) {
        ContentType.TEST -> scheme.tertiaryContainer to scheme.onTertiaryContainer
        ContentType.DRILL, ContentType.FLASHCARD -> scheme.secondaryContainer to scheme.onSecondaryContainer
        ContentType.HUB, ContentType.PDF, ContentType.OTHER -> scheme.surfaceVariant to scheme.onSurfaceVariant
        ContentType.READING, ContentType.MINDMAP -> scheme.primaryContainer to scheme.onPrimaryContainer
    }
    Surface(color = container, contentColor = content, shape = RoundedCornerShape(50), modifier = modifier) {
        Text(
            text = kind.ifBlank { type.label },
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
        )
    }
}

/**
 * One catalog page as a list row: name, description, kind chip, size and state badges. Rows are
 * at least 64dp tall. [trailing] adds buttons (bookmark, download…) at the end of the row.
 */
@Composable
fun PageRow(
    page: CatalogPage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    badges: PageBadges = PageBadges.None,
    showSection: Boolean = false,
    trailing: @Composable RowScope.() -> Unit = {},
) {
    Surface(onClick = onClick, color = Color.Transparent, modifier = modifier.fillMaxWidth()) {
        PageRowContent(page, badges, showSection, trailing)
    }
}

/** The same content as [PageRow] inside a card, for grids, carousels and highlighted items. */
@Composable
fun PageCard(
    page: CatalogPage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    badges: PageBadges = PageBadges.None,
    showSection: Boolean = true,
    trailing: @Composable RowScope.() -> Unit = {},
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        PageRowContent(page, badges, showSection, trailing)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PageRowContent(
    page: CatalogPage,
    badges: PageBadges,
    showSection: Boolean,
    trailing: @Composable RowScope.() -> Unit,
) {
    Column {
        Row(
            modifier = Modifier
                .heightIn(min = 64.dp)
                .padding(start = 16.dp, end = 8.dp, top = 10.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = page.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                if (page.desc.isNotBlank()) {
                    Text(
                        text = page.desc,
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
                    if (meta.isNotEmpty()) {
                        Text(
                            text = meta,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.align(Alignment.CenterVertically),
                        )
                    }
                    BadgeIcons(badges, Modifier.align(Alignment.CenterVertically))
                }
            }
            trailing()
        }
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
}

@Composable
private fun BadgeIcons(badges: PageBadges, modifier: Modifier = Modifier) {
    if (!badges.done && !badges.bookmarked && !badges.downloaded) return
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        if (badges.done) BadgeIcon(Icons.Filled.CheckCircle, "পড়া শেষ", PoralekhaTheme.brand.success)
        if (badges.bookmarked) BadgeIcon(Icons.Filled.Bookmark, "বুকমার্ক করা", MaterialTheme.colorScheme.tertiary)
        if (badges.downloaded) BadgeIcon(Icons.Filled.DownloadDone, "অফলাইনে আছে", MaterialTheme.colorScheme.secondary)
    }
}

@Composable
private fun BadgeIcon(icon: ImageVector, description: String, tint: Color) {
    Icon(imageVector = icon, contentDescription = description, tint = tint, modifier = Modifier.size(16.dp))
}

/**
 * A subject section of the catalog as a card: emoji, title, the site's note ("১৯টি পেজ · ১.৬ MB")
 * and, when [doneCount] is given, how much of it is finished.
 */
@Composable
fun SectionCard(
    section: CatalogSection,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    doneCount: Int? = null,
) {
    val total = section.pages.size
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Row(
            modifier = Modifier
                .heightIn(min = 72.dp)
                .padding(start = 16.dp, end = 8.dp, top = 12.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.width(44.dp), contentAlignment = Alignment.CenterStart) {
                Text(text = section.emoji.ifBlank { "📄" }, style = MaterialTheme.typography.headlineSmall)
            }
            Column(Modifier.weight(1f)) {
                Text(
                    text = section.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                val note = section.note.ifBlank { Bn.count(total, "পেজ") }
                val progress = doneCount?.takeIf { it > 0 }?.let { " · ${Bn.fraction(it.coerceAtMost(total), total)} শেষ" }.orEmpty()
                Text(
                    text = note + progress,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (doneCount != null && doneCount > 0 && total > 0) {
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
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** A number with its label ("আজ পড়েছ" / "৪৫ মি"), for dashboards. */
@Composable
fun StatTile(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    onClick: (() -> Unit)? = null,
) {
    val colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
    val elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    val body: @Composable () -> Unit = {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp)
                .clearAndSetSemantics { contentDescription = "$label: $value" },
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(Modifier.height(6.dp))
            }
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
    if (onClick != null) {
        Card(onClick = onClick, modifier = modifier, colors = colors, elevation = elevation) { body() }
    } else {
        Card(modifier = modifier, colors = colors, elevation = elevation) { body() }
    }
}
