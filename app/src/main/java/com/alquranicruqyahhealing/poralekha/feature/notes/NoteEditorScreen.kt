package com.alquranicruqyahhealing.poralekha.feature.notes

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Label
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.automirrored.outlined.Notes
import androidx.compose.material.icons.outlined.PushPin
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import kotlinx.coroutines.launch

/**
 * Write or edit a note. [noteId] null starts a new note; with [pageUrl] it is attached to that
 * site page (the reader opens the editor this way). Everything typed is saved automatically.
 */
@Composable
fun NoteEditorScreen(noteId: Long?, pageUrl: String?, pageTitle: String?) {
    val container = LocalAppContainer.current
    // Keyed by the arguments: a single-top navigation to another note reuses the same back stack
    // entry (and its ViewModel store), and must not reuse the previous note's ViewModel.
    val vm: NoteEditorViewModel = viewModel(
        key = "note-editor:${noteId ?: "new"}:${pageUrl.orEmpty()}",
        factory = viewModelFactory {
            initializer {
                NoteEditorViewModel(
                    handle = createSavedStateHandle(),
                    noteId = noteId,
                    pageUrl = pageUrl,
                    pageTitle = pageTitle,
                    notes = container.database.noteDao(),
                    cards = container.database.flashcardDao(),
                    settings = container.settings,
                    clock = container.clock,
                    appScope = container.appScope,
                    pageTitleLookup = { url -> container.catalogRepository.pageByUrl(url)?.name },
                )
            }
        },
    )
    key(vm) { NoteEditorContent(vm = vm, startsNew = noteId == null) }
}

