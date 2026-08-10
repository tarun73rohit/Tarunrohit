package com.example.util

import android.content.Context
import android.content.Intent
import android.provider.MediaStore
import android.provider.Settings
import android.widget.Toast

sealed class SystemActionResult {
    data class Handled(
        val jarvisReply: String,
        val toggleThemeTo: Boolean? = null
    ) : SystemActionResult()

    object NotHandled : SystemActionResult()
}

object SystemAutomationEngine {

    fun processSystemIntent(
        context: Context,
        prompt: String,
        currentIsDark: Boolean
    ): SystemActionResult {
        val text = prompt.lowercase().trim()

        // 1. Theme & Display Settings
        if (text.contains("theme") || text.contains("dark mode") || text.contains("light mode") || text.contains("display setting")) {
            val nextDark = when {
                text.contains("light") -> false
                text.contains("dark") -> true
                else -> !currentIsDark
            }

            launchIntent(context, Settings.ACTION_DISPLAY_SETTINGS)

            val themeName = if (nextDark) "Dark Navy (#0B0F19)" else "Sleek Light Mode"
            val reply = "Switching visual themes to $themeName for you, Tarun 💕. Main Display & Theme Settings bhi khol raha hoon."
            return SystemActionResult.Handled(jarvisReply = reply, toggleThemeTo = nextDark)
        }

        // 2. Lock Screen & Security Settings
        if (text.contains("lock") || text.contains("security") || text.contains("fingerprint") || text.contains("biometric") || text.contains("passcode") || text.contains("pin")) {
            val launched = launchIntent(context, Settings.ACTION_SECURITY_SETTINGS)
            if (!launched) {
                launchIntent(context, Settings.ACTION_SETTINGS)
            }
            val reply = "Executing security protocol... Main aapko Security aur Lock Screen settings par le chal raha hoon, wahan se aap lock manage kar sakte hain, Tarun 💕."
            return SystemActionResult.Handled(jarvisReply = reply)
        }

        // 3. Wi-Fi & Wireless Control
        if (text.contains("wifi") || text.contains("wi-fi") || text.contains("internet settings")) {
            launchIntent(context, Settings.ACTION_WIFI_SETTINGS)
            val reply = "Opening Wi-Fi & Connectivity settings for you, Tarun 💕."
            return SystemActionResult.Handled(jarvisReply = reply)
        }

        // 4. Bluetooth Control
        if (text.contains("bluetooth") || text.contains("bt settings")) {
            launchIntent(context, Settings.ACTION_BLUETOOTH_SETTINGS)
            val reply = "Opening Bluetooth Device Manager, Tarun 💕."
            return SystemActionResult.Handled(jarvisReply = reply)
        }

        // 5. Camera & Vision Scanner
        if (text.contains("camera kholo") || text.contains("open camera") || text.contains("camera settings")) {
            launchIntent(context, MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA)
            val reply = "Initializing DIGUU AI Camera & Vision System, Tarun 💕."
            return SystemActionResult.Handled(jarvisReply = reply)
        }

        // 6. Apps & Permissions
        if (text.contains("app settings") || text.contains("permission") || text.contains("apps kholo")) {
            launchIntent(context, Settings.ACTION_APPLICATION_SETTINGS)
            val reply = "Opening Applications & System Permissions Manager, Tarun 💕."
            return SystemActionResult.Handled(jarvisReply = reply)
        }

        return SystemActionResult.NotHandled
    }

    private fun launchIntent(context: Context, actionString: String): Boolean {
        return try {
            val intent = Intent(actionString).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (e: Exception) {
            try {
                val fallbackIntent = Intent(Settings.ACTION_SETTINGS).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(fallbackIntent)
                true
            } catch (err: Exception) {
                Toast.makeText(context, "Redirecting to Settings page...", Toast.LENGTH_SHORT).show()
                false
            }
        }
    }
}
