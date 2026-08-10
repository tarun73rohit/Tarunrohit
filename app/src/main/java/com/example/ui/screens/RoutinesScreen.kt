package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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

data class RoutineItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val icon: ImageVector,
    val isEnabled: Boolean = true,
    val promptTemplate: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoutinesScreen(
    onRunRoutine: (prompt: String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    var routines by remember {
        mutableStateOf(
            listOf(
                RoutineItem(
                    id = "r1",
                    title = "Morning Work Digest",
                    subtitle = "Runs daily at 8:00 AM",
                    description = "Summarize top priority tasks, high-priority emails, and draft daily goals in Hinglish/English.",
                    icon = Icons.Default.WbSunny,
                    promptTemplate = "Create a crisp Morning Work Digest in Hinglish with top 5 priority goals, focus points, and productivity advice for today."
                ),
                RoutineItem(
                    id = "r2",
                    title = "WhatsApp AI Auto-Reply Manager",
                    subtitle = "Active - Responds to customer inquiries",
                    description = "Automatically draft polite business responses in Hindi/Gujarati/English for incoming client messages.",
                    icon = Icons.Default.QuestionAnswer,
                    promptTemplate = "You are an AI WhatsApp Customer Auto-Responder. Draft 3 friendly, professional response variations for this customer message: "
                ),
                RoutineItem(
                    id = "r3",
                    title = "Evening Reflection & Memory Log",
                    subtitle = "Runs daily at 9:00 PM",
                    description = "Logs daily accomplishments, key learnings, and tracks mental wellness habits.",
                    icon = Icons.Default.NightsStay,
                    promptTemplate = "Create an Evening Reflection template asking 3 guided journal questions in simple language to review my productivity today."
                ),
                RoutineItem(
                    id = "r4",
                    title = "Meeting Action Item Extractor",
                    subtitle = "Manual Trigger",
                    description = "Converts messy raw voice/text meeting notes into structured action items with assigned owners.",
                    icon = Icons.Default.PlaylistAddCheck,
                    promptTemplate = "Extract key action items, decisions, and deadlines from these meeting notes: "
                ),
                RoutineItem(
                    id = "r5",
                    title = "Code Review & Bug Hunter",
                    subtitle = "Developer Workflow",
                    description = "Scans code snippets for performance bottlenecks, edge case bugs, and refactoring suggestions.",
                    icon = Icons.Default.BugReport,
                    promptTemplate = "Perform a thorough code review on this snippet, highlighting bugs, security risks, and optimization tips: "
                )
            )
        )
    }

    var customInput by remember { mutableStateOf("") }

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
                    text = "DIGUU AI Routines",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary
                )
                Text(
                    text = "Automated AI Workflows & WhatsApp Auto-Reply System",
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
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.FlashOn,
                                contentDescription = null,
                                tint = NeonCyan
                            )
                            Text(
                                text = "Run Quick AI Routine",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = TextPrimary
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedTextField(
                            value = customInput,
                            onValueChange = { customInput = it },
                            placeholder = { Text("Enter text or context for routine execution...") },
                            modifier = Modifier.fillMaxWidth(),
                            maxLines = 3,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = NeonCyan,
                                unfocusedBorderColor = OutlineBorder
                            )
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = {
                                if (customInput.isNotBlank()) {
                                    onRunRoutine("Execute AI Routine with input: $customInput")
                                    customInput = ""
                                } else {
                                    Toast.makeText(context, "Please enter some text first", Toast.LENGTH_SHORT).show()
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = NeonCyan)
                        ) {
                            Icon(imageVector = Icons.Default.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Execute Routine in Chat")
                        }
                    }
                }
            }

            item {
                Text(
                    text = "Configured AI Workflows",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }

            items(routines, key = { it.id }) { routine ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkCard)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(NeonBlue.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = routine.icon,
                                contentDescription = null,
                                tint = NeonBlue
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = routine.title,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = TextPrimary
                            )
                            Text(
                                text = routine.subtitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = NeonGreen
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = routine.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            OutlinedButton(
                                onClick = {
                                    onRunRoutine(routine.promptTemplate)
                                },
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = NeonPurple)
                            ) {
                                Icon(imageVector = Icons.Default.PlayCircleFilled, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Trigger Routine", fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}
