package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import com.example.data.ChatMessage
import com.example.data.GeminiRepository
import com.example.data.MessageSender
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.CreativityScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.RoutinesScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.util.SystemActionResult
import com.example.util.SystemAutomationEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {

    private lateinit var repository: GeminiRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        repository = GeminiRepository(this)

        setContent {
            var isDarkMode by remember { mutableStateOf(true) }

            MyApplicationTheme(darkTheme = isDarkMode) {
                MainAppScreen(
                    repository = repository,
                    isDarkMode = isDarkMode,
                    onToggleDarkMode = { isDarkMode = !isDarkMode },
                    onSetDarkMode = { isDarkMode = it }
                )
            }
        }
    }
}

enum class NavigationTab(val title: String, val icon: ImageVector) {
    HOME("HOME", Icons.Default.Home),
    CHAT("CHAT", Icons.Default.ChatBubble),
    ROUTINES("ROUTINES", Icons.Default.Schedule),
    CREATIVITY("CREATIVITY", Icons.Default.AutoAwesome),
    PROFILE("PROFILE", Icons.Default.Person)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen(
    repository: GeminiRepository,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    onSetDarkMode: (Boolean) -> Unit
) {
    val context = LocalContext.current
    var selectedTab by remember { mutableStateOf(NavigationTab.HOME) }
    var apiKeyConfigured by remember { mutableStateOf(repository.getSavedApiKey().isNotEmpty()) }

    var chatMessages by remember { mutableStateOf(listOf<ChatMessage>()) }
    var isGenerating by remember { mutableStateOf(false) }
    var chatError by remember { mutableStateOf<String?>(null) }

    val coroutineScope = rememberCoroutineScope()

    val refreshKeyStatus = {
        apiKeyConfigured = repository.getSavedApiKey().isNotEmpty()
    }

    val sendMessage: (String) -> Unit = { userPrompt ->
        if (userPrompt.isNotBlank()) {
            val userMsg = ChatMessage(sender = MessageSender.USER, text = userPrompt)
            chatMessages = chatMessages + userMsg
            chatError = null

            // First check if user prompt is a System Security / Automation command
            val systemResult = SystemAutomationEngine.processSystemIntent(
                context = context,
                prompt = userPrompt,
                currentIsDark = isDarkMode
            )

            if (systemResult is SystemActionResult.Handled) {
                systemResult.toggleThemeTo?.let { newDark ->
                    onSetDarkMode(newDark)
                }
                val jarvisMsg = ChatMessage(sender = MessageSender.GEMINI, text = systemResult.jarvisReply)
                chatMessages = chatMessages + jarvisMsg
            } else {
                // Otherwise process with Gemini API
                isGenerating = true
                coroutineScope.launch(Dispatchers.IO) {
                    val result = repository.generateContent(
                        prompt = userPrompt,
                        model = "gemini-1.5-flash"
                    )

                    withContext(Dispatchers.Main) {
                        isGenerating = false
                        result.onSuccess { replyText ->
                            val geminiMsg = ChatMessage(sender = MessageSender.GEMINI, text = replyText)
                            chatMessages = chatMessages + geminiMsg
                        }.onFailure { exception ->
                            chatError = exception.message ?: "Request failed with unknown error"
                        }
                    }
                }
            }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(
                windowInsets = WindowInsets.navigationBars
            ) {
                NavigationTab.values().forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = { Icon(imageVector = tab.icon, contentDescription = tab.title) },
                        label = {
                            Text(
                                text = tab.title,
                                fontSize = 10.sp,
                                fontWeight = if (selectedTab == tab) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                NavigationTab.HOME -> {
                    HomeScreen(
                        onRunTool = { prompt, onResult ->
                            coroutineScope.launch(Dispatchers.IO) {
                                val res = repository.generateContent(prompt, model = "gemini-1.5-flash")
                                withContext(Dispatchers.Main) {
                                    onResult(res)
                                }
                            }
                        },
                        onNavigateToChatWithText = { text ->
                            selectedTab = NavigationTab.CHAT
                            sendMessage(text)
                        }
                    )
                }

                NavigationTab.CHAT -> {
                    ChatScreen(
                        messages = chatMessages,
                        isGenerating = isGenerating,
                        apiKeyConfigured = apiKeyConfigured,
                        errorMessage = chatError,
                        onSendMessage = sendMessage,
                        onClearChat = {
                            chatMessages = emptyList()
                            chatError = null
                        }
                    )
                }

                NavigationTab.ROUTINES -> {
                    RoutinesScreen(
                        onRunRoutine = { prompt ->
                            selectedTab = NavigationTab.CHAT
                            sendMessage(prompt)
                        }
                    )
                }

                NavigationTab.CREATIVITY -> {
                    CreativityScreen(
                        onNavigateToChatWithPrompt = { prompt ->
                            selectedTab = NavigationTab.CHAT
                            sendMessage(prompt)
                        }
                    )
                }

                NavigationTab.PROFILE -> {
                    ProfileScreen(
                        repository = repository,
                        onApiKeyUpdated = { refreshKeyStatus() }
                    )
                }
            }
        }
    }
}