@Composable
private fun NoteEditorContent(vm: NoteEditorViewModel, startsNew: Boolean) {
    val navigator = LocalAppNavigator.current
    val clock = LocalAppContainer.current.clock
    val context = LocalContext.current
    val keyboard = LocalSoftwareKeyboardController.current
    val state by vm.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // The body keeps its cursor and selection here; the text itself is mirrored to the ViewModel.
    var body by remember { mutableStateOf<TextFieldValue?>(null) }
    LaunchedEffect(state.loading) {
        if (!state.loading && body == null) body = TextFieldValue(state.body, TextRange(state.body.length))
    }

    var tagDialog by rememberSaveable { mutableStateOf(false) }
    var pageNotesDialog by rememberSaveable { mutableStateOf(false) }
    var cardDraft by remember { mutableStateOf<FlashcardDraft?>(null) }
    val editable = !state.loading && !state.missing && !state.deleted
    val selection = body?.selection ?: TextRange.Zero
    val hasSelection = NoteFlashcard.hasSelection(state.body, selection.start, selection.end)

    fun startFlashcard() {
        cardDraft = NoteFlashcard.draft(state.title, state.body, selection.start, selection.end)
    }

    LifecycleEventEffect(Lifecycle.Event.ON_STOP) { vm.flush() }
    DisposableEffect(Unit) { onDispose { vm.flush() } }

    LaunchedEffect(Unit) {
        vm.events.collect { event ->
            when (event) {
                is NoteEditorEvent.CardAdded -> {
                    val result = snackbar.showSnackbar(
                        message = "“${event.deckName}” ডেকে কার্ড যোগ হয়েছে",
                        actionLabel = "ডেক খোলো",
                        duration = SnackbarDuration.Short,
                    )
                    if (result == SnackbarResult.ActionPerformed) navigator.openDeck(event.deckId)
                }
                NoteEditorEvent.CardFailed -> snackbar.showSnackbar("কার্ড যোগ করা গেল না। প্রশ্ন আর উত্তর দুটোই লাগবে।")
            }
        }
    }

    LaunchedEffect(state.deleted) {
        if (!state.deleted) return@LaunchedEffect
        keyboard?.hide()
        if (!state.canUndoDelete) {
            navigator.back()
            return@LaunchedEffect
        }
        val result = snackbar.showSnackbar(
            message = "নোটটা মুছে ফেলা হয়েছে",
            actionLabel = "ফিরিয়ে আনো",
            duration = SnackbarDuration.Long,
        )
        if (result == SnackbarResult.ActionPerformed) vm.undoDelete() else navigator.back()
    }

    Scaffold(
        modifier = Modifier.imePadding(),
        topBar = {
            GradientTopBar(
                title = if (startsNew && state.noteId == null) "নতুন নোট" else "নোট",
                subtitle = when {
                    !editable -> null
                    state.saveStatus == SaveStatus.PENDING -> "সেভ হচ্ছে…"
                    state.saveStatus == SaveStatus.SAVED -> "সেভ হয়েছে"
                    else -> null
                },
                onBack = { navigator.back() },
                actions = {
                    if (editable) {
                        IconButton(onClick = vm::togglePinned) {
                            Icon(
                                imageVector = if (state.pinned) Icons.Filled.PushPin else Icons.Outlined.PushPin,
                                contentDescription = if (state.pinned) "পিন সরাও" else "পিন করো",
                            )
                        }
                        IconButton(onClick = ::startFlashcard, enabled = !state.draft.isBlank) {
                            Icon(Icons.Outlined.Style, contentDescription = "এই নোট থেকে ফ্ল্যাশকার্ড বানাও")
                        }
                        Box {
                            var menuOpen by remember { mutableStateOf(false) }
                            IconButton(onClick = { menuOpen = true }) {
                                Icon(Icons.Filled.MoreVert, contentDescription = "আরও অপশন")
                            }
                            DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                                DropdownMenuItem(
                                    text = { Text(if (state.tag.isEmpty()) "ট্যাগ দাও" else "ট্যাগ বদলাও") },
                                    onClick = {
                                        menuOpen = false
                                        tagDialog = true
                                    },
                                )
                                DropdownMenuItem(
                                    text = { Text("শেয়ার করো") },
                                    enabled = !state.draft.isBlank,
                                    onClick = {
                                        menuOpen = false
                                        val send = Intent(Intent.ACTION_SEND)
                                            .setType("text/plain")
                                            .putExtra(Intent.EXTRA_TEXT, NoteShare.text(state.title, state.body, state.pageTitle, state.pageUrl))
                                        if (state.title.isNotBlank()) send.putExtra(Intent.EXTRA_SUBJECT, state.title.trim())
                                        runCatching { context.startActivity(Intent.createChooser(send, "নোট শেয়ার করো")) }
                                            .onFailure { scope.launch { snackbar.showSnackbar("শেয়ার করা গেল না।") } }
                                    },
                                )
                                DropdownMenuItem(
                                    text = { Text("মুছে ফেলো") },
                                    onClick = {
                                        menuOpen = false
                                        vm.delete()
                                    },
                                )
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
            val bodyValue = body
            when {
                state.missing -> EmptyState(
                    title = "নোটটা পাওয়া যায়নি",
                    message = "হয়তো এটা মুছে ফেলা হয়েছে।",
                    actionLabel = "ফিরে যাও",
                    onAction = { if (!navigator.back()) navigator.openNotes() },
                )
                state.loading || bodyValue == null -> LoadingState()
                else -> EditorFields(
                    state = state,
                    body = bodyValue,
                    enabled = !state.deleted,
                    focusBody = startsNew,
                    hasSelection = hasSelection,
                    lastEdited = state.updatedAt?.let { Bn.relativeTime(it, clock.now(), clock.zone()) },
                    onTitleChange = vm::onTitleChange,
                    onBodyChange = { value ->
                        val capped = if (value.text.length > MAX_NOTE_BODY) {
                            value.copy(text = value.text.take(MAX_NOTE_BODY), selection = TextRange(MAX_NOTE_BODY))
                        } else {
                            value
                        }
                        body = capped
                        vm.onBodyChange(capped.text)
                    },
                    onOpenPage = {
                        state.pageUrl?.let { url ->
                            vm.flush()
                            navigator.openReader(url, state.pageTitle.orEmpty())
                        }
                    },
                    onEditTag = { tagDialog = true },
                    onShowPageNotes = { pageNotesDialog = true },
                    onMakeFlashcard = ::startFlashcard,
                )
            }
        }
    }

    if (tagDialog && editable) {
        TagDialog(
            current = state.tag,
            suggestions = state.tags.filter { it != state.tag },
            onDismiss = { tagDialog = false },
            onSave = {
                tagDialog = false
                vm.setTag(it)
            },
        )
    }
    if (pageNotesDialog && state.otherPageNotes.isNotEmpty()) {
        PageNotesDialog(
            notes = state.otherPageNotes,
            now = clock.now(),
            onDismiss = { pageNotesDialog = false },
            onOpen = { note ->
                pageNotesDialog = false
                vm.flush()
                navigator.openNoteEditor(noteId = note.id)
            },
        )
    }
    cardDraft?.let { draft ->
        FlashcardDialog(
            initial = draft,
            decks = state.decks,
            preferredDeckId = state.lastDeckId,
            suggestedDeckName = state.tag.ifEmpty { NoteEditorViewModel.DEFAULT_DECK_NAME },
            onDismiss = { cardDraft = null },
            onSave = { front, back, deckId, newDeckName ->
                cardDraft = null
                vm.addFlashcard(front, back, deckId, newDeckName)
            },
        )
    }
}

@Composable
private fun EditorFields(
    state: NoteEditorUiState,
    body: TextFieldValue,
    enabled: Boolean,
    focusBody: Boolean,
    hasSelection: Boolean,
    lastEdited: String?,
    onTitleChange: (String) -> Unit,
    onBodyChange: (TextFieldValue) -> Unit,
    onOpenPage: () -> Unit,
    onEditTag: () -> Unit,
    onShowPageNotes: () -> Unit,
    onMakeFlashcard: () -> Unit,
) {
    val bodyFocus = remember { FocusRequester() }
    LaunchedEffect(Unit) { if (focusBody) runCatching { bodyFocus.requestFocus() } }

    val fieldColors = TextFieldDefaults.colors(
        focusedContainerColor = Color.Transparent,
        unfocusedContainerColor = Color.Transparent,
        disabledContainerColor = Color.Transparent,
        focusedIndicatorColor = Color.Transparent,
        unfocusedIndicatorColor = Color.Transparent,
        disabledIndicatorColor = Color.Transparent,
    )

    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (state.pageUrl != null) {
                AssistChip(
                    onClick = onOpenPage,
                    enabled = enabled,
                    label = {
                        Text(
                            text = state.pageTitle?.takeIf { it.isNotBlank() } ?: "পেজটা খোলো",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.widthIn(max = 220.dp),
                        )
                    },
                    leadingIcon = { Icon(Icons.Outlined.Link, contentDescription = "যে পেজ থেকে নেওয়া", modifier = Modifier.size(18.dp)) },
                )
            }
            AssistChip(
                onClick = onEditTag,
                enabled = enabled,
                label = { Text(if (state.tag.isEmpty()) "ট্যাগ দাও" else "#${state.tag}", maxLines = 1) },
                leadingIcon = { Icon(Icons.AutoMirrored.Outlined.Label, contentDescription = null, modifier = Modifier.size(18.dp)) },
            )
            if (state.otherPageNotes.isNotEmpty()) {
                AssistChip(
                    onClick = onShowPageNotes,
                    enabled = enabled,
                    label = { Text("এই পেজের আরও ${Bn.count(state.otherPageNotes.size, "নোট")}", maxLines = 1) },
                    leadingIcon = { Icon(Icons.AutoMirrored.Outlined.Notes, contentDescription = null, modifier = Modifier.size(18.dp)) },
                )
            }
        }
        TextField(
            value = state.title,
            onValueChange = onTitleChange,
            enabled = enabled,
            placeholder = { Text("শিরোনাম", style = MaterialTheme.typography.titleLarge) },
            textStyle = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
            maxLines = 2,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences, imeAction = ImeAction.Next),
            colors = fieldColors,
            modifier = Modifier.fillMaxWidth(),
        )
        TextField(
            value = body,
            onValueChange = onBodyChange,
            enabled = enabled,
            placeholder = { Text("এখানে লেখো…") },
            textStyle = MaterialTheme.typography.bodyLarge,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
            colors = fieldColors,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .focusRequester(bodyFocus),
        )
        if (hasSelection && enabled) {
            HorizontalDivider()
            TextButton(
                onClick = onMakeFlashcard,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),
            ) {
                Icon(Icons.Outlined.Style, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("বাছাই করা অংশ দিয়ে ফ্ল্যাশকার্ড বানাও")
            }
        } else if (lastEdited != null) {
            Text(
                text = "শেষ বদল: $lastEdited",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
            )
        }
    }
}

@Composable
private fun TagDialog(current: String, suggestions: List<String>, onDismiss: () -> Unit, onSave: (String) -> Unit) {
    var text by rememberSaveable { mutableStateOf(current) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("ট্যাগ") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "একটা ট্যাগ দিলে একই বিষয়ের নোটগুলো একসাথে খুঁজে পাবে।",
                    style = MaterialTheme.typography.bodyMedium,
                )
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it.replace("\n", " ").take(MAX_NOTE_TAG) },
                    label = { Text("ট্যাগ") },
                    placeholder = { Text("যেমন: জীববিজ্ঞান") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                if (suggestions.isNotEmpty()) {
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        suggestions.forEach { tag ->
                            SuggestionChip(onClick = { onSave(tag) }, label = { Text("#$tag") })
                        }
                    }
                }
                if (current.isNotEmpty()) {
                    TextButton(onClick = { onSave("") }) { Text("ট্যাগ সরিয়ে দাও") }
                }
            }
        },
        confirmButton = { TextButton(onClick = { onSave(text) }) { Text("সেভ করো") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("বাতিল") } },
    )
}

