package com.railfancopilot.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.railfancopilot.app.ui.theme.*

private data class MoreItem(
    val route: String,
    val label: String,
    val subtitle: String,
    val icon: ImageVector,
    val iconTint: androidx.compose.ui.graphics.Color
)

private val MORE_ITEMS = listOf(
    MoreItem("scanner",      "Scanner",        "Live railroad radio feeds",              Icons.Default.Radio,         RailBlue),
    MoreItem("photo",        "Photo Tools",    "Loco ID, consist analyzer, enhancer",    Icons.Default.CameraAlt,     RailGreen),
    MoreItem("spots",        "Spots",          "Community & personal railfan locations",  Icons.Default.Place,         RailAmber),
    MoreItem("trips",        "Trip Log",       "Log your train rides — miles & duration", Icons.Default.DirectionsRailway, RailGreen),
    MoreItem("webcams",      "Webcams",        "Live cams at famous rail locations",      Icons.Default.Videocam,      RailRed),
    MoreItem("encyclopedia", "Roster",         "North American locomotive database",      Icons.Default.Book,          RailBlue),
    MoreItem("settings",     "Settings",       "App preferences & railroad toggles",      Icons.Default.Settings,      TextMuted),
)

@Composable
fun MoreScreen(onNavigate: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgPrimary)
    ) {
        Text(
            "More",
            color = TextPrimary,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
        )
        HorizontalDivider(color = Border)
        val context = LocalContext.current
        val prefs = remember { context.getSharedPreferences(TRACKSIDE_PREFS, Context.MODE_PRIVATE) }
        var showBeta by remember { mutableStateOf(!prefs.getBoolean(TRACKSIDE_BETA_HIDDEN, false)) }
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (showBeta) {
                item(key = "trackside-beta") {
                    TracksideBetaCard(onHide = {
                        prefs.edit().putBoolean(TRACKSIDE_BETA_HIDDEN, true).apply()
                        showBeta = false
                    })
                }
            }
            items(MORE_ITEMS) { item ->
                MoreRow(item = item, onClick = { onNavigate(item.route) })
            }
        }
    }
}

// Trackside Bids (same company) is recruiting beta sellers. The card stays until the
// user taps Hide. The link's ?src=app shows on the Trackside admin page as the source.
private const val TRACKSIDE_PREFS = "trackside_promo"
private const val TRACKSIDE_BETA_HIDDEN = "beta_card_hidden"
private const val TRACKSIDE_BETA_URL = "https://tracksidebids.com/beta?src=app"

@Composable
private fun TracksideBetaCard(onHide: () -> Unit) {
    val uriHandler = LocalUriHandler.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BgCard, RoundedCornerShape(12.dp))
            .border(1.dp, RailAmber.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "FREE BETA",
                color = BgPrimary,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .background(RailAmber, RoundedCornerShape(50))
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("From the makers of Railfan Copilot", color = TextMuted, fontSize = 11.sp)
        }
        Text("Sell your railroad slides on Trackside Bids", color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        Text(
            "An auction site just for railroad slides, negatives and prints. No fees during the beta, and testers get a free year of the Collector plan.",
            color = TextSecondary,
            fontSize = 12.sp
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Button(
                onClick = { runCatching { uriHandler.openUri(TRACKSIDE_BETA_URL) } },
                colors = ButtonDefaults.buttonColors(containerColor = RailAmber, contentColor = BgPrimary),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Text("Join the beta", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            }
            Spacer(modifier = Modifier.weight(1f))
            TextButton(onClick = onHide) {
                Text("Hide", color = TextMuted, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun MoreRow(item: MoreItem, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(BgCard, RoundedCornerShape(12.dp))
            .border(1.dp, Border, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(BgInput, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(item.icon, contentDescription = null, tint = item.iconTint, modifier = Modifier.size(22.dp))
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(item.label, color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Medium)
            Text(item.subtitle, color = TextMuted, fontSize = 12.sp)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextMuted, modifier = Modifier.size(20.dp))
    }
}
