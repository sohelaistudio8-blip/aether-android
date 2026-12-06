package com.sohelaistudio.aether

import android.os.Bundle
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF07111F)
private val Panel = Color(0xFF101F31)
private val Cyan = Color(0xFF45D9F2)
private val Muted = Color(0xFF91A6B9)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AetherApp() }
    }
}

@Composable
private fun AetherApp() {
    var selectedTab by remember { mutableStateOf("Home") }
    var status by remember { mutableStateOf("Ready when you are") }
    var showApiSettings by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Night,
            surface = Panel,
            primary = Cyan,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = Night) {
            if (showApiSettings) {
                ApiSettingsScreen(onBack = { showApiSettings = false })
            } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF0B1B2D), Night, Color(0xFF050B13))
                        )
                    )
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .padding(horizontal = 22.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("A E T H E R", color = Cyan, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                        Text("Your personal AI space", color = Muted, fontSize = 12.sp)
                    }
                    IconButton(onClick = { showApiSettings = true }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Muted)
                    }
                }

                Spacer(Modifier.height(34.dp))
                Text("Good evening.", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.SemiBold)
                Text("What would you like to do today?", color = Muted, fontSize = 14.sp)
                Spacer(Modifier.height(22.dp))

                Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    Orb(onClick = { status = "Microphone entry point — voice setup coming next" })
                    Column(
                        modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(status, color = Muted, fontSize = 12.sp)
                        Spacer(Modifier.height(5.dp))
                        Text("TAP THE ORB TO TALK", color = Cyan, fontSize = 10.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    Shortcut("Video", Icons.Default.PlayCircle, Modifier.weight(1f)) { status = "Video Storyteller — coming soon" }
                    Shortcut("Music", Icons.Default.MusicNote, Modifier.weight(1f)) { status = "Music tools — coming soon" }
                    Shortcut("Study", Icons.Default.School, Modifier.weight(1f)) { status = "Study mode — coming soon" }
                    Shortcut("Journal", Icons.Default.MenuBook, Modifier.weight(1f)) { status = "Journal — coming soon" }
                }

                Spacer(Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    InfoCard("WEATHER", "Add location", Modifier.weight(1f))
                    InfoCard("DATE", "Today", Modifier.weight(1f))
                    InfoCard("MOOD", "How are you?", Modifier.weight(1f))
                }

                Spacer(Modifier.height(18.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    NavItem("Home", Icons.Default.Home, selectedTab == "Home") { selectedTab = "Home" }
                    NavItem("Mic", Icons.Default.Mic, selectedTab == "Mic") { selectedTab = "Mic"; status = "Tap the orb to start voice input" }
                    NavItem("Yaadein", Icons.Default.Bookmarks, selectedTab == "Yaadein") { selectedTab = "Yaadein"; status = "Memories will be saved only with your permission" }
                    NavItem("Chat", Icons.Default.ChatBubbleOutline, selectedTab == "Chat") { selectedTab = "Chat"; status = "AI chat setup is coming next" }
                }
            }
            }
        }
    }
}

