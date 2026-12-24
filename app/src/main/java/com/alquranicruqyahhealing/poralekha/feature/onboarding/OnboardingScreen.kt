package com.alquranicruqyahhealing.poralekha.feature.onboarding

import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Construction
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.OfflinePin
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.ui.components.brandGradient
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.feature.settings.ExamDateDialog
import com.alquranicruqyahhealing.poralekha.feature.settings.LabeledBlock
import com.alquranicruqyahhealing.poralekha.feature.settings.NotificationAccess
import com.alquranicruqyahhealing.poralekha.feature.settings.ReminderTimeDialog
import com.alquranicruqyahhealing.poralekha.feature.settings.SettingsOptions
import com.alquranicruqyahhealing.poralekha.feature.settings.SwitchRow
import com.alquranicruqyahhealing.poralekha.feature.settings.examDateSummary
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

private class IntroPage(val icon: ImageVector, val title: String, val body: String, val points: List<String>)

private val INTRO_PAGES = listOf(
    IntroPage(
        icon = Icons.AutoMirrored.Outlined.MenuBook,
        title = "সব পড়া এক অ্যাপে",
        body = "সাইটের প্রতিটা পেজ এখানেই খোলে — এক লাইনের রিভিশন শিট, মাইন্ড ম্যাপ, স্লাইড, ব্যাখ্যাসহ MCQ। পড়তে আর কোথাও যেতে হবে না।",
        points = listOf("যেখানে থেমেছিলে সেখান থেকেই আবার শুরু", "খুঁজে নাও, বুকমার্ক করো, শেষ হলে দাগ দাও"),
    ),
    IntroPage(
        icon = Icons.Outlined.Quiz,
        title = "পড়ার পরেই অনুশীলন",
        body = "সময় ধরা মডেল টেস্ট, ড্রিল আর ফ্ল্যাশকার্ড দিয়ে এখানেই নিজেকে যাচাই করো।",
        points = listOf("পরীক্ষার ফলাফল জমা থাকে, উন্নতি চোখে পড়ে", "প্রতিদিনের পড়ার সময় আর স্ট্রিক দেখো"),
    ),
    IntroPage(
        icon = Icons.Outlined.Construction,
        title = "পড়ার সঙ্গী টুলস",
        body = "নোট, নিজের বানানো ফ্ল্যাশকার্ড, ফোকাস টাইমার আর পড়ার পরিকল্পনা — সব হাতের কাছে।",
        points = listOf("পেজ পড়তে পড়তেই নোট লিখে রাখো", "কঠিন তথ্য ফ্ল্যাশকার্ডে ঝালিয়ে নাও", "টাইমার ধরে মন দিয়ে পড়ো"),
    ),
    IntroPage(
        icon = Icons.Outlined.OfflinePin,
        title = "ইন্টারনেট ছাড়াও পড়ো",
        body = "দরকারি পেজ আগে থেকে সেভ করে রাখো; নেট না থাকলেও খুলবে।",
        points = listOf("সবকিছু বিনামূল্যে, লগইন লাগে না", "তোমার ডেটা তোমার ফোনেই থাকে", "ব্যাকআপ নিয়ে অন্য ফোনে নিয়ে যেতে পারবে"),
    ),
)

/**
 * The welcome screens: four short pages about the app, then an optional quick setup. Shown while
 * the `onboardingDone` setting is false. "বাদ দাও" leaves at once with the defaults; "শুরু করো"
 * stores the form first. Either way [onDone] is called and the activity sets the flag.
 */
