package com.joyt24816.videoai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF171522)
private val Purple = Color(0xFF7656E8)
private val Muted = Color(0xFF858292)
private val Canvas = Color(0xFFF7F6FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { VideoAiApp() } }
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

    Scaffold(
        containerColor = Canvas,
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(selected = tab == 0, onClick = { tab = 0 }, icon = { Icon(Icons.Default.AutoAwesome, null) }, label = { Text("Create") })
                NavigationBarItem(selected = tab == 1, onClick = { tab = 1 }, icon = { Icon(Icons.Default.VideoLibrary, null) }, label = { Text("My videos") })
                NavigationBarItem(selected = tab == 2, onClick = { tab = 2 }, icon = { Icon(Icons.Default.Person, null) }, label = { Text("Profile") })
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(22.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(42.dp).background(Purple, RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.AutoAwesome, null, tint = Color.White)
                }
                Spacer(Modifier.width(10.dp))
                Column {
                    Text("VEDIO AI", fontWeight = FontWeight.Black, fontSize = 19.sp, color = Ink)
                    Text("Create beyond imagination", fontSize = 11.sp, color = Muted)
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = { tab = 2 }) { Icon(Icons.Default.Settings, "Settings", tint = Ink) }
            }
            Spacer(Modifier.height(28.dp))

            when (tab) {
                0 -> {
                    Text("Create with AI", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Ink)
                    Text("Turn your ideas into amazing videos", color = Muted, fontSize = 13.sp)
                    Spacer(Modifier.height(22.dp))
                    Text("YOUR PROMPT", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Ink)
                    Spacer(Modifier.height(9.dp))
                    OutlinedTextField(
                        value = prompt, onValueChange = { prompt = it },
                        modifier = Modifier.fillMaxWidth().height(150.dp),
                        placeholder = { Text("Describe the video you imagine...") },
                        shape = RoundedCornerShape(18.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Purple, unfocusedBorderColor = Color(0xFFE7E4ED))
                    )
                    Spacer(Modifier.height(20.dp))
                    Text("VIDEO STYLE", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Ink)
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Cinematic", "Anime", "Realistic").forEach {
                            FilterChip(selected = style == it, onClick = { style = it }, label = { Text(it) })
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    Text("ASPECT RATIO", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Ink)
                    Spacer(Modifier.height(9.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("16:9", "9:16", "1:1").forEach {
                            FilterChip(selected = ratio == it, onClick = { ratio = it }, label = { Text(it) })
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    Text("DURATION", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Ink)
                    Spacer(Modifier.height(9.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("5 sec", "10 sec", "15 sec").forEach {
                            FilterChip(selected = duration == it, onClick = { duration = it }, label = { Text(it) })
                        }
                    }
                    Spacer(Modifier.height(25.dp))
                    Button(
                        onClick = { notice = if (prompt.isBlank()) "Write a video description first." else "واجهة الإنشاء جاهزة، لكن يلزم ربط خادم AI لتوليد الفيديو فعليًا." },
                        modifier = Modifier.fillMaxWidth().height(54.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Purple)
                    ) {
                        Icon(Icons.Default.AutoAwesome, null)
                        Spacer(Modifier.width(9.dp))
                        Text("Generate video", fontWeight = FontWeight.Bold)
                    }
                    if (notice.isNotEmpty()) {
                        Spacer(Modifier.height(12.dp))
                        Text(notice, color = Muted, fontSize = 12.sp)
                    }
                    Spacer(Modifier.height(22.dp))
                    Text("Bring your imagination to life ✨", color = Muted, fontSize = 12.sp)
                }
                1 -> {
                    Text("My videos", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Ink)
                    Spacer(Modifier.height(30.dp))
                    Box(Modifier.fillMaxWidth().height(220.dp).background(Color.White, RoundedCornerShape(20.dp)), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.VideoLibrary, null, tint = Purple, modifier = Modifier.size(42.dp))
                            Spacer(Modifier.height(12.dp))
                            Text("No videos yet", fontWeight = FontWeight.Bold, color = Ink)
                            Text("Your generated videos will appear here", color = Muted, fontSize = 12.sp)
                        }
                    }
                }
                else -> {
                    Text("Profile", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Ink)
                    Spacer(Modifier.height(20.dp))
                    Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Column(Modifier.padding(18.dp)) {
                            Text("Vedio AI", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text("Version 1.0", color = Muted)
                            Spacer(Modifier.height(14.dp))
                            Text("AI video generation requires connecting a compatible generation service through a secure backend.", color = Muted)
                        }
                    }
                }
            }
            Spacer(Modifier.height(28.dp))
        }
    }
}
