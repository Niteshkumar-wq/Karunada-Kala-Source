package com.karunadakala.source.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.karunadakala.source.data.SampleData
import com.karunadakala.source.data.model.*
import kotlinx.coroutines.tasks.await

class KarunadaRepository {
    private val firestore = FirebaseFirestore.getInstance()

    // Art Forms
    fun getArtForms(): List<ArtForm> = SampleData.artForms
    fun getArtFormById(id: String): ArtForm? = SampleData.artForms.find { it.id == id }

    // Artisans
    fun getArtisans(): List<Artisan> = SampleData.artisans
    fun getArtisanById(id: String): Artisan? = SampleData.artisans.find { it.id == id }
    fun getArtisansByArtForm(artFormId: String): List<Artisan> =
        SampleData.artisans.filter { it.artFormId == artFormId }

    // Events - local fallback
    fun getEvents(): List<CulturalEvent> = SampleData.events

    // Events from Firebase
    suspend fun getEventsFromFirebase(): List<CulturalEvent> {
        return try {
            val snapshot = firestore.collection("events").get().await()
            snapshot.documents.mapNotNull { doc ->
                doc.toObject(CulturalEvent::class.java)?.copy(id = doc.id)
            }
        } catch (e: Exception) {
            SampleData.events // Fallback to local
        }
    }

    // Workshop Registration
    suspend fun submitWorkshopRegistration(registration: WorkshopRegistration): Boolean {
        return try {
            firestore.collection("workshop_registrations")
                .add(mapOf(
                    "fullName" to registration.fullName,
                    "phoneNumber" to registration.phoneNumber,
                    "email" to registration.email,
                    "artFormOfInterest" to registration.artFormOfInterest,
                    "preferredDate" to registration.preferredDate,
                    "registeredAt" to registration.registeredAt,
                    "status" to registration.status
                )).await()
            true
        } catch (e: Exception) {
            false
        }
    }

    // Submit a new event
    suspend fun submitEvent(event: CulturalEvent): Boolean {
        return try {
            firestore.collection("events")
                .add(mapOf(
                    "name" to event.name,
                    "artType" to event.artType,
                    "description" to event.description,
                    "date" to event.date,
                    "location" to event.location,
                    "organizerName" to event.organizerName,
                    "organizerContact" to event.organizerContact
                )).await()
            true
        } catch (e: Exception) {
            false
        }
    }
}