@Composable
fun OnboardingScreen(onDone: () -> Unit) {
    val viewModel = appViewModel { c -> OnboardingViewModel(c.settings, c.clock) { c.reminderScheduler.schedule() } }
    val form by viewModel.form.collectAsStateWithLifecycle()
    val catalog by LocalAppContainer.current.catalogRepository.catalog.collectAsStateWithLifecycle()
    val pageCount = INTRO_PAGES.size + 1
    val pager = rememberPagerState { pageCount }
    val scope = rememberCoroutineScope()
    var finishing by remember { mutableStateOf(false) }

    LaunchedEffect(viewModel) { viewModel.begin() }

    val finish: (Boolean) -> Unit = { save ->
        if (!finishing) {
            finishing = true
            scope.launch {
                if (save) {
                    try {
                        viewModel.save()
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        // Nothing here is required: the student can set it all later in the settings.
                    }
                }
                viewModel.end()
                onDone()
            }
        }
    }
    val goTo: (Int) -> Unit = { page -> scope.launch { pager.animateScrollToPage(page.coerceIn(0, pageCount - 1)) } }
    val onSetupPage = pager.currentPage == pageCount - 1

    BackHandler(enabled = pager.currentPage > 0 && !finishing) { goTo(pager.currentPage - 1) }

    val brand = PoralekhaTheme.brand
    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        // Everything above the buttons sits on the brand gradient, which also runs behind the
        // status bar (its icons are always light).
        Box(
            Modifier
                .weight(1f)
                .fillMaxWidth()
                .brandGradient(brand),
        ) {
            CompositionLocalProvider(LocalContentColor provides brand.onGradient) {
                Column(Modifier.windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal))) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 56.dp)
                            .padding(start = 20.dp, end = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "পড়ালেখা",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f),
                        )
                        if (!onSetupPage) {
                            TextButton(onClick = { finish(false) }, enabled = !finishing) {
                                Text("বাদ দাও", color = brand.onGradient)
                            }
                        }
                    }
                    HorizontalPager(state = pager, modifier = Modifier.weight(1f)) { page ->
                        if (page < INTRO_PAGES.size) {
                            val intro = INTRO_PAGES[page]
                            val extra = if (page == 0 && !catalog.isEmpty) {
                                listOf("${Bn.num(catalog.sections.size)}টি বিষয়ে ${Bn.num(catalog.pageCount)}টি পেজ")
                            } else {
                                emptyList()
                            }
                            IntroPageContent(intro, extra + intro.points)
                        } else {
                            SetupPage(form, viewModel)
                        }
                    }
                }
            }
        }
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow, shadowElevation = 6.dp) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Bottom + WindowInsetsSides.Horizontal))
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(Modifier.widthIn(min = 88.dp)) {
                    if (pager.currentPage > 0) {
                        TextButton(
                            onClick = { goTo(pager.currentPage - 1) },
                            enabled = !finishing,
                            modifier = Modifier.heightIn(min = 48.dp),
                        ) { Text("আগের ধাপ") }
                    }
                }
                PageDots(current = pager.currentPage, count = pageCount, modifier = Modifier.weight(1f))
                Button(
                    onClick = { if (onSetupPage) finish(true) else goTo(pager.currentPage + 1) },
                    enabled = !finishing,
                    modifier = Modifier
                        .widthIn(min = 88.dp)
                        .heightIn(min = 48.dp),
                ) { Text(if (onSetupPage) "শুরু করো" else "পরের ধাপ") }
            }
        }
    }
}

@Composable
private fun PageDots(current: Int, count: Int, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.clearAndSetSemantics { contentDescription = "ধাপ ${Bn.fraction(current + 1, count)}" },
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        repeat(count) { index ->
            val selected = index == current
            Box(
                Modifier
                    .padding(horizontal = 3.dp)
                    .size(width = if (selected) 20.dp else 8.dp, height = 8.dp)
                    .background(
                        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                        shape = CircleShape,
                    ),
            )
        }
    }
}

/** One intro page. Stacked on tall screens, side by side when the space is wide and short (landscape phones). */
@Composable
private fun IntroPageContent(page: IntroPage, points: List<String>) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val sideBySide = maxWidth > maxHeight && maxHeight < 480.dp
        Box(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp),
            contentAlignment = Alignment.Center,
        ) {
            if (sideBySide) {
                Row(Modifier.widthIn(max = 760.dp), verticalAlignment = Alignment.CenterVertically) {
                    IntroBadge(page.icon, 104.dp)
                    Spacer(Modifier.width(28.dp))
                    IntroText(page, points, Alignment.Start)
                }
            } else {
                Column(Modifier.widthIn(max = 520.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Spacer(Modifier.height(8.dp))
                    IntroBadge(page.icon, 128.dp)
                    Spacer(Modifier.height(28.dp))
                    IntroText(page, points, Alignment.Start)
                }
            }
        }
    }
}

@Composable
private fun IntroBadge(icon: ImageVector, size: Dp) {
    val tint = LocalContentColor.current
    Box(
        modifier = Modifier
            .size(size)
            .background(tint.copy(alpha = 0.16f), CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(size * 0.5f))
    }
}

