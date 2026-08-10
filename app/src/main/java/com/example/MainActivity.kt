package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Grid3x3
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import com.example.data.ChatMessage
import com.example.data.GeminiRepository
import com.example.data.MessageSender
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.MyApplicationTheme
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
            MyApplicationTheme {
                MainAppScreen(repository = repository)
            }
        }
    }
}

enum class NavigationTab(val title: String, val icon: ImageVector) {
    HOME("80+ Tools", Icons.Default.Grid3x3),
    CHAT("AI Chat", Icons.Default.ChatBubble),
    SETTINGS("Key & Settings", Icons.Default.Key)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen(repository: GeminiRepository) {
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
            isGenerating = true
            chatError = null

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
                        label = { Text(text = tab.title, fontWeight = if (selectedTab == tab) FontWeight.Bold else FontWeight.Normal) }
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

                NavigationTab.SETTINGS -> {
                    SettingsScreen(
                        repository = repository,
                        onApiKeyUpdated = { refreshKeyStatus() }
                    )
                }
            }
        }
    }
}
