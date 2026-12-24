package com.alquranicruqyahhealing.poralekha.feature.planner

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.components.PageRow
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.delay

/**
 * Searchable catalog picker: tick any number of pages and add them to the day as tasks. A task
 * made from a page opens that page in the reader.
 */
@Composable
internal fun PagePickerPane(
    dayLabel: String,
    search: suspend (String) -> List<CatalogPage>,
    snackbar: SnackbarHostState,
    onAdd: (List<CatalogPage>) -> Unit,
    onClose: () -> Unit,
) {
    var query by rememberSaveable { mutableStateOf("") }
    var results by remember { mutableStateOf<List<CatalogPage>?>(null) }
    var failed by remember { mutableStateOf(false) }
    var attempt by remember { mutableIntStateOf(0) }
    val picked = remember { mutableStateListOf<CatalogPage>() }

    LaunchedEffect(query, attempt) {
        if (query.isNotEmpty()) delay(200) // let the student finish the word
        failed = false
        try {
            results = search(query)
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            results = null
            failed = true
        }
    }

    Scaffold(
        modifier = Modifier.imePadding(),
        topBar = { GradientTopBar(title = "পেজ বেছে নাও", subtitle = dayLabel, onBack = onClose) },
        bottomBar = {
            Surface(tonalElevation = 3.dp) {
                Button(
                    onClick = { onAdd(picked.toList()) },
                    enabled = picked.isNotEmpty(),
                    modifier = Modifier
                        .navigationBarsPadding()
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .heightIn(min = 48.dp),
                ) {
                    Text(if (picked.isEmpty()) "যে পেজগুলো পড়বে সেগুলোতে টিক দাও" else "${Bn.count(picked.size, "পেজ")} প্ল্যানে যোগ করো")
                }
            }
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("অধ্যায়, বিষয় বা পেজের নাম খুঁজো") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) { Icon(Icons.Filled.Close, contentDescription = "খোঁজা মুছে ফেলো") }
                    }
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
            )
            val list = results
            Box(Modifier.weight(1f)) {
                when {
                    failed -> ErrorState(message = "পেজের তালিকা আনা গেল না।", onRetry = { attempt++ })
                    list == null -> LoadingState()
                    list.isEmpty() && query.isBlank() -> ErrorState(
                        message = "বইয়ের তালিকা এখনো তৈরি হয়নি। লাইব্রেরি খুলে রিফ্রেশ করে আবার চেষ্টা করো।",
                        title = "তালিকা পাওয়া যায়নি",
                        onRetry = { attempt++ },
                    )
                    list.isEmpty() -> EmptyState(
                        title = "কিছু পাওয়া যায়নি",
                        message = "অন্য বানানে বা ছোট শব্দে খুঁজে দেখো।",
                        icon = Icons.Outlined.SearchOff,
                    )
                    else -> LazyColumn(Modifier.fillMaxSize()) {
                        items(list, key = { it.href }) { page ->
                            val checked = picked.any { it.href == page.href }
                            PageRow(
                                page = page,
                                onClick = { if (checked) picked.removeAll { it.href == page.href } else picked.add(page) },
                                modifier = Modifier.semantics { stateDescription = if (checked) "বাছা হয়েছে" else "বাছা হয়নি" },
                                showSection = true,
                                trailing = {
                                    Checkbox(
                                        checked = checked,
                                        onCheckedChange = null,
                                        modifier = Modifier
                                            .padding(start = 8.dp)
                                            .clearAndSetSemantics { },
                                    )
                                },
                            )
                            HorizontalDivider()
                        }
                        if (list.size >= PlannerViewModel.PICKER_LIMIT) {
                            item(key = "more") {
                                Text(
                                    text = "আরও পেজ আছে — নাম লিখে খুঁজে নাও।",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(16.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
