package com.alquranicruqyahhealing.poralekha.feature.settings

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.alquranicruqyahhealing.poralekha.BuildConfig
import com.alquranicruqyahhealing.poralekha.R
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.brandGradient
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/** The credit the site author asked to keep. */
internal const val SITE_AUTHOR = "ফয়সাল আহমেদ সাবিত (Faisal Ahmed Sabit)"

/** What the app is, who made the content, privacy, and the open-source licences. */
@Composable
fun AboutScreen() {
    val navigator = LocalAppNavigator.current
    val context = LocalContext.current
    var licensesOpen by rememberSaveable { mutableStateOf(false) }
    var shownLicense by rememberSaveable { mutableStateOf<OssLicense?>(null) }

    Scaffold(
        topBar = { GradientTopBar(title = "অ্যাপ সম্পর্কে", onBack = { navigator.back() }) },
        contentWindowInsets = WindowInsets.safeDrawing,
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()),
            contentAlignment = Alignment.TopCenter,
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .padding(bottom = 24.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp, bottom = 8.dp, start = 24.dp, end = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        modifier = Modifier
                            .size(88.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .brandGradient(PoralekhaTheme.brand),
                        contentAlignment = Alignment.Center,
                    ) {
                        // The launcher artwork: an open book.
                        Image(
                            painter = painterResource(R.drawable.ic_launcher_foreground),
                            contentDescription = null,
                            modifier = Modifier.requiredSize(132.dp),
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "পড়ালেখা",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.semantics { heading() },
                    )
                    Text(
                        text = "ভার্সন ${Bn.digits(BuildConfig.VERSION_NAME)} (${Bn.num(BuildConfig.VERSION_CODE)})",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "ভর্তি পরীক্ষার প্রস্তুতির সব কিছু এক জায়গায়: এক লাইনের রিভিশন শিট, মাইন্ড ম্যাপ, ফ্ল্যাশকার্ড, " +
                            "স্লাইড, ব্যাখ্যাসহ MCQ আর সময় ধরা মডেল টেস্ট। সাইটের প্রতিটা পেজ অ্যাপের ভেতরেই খোলে, সঙ্গে আছে " +
                            "নোট, নিজের ফ্ল্যাশকার্ড, ফোকাস টাইমার, পরিকল্পনা আর অফলাইনে পড়ার ব্যবস্থা — পড়তে বা অনুশীলন " +
                            "করতে আর কোথাও যেতে হবে না।",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                    )
                }

                SettingsGroup("কৃতজ্ঞতা") {
                    SettingsRow(
                        title = SITE_AUTHOR,
                        summary = "পড়ালেখা সাইটের সব পড়ার উপকরণ তাঁর তৈরি। সবকিছু বিনামূল্যে, লগইন ছাড়াই পড়া যায়।",
                        icon = Icons.Outlined.Favorite,
                    )
                    SettingsRow(
                        title = "ওয়েবসাইট খোলো",
                        summary = SiteUrls.HOST,
                        icon = Icons.Outlined.Language,
                        onClick = { navigator.openReader(SiteUrls.SITE_URL, "পড়ালেখা") },
                        trailing = { Icon(Icons.AutoMirrored.Outlined.KeyboardArrowRight, contentDescription = null) },
                    )
                }

                SettingsGroup("গোপনীয়তা") {
                    Row(Modifier.padding(start = 16.dp, top = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.Lock, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(12.dp))
                        Text("তোমার ডেটা তোমার ফোনেই", style = MaterialTheme.typography.titleSmall)
                    }
                    SettingsNote(
                        "অ্যাপে কোনো অ্যাকাউন্ট খুলতে হয় না, কোনো বিজ্ঞাপন বা ট্র্যাকার নেই, আর অ্যাপ তোমার ব্যবহারের কোনো তথ্য " +
                            "সংগ্রহ করে না। বুকমার্ক, অগ্রগতি, নোট, ফ্ল্যাশকার্ড — সব এই ফোনেই জমা থাকে। ইন্টারনেট লাগে শুধু " +
                            "সাইট থেকে পড়ার পেজ আনতে। ফোন বদলালে সেটিংসের «ব্যাকআপ ও রিস্টোর» দিয়ে ডেটা নিজেই নিয়ে যেতে পারবে।",
                    )
                    SettingsNote(
                        "ওয়েবসাইটের গুগল-লগইন দিয়ে ক্লাউড সিঙ্ক অ্যাপের ভেতরে এখনো চলে না, তাই অ্যাপ থেকে কিছুই ক্লাউডে যায় না।",
                    )
                }

                SettingsGroup("ওপেন সোর্স লাইসেন্স") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 56.dp)
                            .clickable(role = Role.Button) { licensesOpen = !licensesOpen }
                            .semantics { stateDescription = if (licensesOpen) "খোলা" else "বন্ধ" }
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text("অ্যাপে ব্যবহৃত লাইব্রেরি", style = MaterialTheme.typography.bodyLarge)
                            Text(
                                text = "${Bn.count(OSS_LIBRARIES.size, "লাইব্রেরি")} — এদের নির্মাতাদের ধন্যবাদ",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Icon(if (licensesOpen) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore, contentDescription = null)
                    }
                    if (licensesOpen) {
                        for (library in OSS_LIBRARIES) {
                            HorizontalDivider(Modifier.padding(horizontal = 16.dp))
                            SettingsRow(
                                title = library.name,
                                summary = "${library.owner} · ${library.license.title}",
                                onClick = { shownLicense = library.license },
                            )
                        }
                    }
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                ) {
                    Text(
                        text = "মন দিয়ে পড়ো, নিয়মিত অনুশীলন করো। তোমার জন্য শুভকামনা!",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                    )
                }
            }
        }
    }

    shownLicense?.let { license ->
        AlertDialog(
            onDismissRequest = { shownLicense = null },
            title = { Text(license.title) },
            text = {
                Text(
                    text = license.notice,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                )
            },
            confirmButton = { TextButton(onClick = { shownLicense = null }) { Text("বন্ধ করো") } },
            dismissButton = {
                TextButton(onClick = { openInBrowser(context, license.url) }) { Text("পুরো লাইসেন্স") }
            },
        )
    }
}

/** Licence texts live on other sites, so they open in the system browser, not in the reader. */
private fun openInBrowser(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    if (context.findActivity() == null) intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        // No browser installed: the notice in the dialog already carries the address.
    }
}
