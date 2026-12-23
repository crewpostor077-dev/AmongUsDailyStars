package com.project.amongus

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.text.DateFormat
import java.util.Date

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { DailyStarsScreen() }
    }
}

@Composable
private fun DailyStarsScreen() {
    val context = LocalContext.current
    var claimed by remember { mutableIntStateOf(0) }
    var lastClaim by remember { mutableStateOf<Long?>(null) }

    MaterialTheme {
        Scaffold { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text("Daily Stars Assistant", style = MaterialTheme.typography.headlineMedium)
                Text("Among Us • Android companion")
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Today's claim tracker", style = MaterialTheme.typography.titleMedium)
                        Text("$claimed of 3 Stars marked as claimed")
                        LinearProgressIndicator(progress = { claimed / 3f }, modifier = Modifier.fillMaxWidth())
                        lastClaim?.let {
                            Text("Last update: " + DateFormat.getDateTimeInstance().format(Date(it)))
                        } ?: Text("No claims recorded yet")
                    }
                }
                Text(
                    "This first build is a manual tracker. Open Among Us, complete each official reward/ad flow yourself, then record the Stars here. It does not simulate ad views or alter the game's reward balance.",
                    style = MaterialTheme.typography.bodyMedium
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { if (claimed < 3) { claimed++; lastClaim = System.currentTimeMillis() } },
                        enabled = claimed < 3
                    ) { Text("Record 1 Star") }
                    OutlinedButton(onClick = { claimed = 0; lastClaim = null }) { Text("Reset") }
                }
                OutlinedButton(onClick = {
                    val launch = context.packageManager.getLaunchIntentForPackage("com.innersloth.spacemafia")
                    if (launch != null) context.startActivity(launch)
                    else context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=com.innersloth.spacemafia")))
                }) { Text("Open Among Us") }
                Spacer(Modifier.weight(1f))
                Text("Build 0.1.0 • ARM64-compatible Android project", style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
