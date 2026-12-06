package com.joyt24816.videoai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF191727)
private val Purple = Color(0xFF7657E8)
private val Lilac = Color(0xFFEDE8FF)
private val Muted = Color(0xFF888596)
private val Canvas = Color(0xFFF7F6FA)
private val Border = Color(0xFFEAE8F0)

private data class DemoVideo(val prompt: String, val style: String, val ratio: String, val duration: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme(colorScheme = lightColorScheme(primary = Purple, background = Canvas)) { VideoAiApp() } }
    }
}

@Composable
fun VideoAiApp() {
    var prompt by remember { mutableStateOf("") }
    var style by remember { mutableStateOf("Cinematic") }
    var ratio by remember { mutableStateOf("16:9") }
    var duration by remember { mutableStateOf("5 sec") }
    var tab by remember { mutableIntStateOf(0) }
    var notice by remember { mutableStateOf("") }
    var latest by remember { mutableStateOf<DemoVideo?>(null) }
    val suggestions = listOf("A futuristic city at sunset", "A tiny astronaut on Mars", "A cinematic ocean wave")

    Scaffold(
        containerColor = Canvas,
        bottomBar = {
            NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
                NavigationBarItem(selected = tab == 0, onClick = { tab = 0 }, icon = { Icon(Icons.Default.AutoAwesome, null) }, label = { Text("Create") })
                NavigationBarItem(selected = tab == 1, onClick = { tab = 1 }, icon = { Icon(Icons.Default.VideoLibrary, null) }, label = { Text("My videos") })
                NavigationBarItem(selected = tab == 2, onClick = { tab = 2 }, icon = { Icon(Icons.Default.School, null) }, label = { Text("Learn") })
            }
        }
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(18.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(44.dp).clip(RoundedCornerShape(15.dp)).background(Brush.linearGradient(listOf(Purple, Color(0xFFAA83FF)))), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.AutoAwesome, null, tint = Color.White, modifier = Modifier.size(24.dp))
                }
                Spacer(Modifier.width(11.dp))
                Column {
                    Text("VEDIO AI", fontSize = 19.sp, fontWeight = FontWeight.Black, color = Ink, letterSpacing = 1.sp)
                    Text("Creative video studio", fontSize = 11.sp, color = Muted)
                }
                Spacer(Modifier.weight(1f))
                Surface(shape = CircleShape, color = Lilac) {
                    Row(Modifier.padding(horizontal = 10.dp, vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(6.dp).clip(CircleShape).background(Purple))
                        Spacer(Modifier.width(6.dp))
                        Text("DEMO MODE", fontSize = 9.sp, color = Purple, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(22.dp))

            when (tab) {
                0 -> {
                    Box(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(26.dp))
                            .background(Brush.linearGradient(listOf(Color(0xFF292044), Color(0xFF6849B8), Color(0xFF9C79E8))))
                            .padding(20.dp)
                    ) {
                        Column {
                            Surface(color = Color.White.copy(alpha = 0.16f), shape = RoundedCornerShape(50.dp)) {
                                Text("✦  AI VIDEO CREATOR", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp))
                            }
                            Spacer(Modifier.height(14.dp))
                            Text("Imagine it.\nBring it to life.", color = Color.White, fontSize = 27.sp, lineHeight = 32.sp, fontWeight = FontWeight.ExtraBold)
                            Spacer(Modifier.height(7.dp))
                            Text("Turn a simple idea into a video concept.", color = Color.White.copy(alpha = 0.82f), fontSize = 12.sp)
                            Spacer(Modifier.height(17.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Lightbulb, null, tint = Color(0xFFFFE49A), modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("An educational creative studio", color = Color.White.copy(alpha = 0.9f), fontSize = 10.sp)
                            }
                        }
                    }

                    Spacer(Modifier.height(22.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Describe your video", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Ink)
                        Spacer(Modifier.weight(1f))
                        Text("STEP 01", color = Purple, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(9.dp))
                    OutlinedTextField(
                        value = prompt,
                        onValueChange = { prompt = it; notice = "" },
                        modifier = Modifier.fillMaxWidth().height(142.dp),
                        placeholder = { Text("What do you want to see? Describe the scene, movement, lighting and mood...", fontSize = 12.sp, color = Muted) },
                        shape = RoundedCornerShape(18.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Purple, unfocusedBorderColor = Border, focusedContainerColor = Color.White, unfocusedContainerColor = Color.White)
                    )
                    Spacer(Modifier.height(10.dp))
                    Text("TRY AN IDEA", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Muted, letterSpacing = 1.sp)
                    Spacer(Modifier.height(7.dp))
                    suggestions.forEach { idea ->
                        Surface(
                            modifier = Modifier.fillMaxWidth().padding(bottom = 7.dp).clickable { prompt = idea },
                            shape = RoundedCornerShape(12.dp), color = Color.White, border = androidx.compose.foundation.BorderStroke(1.dp, Border)
                        ) {
                            Row(Modifier.padding(11.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.AutoAwesome, null, tint = Purple, modifier = Modifier.size(15.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(idea, color = Ink, fontSize = 12.sp)
                                Spacer(Modifier.weight(1f))
                                Icon(Icons.Default.Add, null, tint = Muted, modifier = Modifier.size(16.dp))
                            }
                        }
                    }

                    Spacer(Modifier.height(14.dp))
                    SectionTitle("Choose a visual style", "STEP 02")
                    Spacer(Modifier.height(9.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StyleChip("Cinematic", Icons.Default.Movie, style == "Cinematic") { style = "Cinematic" }
                        StyleChip("Anime", Icons.Default.Brush, style == "Anime") { style = "Anime" }
                        StyleChip("Realistic", Icons.Default.CameraAlt, style == "Realistic") { style = "Realistic" }
                    }

                    Spacer(Modifier.height(20.dp))
                    SectionTitle("Video format", "STEP 03")
                    Spacer(Modifier.height(9.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                        listOf("16:9", "9:16", "1:1").forEach { item ->
                            ChoiceCard(item, if (item == "16:9") "Landscape" else if (item == "9:16") "Portrait" else "Square", ratio == item, Modifier.weight(1f)) { ratio = item }
                        }
                    }

                    Spacer(Modifier.height(20.dp))
                    SectionTitle("Duration", "STEP 04")
                    Spacer(Modifier.height(9.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("5 sec", "10 sec", "15 sec").forEach {
                            FilterChip(selected = duration == it, onClick = { duration = it }, label = { Text(it, fontSize = 12.sp) })
                        }
                    }

                    Spacer(Modifier.height(22.dp))
                    Button(
                        onClick = {
                            if (prompt.isBlank()) notice = "Add a video description first."
                            else {
                                latest = DemoVideo(prompt.trim(), style, ratio, duration)
                                notice = "Your educational demo project is ready. No real AI video was rendered."
                                tab = 1
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(17.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Purple)
                    ) {
                        Icon(Icons.Default.AutoAwesome, null)
                        Spacer(Modifier.width(9.dp))
                        Text("Create demo project", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Spacer(Modifier.weight(1f))
                        Icon(Icons.Default.ArrowForward, null)
                    }
                    if (notice.isNotEmpty()) {
                        Spacer(Modifier.height(10.dp))
                        Text(notice, color = Muted, fontSize = 11.sp)
                    }
                    Spacer(Modifier.height(18.dp))
                    Text("Demo experience for learning and UI testing.", color = Muted, fontSize = 10.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                }
                1 -> {
                    Text("My projects", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Ink)
                    Text("Your video ideas in one place", color = Muted, fontSize = 12.sp)
                    Spacer(Modifier.height(18.dp))
                    if (latest == null) {
                        EmptyProjects()
                    } else {
                        ProjectCard(latest!!)
                        Spacer(Modifier.height(12.dp))
                        Text("This is a demo project preview, not a rendered video file.", color = Muted, fontSize = 11.sp)
                        Spacer(Modifier.height(18.dp))
                        OutlinedButton(onClick = { tab = 0 }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) {
                            Icon(Icons.Default.Add, null)
                            Spacer(Modifier.width(7.dp))
                            Text("Create another project")
                        }
                    }
                }
                else -> {
                    Text("Learn & explore", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Ink)
                    Text("A quick guide to making better video prompts", color = Muted, fontSize = 12.sp)
                    Spacer(Modifier.height(18.dp))
                    LearnCard(Icons.Default.EditNote, "1. Describe the scene", "Say what is happening, who or what is in the scene, and where it takes place.")
                    LearnCard(Icons.Default.WbSunny, "2. Add visual details", "Mention lighting, camera movement, colors and the mood you want.")
                    LearnCard(Icons.Default.AspectRatio, "3. Pick the format", "Use portrait for short-form mobile videos, landscape for widescreen, or square for social posts.")
                    LearnCard(Icons.Default.Science, "About demo mode", "This educational version demonstrates the app workflow and saves project settings locally during the session. It does not generate a real AI video.")
                }
            }
            Spacer(Modifier.height(26.dp))
        }
    }
}

@Composable
private fun SectionTitle(title: String, step: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Ink)
        Spacer(Modifier.weight(1f))
        Text(step, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Purple)
    }
}

@Composable
private fun StyleChip(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, selected: Boolean, onClick: () -> Unit) {
    Surface(onClick = onClick, shape = RoundedCornerShape(13.dp), color = if (selected) Lilac else Color.White, border = androidx.compose.foundation.BorderStroke(1.dp, if (selected) Purple else Border)) {
        Row(Modifier.padding(horizontal = 10.dp, vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = if (selected) Purple else Muted, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text(label, fontSize = 11.sp, color = if (selected) Purple else Ink, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium)
        }
    }
}

@Composable
private fun ChoiceCard(label: String, sub: String, selected: Boolean, onClick: () -> Unit) {
    Surface(modifier = Modifier.weight(1f).clickable { onClick() }, shape = RoundedCornerShape(14.dp), color = if (selected) Lilac else Color.White, border = androidx.compose.foundation.BorderStroke(1.dp, if (selected) Purple else Border)) {
        Column(Modifier.padding(vertical = 12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(label, color = if (selected) Purple else Ink, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(sub, color = Muted, fontSize = 9.sp)
        }
    }
}

@Composable
private fun EmptyProjects() {
    Column(Modifier.fillMaxWidth().padding(top = 65.dp, bottom = 65.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(76.dp).clip(CircleShape).background(Lilac), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.VideoLibrary, null, tint = Purple, modifier = Modifier.size(34.dp))
        }
        Spacer(Modifier.height(15.dp))
        Text("No projects yet", color = Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        Text("Your demo projects will appear here.", color = Muted, fontSize = 12.sp)
    }
}

@Composable
private fun ProjectCard(video: DemoVideo) {
    Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column {
            Box(Modifier.fillMaxWidth().height(165.dp).background(Brush.linearGradient(listOf(Color(0xFF28203F), Color(0xFF7657C8), Color(0xFFB39BEF)))), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.AutoAwesome, null, tint = Color.White, modifier = Modifier.size(38.dp))
                    Spacer(Modifier.height(8.dp))
                    Text("VIDEO CONCEPT", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text("Educational preview", color = Color.White.copy(alpha = 0.8f), fontSize = 10.sp)
                }
                Surface(Modifier.align(Alignment.TopEnd).padding(12.dp), color = Color.White.copy(alpha = 0.2f), shape = RoundedCornerShape(50.dp)) {
                    Text("DEMO", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                }
            }
            Column(Modifier.padding(16.dp)) {
                Text(video.prompt, color = Ink, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    MetaPill(video.style)
                    MetaPill(video.ratio)
                    MetaPill(video.duration)
                }
            }
        }
    }
}

@Composable
private fun MetaPill(text: String) {
    Surface(color = Lilac, shape = RoundedCornerShape(8.dp)) {
        Text(text, color = Purple, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp))
    }
}

@Composable
private fun LearnCard(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, body: String) {
    Card(Modifier.fillMaxWidth().padding(bottom = 11.dp), shape = RoundedCornerShape(17.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Box(Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(Lilac), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = Purple)
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(Modifier.height(4.dp))
                Text(body, color = Muted, fontSize = 11.sp, lineHeight = 17.sp)
            }
        }
    }
}
