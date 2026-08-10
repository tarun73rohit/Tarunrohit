package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

class GeminiRepository(private val context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("ai_tools_studio_prefs", Context.MODE_PRIVATE)

    private val client = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    fun getSavedApiKey(): String {
        val userKey = prefs.getString("user_gemini_api_key", "")?.trim() ?: ""
        if (userKey.isNotEmpty()) {
            return userKey
        }
        val envKey = try {
            BuildConfig.GEMINI_API_KEY
        } catch (e: Exception) {
            ""
        }
        return if (envKey.isNotEmpty() && envKey != "MY_GEMINI_API_KEY") envKey else ""
    }

    fun saveApiKey(key: String) {
        prefs.edit().putString("user_gemini_api_key", key.trim()).apply()
    }

    fun clearSavedApiKey() {
        prefs.edit().remove("user_gemini_api_key").apply()
    }

    suspend fun generateContent(
        prompt: String,
        systemInstruction: String? = null,
        model: String = "gemini-1.5-flash"
    ): Result<String> = withContext(Dispatchers.IO) {
        val apiKey = getSavedApiKey()
        if (apiKey.isEmpty()) {
            return@withContext Result.failure(
                IllegalArgumentException(
                    "API Key Missing: No valid Gemini API key found in LocalStorage ('user_gemini_api_key') or environment variables. Please add your API key in Settings."
                )
            )
        }

        try {
            val url = "https://generativelanguage.googleapis.com/v1beta/models/$model:generateContent?key=$apiKey"

            val partsArray = JSONArray().apply {
                put(JSONObject().put("text", prompt))
            }
            val contentsArray = JSONArray().apply {
                put(JSONObject().put("parts", partsArray))
            }

            val requestJson = JSONObject().apply {
                put("contents", contentsArray)
                if (!systemInstruction.isNullOrBlank()) {
                    val sysPart = JSONArray().apply {
                        put(JSONObject().put("text", systemInstruction))
                    }
                    put("systemInstruction", JSONObject().put("parts", sysPart))
                }
            }

            val body = requestJson.toString().toRequestBody("application/json; charset=utf-8".toMediaType())
            val request = Request.Builder()
                .url(url)
                .post(body)
                .build()

            val response = client.newCall(request).execute()
            val responseBodyString = response.body?.string() ?: ""

            if (!response.isSuccessful) {
                val exactError = parseExactError(responseBodyString, response.code)
                return@withContext Result.failure(Exception(exactError))
            }

            val jsonResponse = JSONObject(responseBodyString)
            if (jsonResponse.has("error")) {
                val errObj = jsonResponse.getJSONObject("error")
                val errMsg = errObj.optString("message", "Unknown Gemini API error")
                return@withContext Result.failure(Exception("Gemini API Error: $errMsg"))
            }

            val candidates = jsonResponse.optJSONArray("candidates")
            if (candidates == null || candidates.length() == 0) {
                return@withContext Result.failure(Exception("Gemini API returned an empty response (no candidates)."))
            }

            val firstCandidate = candidates.getJSONObject(0)
            val finishReason = firstCandidate.optString("finishReason", "")
            if (finishReason == "SAFETY" || finishReason == "RECITATION") {
                return@withContext Result.failure(Exception("Response blocked by Gemini content policy: $finishReason"))
            }

            val content = firstCandidate.optJSONObject("content")
            val parts = content?.optJSONArray("parts")
            val text = parts?.optJSONObject(0)?.optString("text")

            if (text.isNullOrBlank()) {
                Result.failure(Exception("No text generated in response candidate."))
            } else {
                Result.success(text)
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network/API Exception: ${e.localizedMessage ?: e.message ?: "Unknown error"}"))
        }
    }

    private fun parseExactError(responseBody: String, statusCode: Int): String {
        return try {
            if (responseBody.isNotBlank()) {
                val json = JSONObject(responseBody)
                if (json.has("error")) {
                    val err = json.getJSONObject("error")
                    val msg = err.optString("message", "")
                    val status = err.optString("status", "")
                    val code = err.optInt("code", statusCode)
                    if (code == 401 || status == "UNAUTHENTICATED") {
                        return "API Key Error (401): The active Gemini API key is invalid or unauthorized. Please set a valid Gemini API key in the Profile tab."
                    }
                    return "HTTP $code [$status]: $msg"
                }
            }
            if (statusCode == 401) {
                return "API Key Error (401): Unauthorized request. Please verify or update your Gemini API key in the Profile tab."
            }
            "HTTP $statusCode: ${responseBody.ifBlank { "Request failed without error message body." }}"
        } catch (e: Exception) {
            "HTTP $statusCode error occurred. Raw response: ${responseBody.take(200)}"
        }
    }
}
