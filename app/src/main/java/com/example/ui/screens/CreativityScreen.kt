package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

data class CreativeTool(
    val id: String,
    val title: String,
    val category: String,
    val description: String,
    val icon: ImageVector,
    val promptTemplate: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreativityScreen(
    onNavigateToChatWithPrompt: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var inputConcept by remember { mutableStateOf("") }

    val creativeTools = remember {
        listOf(
            CreativeTool(
                id = "c1",
                title = "Midjourney v6 Photorealistic Prompt Builder",
                category = "Image Generation",
                description = "Crafts hyper-detailed Midjourney v6 parameters with focal length, lighting, aspect ratios (--ar 16:9), and style keywords.",
                icon = Icons.Default.Palette,
                promptTemplate = "Generate 3 photorealistic Midjourney v6 prompts with --ar 16:9, volumetric lighting, 8k resolution, cinematic atmosphere for this idea: "
            ),
            CreativeTool(
                id = "c2",
                title = "Viral Reels & Shorts Scriptwriter",
                category = "Video Content",
                description = "Generates high-hook 30-second video scripts complete with visual cues, voiceover lines, and trending audio suggestions.",
                icon = Icons.Default.Videocam,
                promptTemplate = "Write a viral 30-second Instagram Reel / YouTube Shorts script with a strong 3-second hook, fast pacing, visual directions, and caption ideas for: "
            ),
            CreativeTool(
                id = "c3",
                title = "Copywriting Hook & Headline Generator",
                category = "Marketing",
                description = "Creates 10 high-converting headlines, email subject lines, and ad hooks using proven psychological frameworks (PAS, AIDA).",
                icon = Icons.Default.LocalOffer,
                promptTemplate = "Generate 10 magnetic headlines and email subject lines (using PAS and AIDA frameworks) for the following product/topic: "
            ),
            CreativeTool(
                id = "c4",
                title = "Meme Concept & Punchline Creator",
                category = "Social Media",
                description = "Brainstorms hilarious meme templates, image descriptions, and top/bottom text punchlines.",
                icon = Icons.Default.SentimentVerySatisfied,
                promptTemplate = "Create 5 hilarious viral meme concepts with image description and punchline text for: "
            ),
            CreativeTool(
                id = "c5",
                title = "Hinglish Content Localizer",
                category = "Localization",
                description = "Adapts English marketing scripts into natural, relatable Hinglish/Hindi/Gujarati colloquial slang.",
                icon = Icons.Default.Translate,
                promptTemplate = "Adapt this content into ultra-engaging, modern Hinglish with authentic tone and local slang: "
            )
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        // Header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = DarkSurface,
            tonalElevation = 2.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Text(
                    text = "DIGUU AI Creativity Suite",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary
                )
                Text(
                    text = "Midjourney Prompts, Viral Scripts, Copywriting & Memes",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkCard)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = NeonPurple
                            )
                            Text(
                                text = "Creative Concept Studio",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = TextPrimary
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedTextField(
                            value = inputConcept,
                            onValueChange = { inputConcept = it },
                            placeholder = { Text("e.g., Electric futuristic scooter launched in Mumbai...") },
                            modifier = Modifier.fillMaxWidth(),
                            maxLines = 3,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = NeonPurple,
                                unfocusedBorderColor = OutlineBorder
                            )
                        )
                    }
                }
            }

            item {
                Text(
                    text = "AI Creative Generators",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }

            items(creativeTools, key = { it.id }) { tool ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkCard)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(NeonPurple.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = tool.icon,
                                    contentDescription = null,
                                    tint = NeonPurple
                                )
                            }
                            Column {
                                Text(
                                    text = tool.title,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = TextPrimary
                                )
                                Text(
                                    text = tool.category,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = NeonCyan
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = tool.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = {
                                val fullPrompt = if (inputConcept.isNotBlank()) {
                                    "${tool.promptTemplate}\n$inputConcept"
                                } else {
                                    tool.promptTemplate
                                }
                                onNavigateToChatWithPrompt(fullPrompt)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = NeonPurple)
                        ) {
                            Icon(imageVector = Icons.Default.Brush, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Generate in AI Chat")
                        }
                    }
                }
            }
        }
    }
}
