package com.alquranicruqyahhealing.poralekha.feature.flashcards

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/** Spaced-repetition review of the due cards of one deck, or of every deck when [deckId] is null. */
@Composable
fun ReviewScreen(deckId: Long?) {
    val navigator = LocalAppNavigator.current
    val zone = LocalAppContainer.current.clock.zone()
    val vm = appViewModel(key = "review:${deckId ?: "all"}") { c ->
        ReviewViewModel(deckId, c.database.flashcardDao(), c.studyRepository, c.clock, c.appScope)
    }
    val state by vm.state.collectAsStateWithLifecycle()

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { vm.onResume() }
    LifecycleEventEffect(Lifecycle.Event.ON_STOP) { vm.flushTime() }

    Scaffold(
        topBar = {
            GradientTopBar(
                title = state.title,
                subtitle = if (state.card != null) "বাকি ${Bn.count(state.remaining, "কার্ড")}" else null,
                onBack = { navigator.back() },
                actions = {
                    if (state.canUndo) {
                        IconButton(onClick = { vm.undo() }) {
                            Icon(Icons.AutoMirrored.Filled.Undo, contentDescription = "শেষ উত্তরটা ফিরিয়ে নাও")
                        }
                    }
                },
            )
        },
    ) { padding ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            val card = state.card
            when {
                state.loading -> LoadingState()
                state.error != null -> ErrorState(message = state.error.orEmpty(), onRetry = { vm.load() })
                card != null -> key(state.step) {
                    ReviewCardContent(state = state, card = card, onFlip = vm::flip, onGrade = { vm.grade(it) })
                }
                state.reviewed == 0 -> EmptyState(
                    title = "এখন রিভিউয়ের কোনো কার্ড নেই",
                    message = state.nextDueAt?.let { "পরের কার্ড আসবে ${whenLabel(it, state.now, zone)}।" }
                        ?: "রিভিউ করতে আগে ডেকে কিছু কার্ড যোগ করো।",
                    icon = Icons.Outlined.EventAvailable,
                    actionLabel = "ফিরে যাও",
                    onAction = { navigator.back() },
                )
                else -> ReviewSummary(
                    state = state,
                    nextDue = state.nextDueAt?.let { whenLabel(it, state.now, zone) },
                    onMore = { vm.load() },
                    onDone = { navigator.back() },
                )
            }
        }
    }
}

@Composable
private fun ReviewCardContent(state: ReviewUiState, card: CardEntity, onFlip: () -> Unit, onGrade: (Grade) -> Unit) {
    val rotation by animateFloatAsState(
        targetValue = if (state.flipped) 180f else 0f,
        animationSpec = tween(durationMillis = 350),
        label = "flip",
    )
    val showBack = rotation > 90f
    val density = LocalDensity.current.density
    val total = state.reviewed + state.remaining

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        LinearProgressIndicator(
            progress = { if (total == 0) 0f else state.reviewed.toFloat() / total },
            modifier = Modifier
                .fillMaxWidth()
                .clearAndSetSemantics { contentDescription = "${Bn.num(state.reviewed)}টি উত্তর দিয়েছ, বাকি ${Bn.num(state.remaining)}টি" },
        )
        Spacer(Modifier.height(12.dp))
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                },
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(onClickLabel = "কার্ড উল্টাও", role = Role.Button, onClick = onFlip)
                    .semantics { stateDescription = if (state.flipped) "উত্তর দেখাচ্ছে" else "প্রশ্ন দেখাচ্ছে" }
                    // The back is drawn mirrored by the card's rotation; turn it the right way round.
                    .graphicsLayer { rotationY = if (showBack) 180f else 0f }
                    .padding(20.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (showBack) "উত্তর" else "প্রশ্ন",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f),
                    )
                    state.cardDeckName?.let {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                        )
                    }
                }
                Spacer(Modifier.height(12.dp))
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.Center,
                ) {
                    if (showBack) {
                        Text(
                            text = card.front,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth(),
                        )
                        HorizontalDivider(Modifier.padding(vertical = 12.dp))
                    }
                    Text(
                        text = if (showBack) card.back else card.front,
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
                if (!showBack) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "আগে নিজে মনে করার চেষ্টা করো, তারপর কার্ডে চাপ দাও",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        if (state.flipped) {
            Text(
                text = "কতটা মনে ছিল?",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Grade.entries.forEach { grade ->
                    GradeButton(
                        grade = grade,
                        interval = state.labels[grade].orEmpty(),
                        onClick = { onGrade(grade) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        } else {
            Button(
                onClick = onFlip,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp),
            ) { Text("উত্তর দেখো") }
        }
    }
}

@Composable
private fun GradeButton(grade: Grade, interval: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    val (container, content) = when (grade) {
        Grade.AGAIN -> scheme.errorContainer to scheme.onErrorContainer
        Grade.HARD -> scheme.tertiaryContainer to scheme.onTertiaryContainer
        Grade.GOOD -> scheme.primaryContainer to scheme.onPrimaryContainer
        Grade.EASY -> scheme.secondaryContainer to scheme.onSecondaryContainer
    }
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = container, contentColor = content),
        shape = MaterialTheme.shapes.medium,
        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
        modifier = modifier
            .heightIn(min = 60.dp)
            .semantics { contentDescription = "${grade.label}, আবার আসবে $interval পর" },
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = grade.label, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, maxLines = 1)
            Text(text = interval, style = MaterialTheme.typography.labelSmall, maxLines = 1)
        }
    }
}

@Composable
private fun ReviewSummary(state: ReviewUiState, nextDue: String?, onMore: () -> Unit, onDone: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = null,
            tint = PoralekhaTheme.brand.success,
            modifier = Modifier.size(64.dp),
        )
        Spacer(Modifier.height(12.dp))
        Text("রিভিউ শেষ!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text(
            text = "${Bn.num(state.reviewed)} বার উত্তর দিয়েছ · সময় লেগেছে ${Bn.duration(state.seconds)}",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(20.dp))
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(Modifier.padding(vertical = 12.dp, horizontal = 4.dp)) {
                Grade.entries.forEach { grade ->
                    val count = state.gradeCounts[grade] ?: 0
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clearAndSetSemantics { contentDescription = "${grade.label}: ${Bn.num(count)}" },
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(Bn.num(count), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            grade.label,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
        if (nextDue != null) {
            Spacer(Modifier.height(16.dp))
            Text(
                text = "পরের কার্ড আসবে $nextDue।",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
        Spacer(Modifier.height(24.dp))
        if (state.moreDue > 0) {
            Button(
                onClick = onMore,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),
            ) { Text("আরও ${Bn.count(state.moreDue, "কার্ড")} রিভিউ করো") }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(
                onClick = onDone,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),
            ) { Text("আজ এ পর্যন্তই") }
        } else {
            Button(
                onClick = onDone,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),
            ) { Text("শেষ করো") }
        }
    }
}