@Composable
private fun ApiSettingsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var apiKey by remember { mutableStateOf(ApiKeyStore.readGeminiKey(context).orEmpty()) }
    var showKey by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("API key not tested yet") }
    var testing by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().background(Night).statusBarsPadding().navigationBarsPadding().padding(22.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Cyan) }
            Text("API SETTINGS", color = Cyan, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(24.dp))
        Text("Connect your AI", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Text("Provider: Google Gemini (currently supported)", color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(18.dp))
        OutlinedTextField(
            value = apiKey, onValueChange = { apiKey = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text("Gemini API key") }, placeholder = { Text("Paste your API key") }, singleLine = true,
            visualTransformation = if (showKey) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = { TextButton(onClick = { showKey = !showKey }) { Text(if (showKey) "HIDE" else "SHOW", color = Cyan) } },
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Cyan, unfocusedBorderColor = Muted, focusedLabelColor = Cyan, cursorColor = Cyan)
        )
        Spacer(Modifier.height(12.dp))
        Text("Key is encrypted on this device with Android Keystore. A private backend is safer for production. Never share the key or commit it to GitHub.", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(18.dp))
        Button(onClick = {
            try { ApiKeyStore.saveGeminiKey(context, apiKey); status = "API key saved securely on this device." }
            catch (_: Exception) { status = "Could not save the key. Please try again." }
        }, modifier = Modifier.fillMaxWidth(), enabled = apiKey.isNotBlank(),
            colors = ButtonDefaults.buttonColors(containerColor = Cyan, contentColor = Night)) { Text("SAVE API KEY") }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = {
            if (apiKey.isBlank()) status = "Enter an API key first."
            else {
                testing = true
                status = "Testing Gemini connection..."
                Thread {
                    val result = try {
                        val encoded = URLEncoder.encode(apiKey.trim(), "UTF-8")
                        val conn = URL("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + encoded).openConnection() as HttpURLConnection
                        conn.requestMethod = "POST"; conn.connectTimeout = 15000; conn.readTimeout = 20000
                        conn.doOutput = true; conn.setRequestProperty("Content-Type", "application/json")
                        conn.outputStream.use { it.write("{\"contents\":[{\"parts\":[{\"text\":\"Reply with OK\"}]}]}".toByteArray(Charsets.UTF_8)) }
                        val code = conn.responseCode; conn.disconnect()
                        when (code) {
                            in 200..299 -> "Gemini connection successful."
                            400, 401, 403 -> "Gemini rejected the key or request (HTTP " + code + "). Check key and API access."
                            429 -> "Gemini quota or rate limit reached (HTTP 429). Google controls this limit."
                            else -> "Connection failed (HTTP " + code + "). Please try again."
                        }
                    } catch (_: Exception) { "Network error. Check internet and try again." }
                    (context as? ComponentActivity)?.runOnUiThread { status = result; testing = false }
                }.start()
            }
        }, modifier = Modifier.fillMaxWidth(), enabled = apiKey.isNotBlank() && !testing,
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Cyan)) { Text(if (testing) "TESTING..." else "TEST CONNECTION") }
        Spacer(Modifier.height(14.dp))
        Text(status, color = if (status.contains("successful", true) || status.contains("saved", true)) Cyan else Muted, fontSize = 13.sp)
        TextButton(onClick = { ApiKeyStore.removeGeminiKey(context); apiKey = ""; status = "Saved Gemini key removed from this device." }) {
            Text("REMOVE SAVED KEY", color = Color(0xFFFF8A8A))
        }
        Text("AETHER adds no artificial message cap. Google's own quota, rate limits and billing rules still apply.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun Orb(onClick: () -> Unit) {
    val transition = rememberInfiniteTransition(label = "orb")
    val pulse by transition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(tween(1800)),
        label = "pulse"
    )
    Box(
        modifier = Modifier
            .size(224.dp)
            .scale(pulse)
            .background(Cyan.copy(alpha = 0.045f), CircleShape)
            .border(1.dp, Cyan.copy(alpha = 0.25f), CircleShape)
            .padding(16.dp)
            .background(Cyan.copy(alpha = 0.07f), CircleShape)
            .border(1.dp, Cyan.copy(alpha = 0.35f), CircleShape)
            .padding(20.dp)
            .background(
                Brush.radialGradient(listOf(Color(0xFF1B718A), Color(0xFF12314A), Color(0xFF0A1727))),
                CircleShape
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.GraphicEq, contentDescription = null, tint = Cyan, modifier = Modifier.size(48.dp))
            Spacer(Modifier.height(8.dp))
            Text("AETHER", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
            Text("AI COMPANION", color = Muted, fontSize = 9.sp, letterSpacing = 2.sp)
        }
    }
}

@Composable
private fun Shortcut(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(
        modifier = modifier
            .background(Panel, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 13.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, contentDescription = label, tint = Cyan, modifier = Modifier.size(22.dp))
        Spacer(Modifier.height(6.dp))
        Text(label, color = Color.White, fontSize = 11.sp)
    }
}

@Composable
private fun InfoCard(title: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.background(Panel, RoundedCornerShape(14.dp)).padding(11.dp)
    ) {
        Text(title, color = Cyan, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        Spacer(Modifier.height(5.dp))
        Text(value, color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun NavItem(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, selected: Boolean, onClick: () -> Unit) {
    Column(
        modifier = Modifier.clickable(onClick = onClick).padding(horizontal = 5.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, contentDescription = label, tint = if (selected) Cyan else Muted, modifier = Modifier.size(21.dp))
        Spacer(Modifier.height(3.dp))
        Text(label, color = if (selected) Cyan else Muted, fontSize = 10.sp)
    }
}