@Composable
private fun PageNotesDialog(notes: List<NoteEntity>, now: Long, onDismiss: () -> Unit, onOpen: (NoteEntity) -> Unit) {
    val zone = LocalAppContainer.current.clock.zone()
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("এই পেজের অন্য নোট") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                notes.forEach { note ->
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .clickable { onOpen(note) }
                            .heightIn(min = 48.dp)
                            .padding(vertical = 8.dp),
                    ) {
                        Text(
                            text = note.displayTitle(),
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = Bn.relativeTime(note.updatedAt, now, zone),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("বন্ধ করো") } },
    )
}

/** Review and adjust the proposed card, pick (or name) the deck, then save. */
@Composable
private fun FlashcardDialog(
    initial: FlashcardDraft,
    decks: List<DeckEntity>,
    preferredDeckId: Long?,
    suggestedDeckName: String,
    onDismiss: () -> Unit,
    onSave: (front: String, back: String, deckId: Long?, newDeckName: String) -> Unit,
) {
    var front by rememberSaveable { mutableStateOf(initial.front) }
    var back by rememberSaveable { mutableStateOf(initial.back) }
    // Null = a new deck named [newDeck].
    var deckId by rememberSaveable {
        mutableStateOf(preferredDeckId?.takeIf { id -> decks.any { it.id == id } } ?: decks.firstOrNull()?.id)
    }
    var newDeck by rememberSaveable { mutableStateOf(suggestedDeckName) }
    val selectedDeck = decks.firstOrNull { it.id == deckId }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("ফ্ল্যাশকার্ড বানাও") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                OutlinedTextField(
                    value = front,
                    onValueChange = { front = it.take(MAX_CARD_TEXT) },
                    label = { Text("প্রশ্ন (সামনের পিঠ)") },
                    minLines = 2,
                    maxLines = 5,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = back,
                    onValueChange = { back = it.take(MAX_CARD_TEXT) },
                    label = { Text("উত্তর (পেছনের পিঠ)") },
                    minLines = 2,
                    maxLines = 6,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                    modifier = Modifier.fillMaxWidth(),
                )
                if (decks.isNotEmpty()) {
                    Box {
                        var open by remember { mutableStateOf(false) }
                        OutlinedButton(
                            onClick = { open = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp),
                        ) {
                            Text(
                                text = "ডেক: ${selectedDeck?.name ?: "নতুন ডেক"}",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f),
                            )
                            Icon(Icons.Filled.ArrowDropDown, contentDescription = null)
                        }
                        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
                            decks.forEach { deck ->
                                DropdownMenuItem(
                                    text = { Text(deck.name, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                                    onClick = {
                                        deckId = deck.id
                                        open = false
                                    },
                                )
                            }
                            DropdownMenuItem(
                                text = { Text("+ নতুন ডেক") },
                                onClick = {
                                    deckId = null
                                    open = false
                                },
                            )
                        }
                    }
                }
                if (selectedDeck == null) {
                    OutlinedTextField(
                        value = newDeck,
                        onValueChange = { newDeck = it.replace("\n", " ").take(MAX_DECK_NAME) },
                        label = { Text("নতুন ডেকের নাম") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onSave(front, back, selectedDeck?.id, newDeck) },
                enabled = front.isNotBlank() && back.isNotBlank() && (selectedDeck != null || newDeck.isNotBlank()),
            ) { Text("কার্ড যোগ করো") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("বাতিল") } },
    )
}

private const val MAX_DECK_NAME = 60
