package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.ui.theme.BoardBackground
import com.example.ui.theme.BoardBorder

private data class PolicySection(
    val title: String,
    val body: String
)

private val cubixiaPolicySections = listOf(
    PolicySection(
        title = "1. Overview",
        body = "Cubixia (com.mjgames.cubixia.enwqhd) can be played offline in Guest Mode without creating an account. Optional online features (Google Sign-In, cloud saves, leaderboards) and optional rewarded video ads process limited data as described below."
    ),
    PolicySection(
        title = "2. Data We Collect",
        body = "• Optional Account Info: Firebase User ID and Google display name only if you sign in with Google.\n" +
            "• Gameplay & Cloud Sync: Saved Classic & Daily board states, scores, combos, lines cleared, booster counts, login streaks, Cube Coins, and leaderboard entries (stored locally in Guest Mode; synced to Cloud Firestore when signed in).\n" +
            "• Advertising Signals: Google Advertising ID (AD_ID), approximate IP-based location, device/OS info, and ad diagnostics via Google AdMob, governed by your consent choices.\n" +
            "• Local Preferences: Audio, haptics, themes, Adventure progress, and reminder toggle stored on-device.\n\n" +
            "We do not collect precise GPS location, contacts, microphone, camera media, SMS, or payment card details."
    ),
    PolicySection(
        title = "3. Third-Party Services & Sharing",
        body = "We do not sell personal data. Limited data is shared only with Google LLC services used to run Cubixia:\n" +
            "• Google Firebase Authentication (optional sign-in)\n" +
            "• Google Cloud Firestore (cloud saves, rewards wallet, leaderboards)\n" +
            "• Google AdMob & User Messaging Platform (optional rewarded ads & consent)\n\n" +
            "Privacy Sandbox AdServices permissions are explicitly disabled."
    ),
    PolicySection(
        title = "4. Permissions",
        body = "• INTERNET / ACCESS_NETWORK_STATE: Cloud sync, leaderboards, sign-in, consent, and ads.\n" +
            "• VIBRATE: Optional tactile feedback.\n" +
            "• POST_NOTIFICATIONS (opt-in): Local daily streak reminders via WorkManager (no push servers).\n" +
            "• AD_ID: Google Advertising ID for AdMob subject to device settings and UMP consent."
    ),
    PolicySection(
        title = "5. Security & Your Controls",
        body = "All traffic to Firebase and AdMob uses HTTPS/TLS encryption, and Firestore Security Rules isolate private user records to your account.\n\n" +
            "• Play offline anytime in Guest Mode.\n" +
            "• Clear app storage or uninstall to delete local data.\n" +
            "• Manage ad consent in Settings → Privacy & Ad Consent (where applicable) or reset your Advertising ID in Android Settings.\n" +
            "• Toggle reminders off anytime in Settings → Daily Streak Reminders."
    ),
    PolicySection(
        title = "6. Data Deletion & Children",
        body = "To request permanent deletion of your Google-linked Firebase account, cloud saves, rewards wallet, and leaderboard entries, email muhammadjawwad94@gmail.com with subject \"Cubixia Data Deletion Request\".\n\n" +
            "Cubixia is intended for a general audience and does not knowingly collect personal information from children under 13."
    )
)

@Composable
fun PrivacyPolicyDialog(
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 440.dp)
                .heightIn(max = 600.dp)
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .testTag("privacy_policy_dialog"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = BoardBackground),
            border = BorderStroke(1.5.dp, BoardBorder)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(
                                    Brush.linearGradient(
                                        listOf(Color(0xFF00E5FF), Color(0xFF00BFA5))
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Policy,
                                contentDescription = null,
                                tint = Color(0xFF0B0F1A),
                                modifier = Modifier.size(19.dp)
                            )
                        }
                        Column {
                            Text(
                                text = stringResource(R.string.privacy_policy_title),
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.8.sp
                            )
                            Text(
                                text = stringResource(R.string.privacy_policy_subtitle),
                                fontSize = 11.sp,
                                color = Color(0xFF8E9BB0),
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("privacy_policy_close_icon")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close Privacy Policy",
                            tint = Color(0xFF8E9BB0)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    cubixiaPolicySections.forEach { section ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0xFF0F111E))
                                .border(1.dp, BoardBorder, RoundedCornerShape(14.dp))
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = section.title,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF00E5FF)
                            )
                            Text(
                                text = section.body,
                                fontSize = 12.sp,
                                lineHeight = 17.sp,
                                color = Color(0xFFD5DEF0)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("privacy_policy_close_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00E5FF))
                ) {
                    Text(
                        text = stringResource(R.string.privacy_policy_close),
                        color = Color(0xFF0F111E),
                        fontWeight = FontWeight.Black,
                        fontSize = 13.sp,
                        letterSpacing = 0.6.sp
                    )
                }
            }
        }
    }
}
