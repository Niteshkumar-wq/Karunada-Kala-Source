package com.karunadakala.source.data.service

import com.google.ai.client.generativeai.GenerativeModel

/**
 * Service class for Gemini AI integration.
 * Replace API_KEY with your actual Gemini API key.
 */
class GeminiService {
    private val apiKey = "YOUR_GEMINI_API_KEY_HERE"

    private val model by lazy {
        GenerativeModel(
            modelName = "gemini-pro",
            apiKey = apiKey
        )
    }

    /**
     * Generate a cultural description for an art form.
     */
    suspend fun generateCulturalDescription(artFormName: String, language: String = "English"): String {
        return try {
            val prompt = """
                You are a Karnataka cultural heritage expert. Generate a short, engaging narrative 
                about the art form "$artFormName" from Karnataka, India. 
                Write in $language. Include historical background, cultural significance, 
                and why it matters today. Keep it under 200 words.
            """.trimIndent()
            val response = model.generateContent(prompt)
            response.text ?: "Unable to generate description."
        } catch (e: Exception) {
            "AI description unavailable. Please check your API key."
        }
    }

    /**
     * Answer a cultural question using Gemini.
     */
    suspend fun answerCulturalQuestion(question: String): String {
        return try {
            val prompt = """
                You are a friendly Karnataka cultural heritage guide named "Kala Guide". 
                Answer the following question about Karnataka's traditional arts, crafts, 
                performances, and cultural heritage. Be informative but concise (under 150 words).
                If the question is not related to Karnataka culture, politely redirect.
                
                Question: $question
            """.trimIndent()
            val response = model.generateContent(prompt)
            response.text ?: "I couldn't generate a response. Please try again."
        } catch (e: Exception) {
            "AI service unavailable. Please check your internet connection and API key."
        }
    }

    /**
     * Translate text between English and Kannada.
     */
    suspend fun translate(text: String, targetLanguage: String = "Kannada"): String {
        return try {
            val prompt = "Translate the following text to $targetLanguage:\n\n$text"
            val response = model.generateContent(prompt)
            response.text ?: text
        } catch (e: Exception) {
            text // Return original on failure
        }
    }
}