@Composable
private fun IntroText(page: IntroPage, points: List<String>, alignment: Alignment.Horizontal) {
    Column(horizontalAlignment = alignment) {
        Text(
            text = page.title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.semantics { heading() },
        )
        Spacer(Modifier.height(8.dp))
        Text(text = page.body, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(16.dp))
        for (point in points) {
            Row(Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.Check, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(10.dp))
                Text(text = point, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

/** The last page: name, exam, daily goal and reminder. A card on the gradient, so the fields use the normal colours. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SetupPage(form: SetupForm, viewModel: OnboardingViewModel) {
    val context = LocalContext.current
    var pickDate by rememberSaveable { mutableStateOf(false) }
    var pickTime by rememberSaveable { mutableStateOf(false) }
    var permissionDenied by rememberSaveable { mutableStateOf(false) }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (!granted) {
            // No permission, no notification: do not leave a reminder on that cannot show.
            viewModel.update { it.copy(reminderEnabled = false) }
            permissionDenied = true
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(Modifier.widthIn(max = 560.dp)) {
            Text(
                text = "চলো একটু গুছিয়ে নিই",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(horizontal = 8.dp)
                    .semantics { heading() },
            )
            Text(
                text = "কিছুই বাধ্যতামূলক নয় — পরে সেটিংস থেকে সব বদলাতে পারবে।",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(horizontal = 8.dp),
            )
            Spacer(Modifier.height(12.dp))
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                ),
            ) {
                Column(Modifier.padding(vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    OutlinedTextField(
                        value = form.name,
                        onValueChange = { text -> viewModel.update { it.copy(name = text.take(SettingsOptions.MAX_NAME_LENGTH)) } },
                        label = { Text("তোমার নাম (না দিলেও চলবে)") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words, imeAction = ImeAction.Done),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                    )

                    LabeledBlock("কোন পরীক্ষার প্রস্তুতি নিচ্ছ?", Modifier.padding(horizontal = 16.dp)) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            for (preset in SettingsOptions.EXAM_PRESETS) {
                                FilterChip(
                                    selected = !form.customExam && form.examName == preset,
                                    onClick = { viewModel.toggleExamPreset(preset) },
                                    label = { Text(preset.removeSuffix(" পরীক্ষা")) },
                                    modifier = Modifier.heightIn(min = 48.dp),
                                )
                            }
                            FilterChip(
                                selected = form.customExam,
                                onClick = { viewModel.toggleCustomExam() },
                                label = { Text("অন্য পরীক্ষা") },
                                modifier = Modifier.heightIn(min = 48.dp),
                            )
                        }
                        if (form.customExam) {
                            OutlinedTextField(
                                value = form.examName,
                                onValueChange = { text ->
                                    viewModel.update { it.copy(examName = text.take(SettingsOptions.MAX_EXAM_NAME_LENGTH)) }
                                },
                                label = { Text("পরীক্ষার নাম") },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            OutlinedButton(onClick = { pickDate = true }, modifier = Modifier.heightIn(min = 48.dp)) {
                                Icon(Icons.Outlined.Event, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(form.examDate?.let { examDateSummary(it, viewModel.today) } ?: "পরীক্ষার তারিখ বাছো")
                            }
                            if (form.examDate != null) {
                                IconButton(onClick = { viewModel.update { it.copy(examDate = null) } }) {
                                    Icon(Icons.Outlined.Close, contentDescription = "পরীক্ষার তারিখ মুছে ফেলো")
                                }
                            }
                        }
                    }

                    LabeledBlock("প্রতিদিন কতক্ষণ পড়তে চাও?", Modifier.padding(horizontal = 16.dp)) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            for (minutes in SettingsOptions.GOAL_PRESETS) {
                                FilterChip(
                                    selected = form.goalMinutes == minutes,
                                    onClick = { viewModel.update { it.copy(goalMinutes = minutes) } },
                                    label = { Text(SettingsOptions.minutesLabel(minutes)) },
                                    modifier = Modifier.heightIn(min = 48.dp),
                                )
                            }
                        }
                    }

                    Column {
                        SwitchRow(
                            title = "প্রতিদিন পড়তে বসার কথা মনে করিয়ে দাও",
                            summary = if (form.reminderEnabled) {
                                "${Bn.timeOfDay(form.reminderHour, form.reminderMinute)}-এ একটা নোটিফিকেশন আসবে"
                            } else {
                                null
                            },
                            checked = form.reminderEnabled,
                            onCheckedChange = { on ->
                                permissionDenied = false
                                viewModel.update { it.copy(reminderEnabled = on) }
                                val granted = ContextCompat.checkSelfPermission(context, NotificationAccess.PERMISSION) ==
                                    PackageManager.PERMISSION_GRANTED
                                if (on && NotificationAccess.needsRuntimePermission && !granted) {
                                    permissionLauncher.launch(NotificationAccess.PERMISSION)
                                }
                            },
                        )
                        if (form.reminderEnabled) {
                            OutlinedButton(
                                onClick = { pickTime = true },
                                modifier = Modifier
                                    .padding(horizontal = 16.dp)
                                    .heightIn(min = 48.dp),
                            ) {
                                Icon(Icons.Outlined.Schedule, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("সময় বদলাও")
                            }
                        }
                        if (permissionDenied) {
                            Text(
                                text = "নোটিফিকেশনের অনুমতি ছাড়া রিমাইন্ডার দেখানো যায় না, তাই বন্ধ রাখলাম। পরে সেটিংস থেকে চালু করতে পারবে।",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }

    if (pickDate) {
        ExamDateDialog(
            initialDay = form.examDate,
            today = viewModel.today,
            onConfirm = { day ->
                viewModel.update { it.copy(examDate = day) }
                pickDate = false
            },
            onDismiss = { pickDate = false },
        )
    }
    if (pickTime) {
        ReminderTimeDialog(
            hour = form.reminderHour,
            minute = form.reminderMinute,
            onConfirm = { hour, minute ->
                viewModel.update { it.copy(reminderHour = hour, reminderMinute = minute) }
                pickTime = false
            },
            onDismiss = { pickTime = false },
        )
    }
}
