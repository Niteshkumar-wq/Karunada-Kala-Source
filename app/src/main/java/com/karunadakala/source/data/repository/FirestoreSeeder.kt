package com.karunadakala.source.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.karunadakala.source.data.SampleData
import kotlinx.coroutines.tasks.await

/**
 * Utility to seed Firestore with sample data for demo purposes.
 * Call this once during initial setup.
 */
class FirestoreSeeder {
    private val firestore = FirebaseFirestore.getInstance()

    suspend fun seedArtForms() {
        SampleData.artForms.forEach { artForm ->
            try {
                firestore.collection("art_forms").document(artForm.id)
                    .set(mapOf(
                        "name" to artForm.name,
                        "nameKannada" to artForm.nameKannada,
                        "category" to artForm.category,
                        "region" to artForm.region,
                        "regionKannada" to artForm.regionKannada,
                        "description" to artForm.description,
                        "descriptionKannada" to artForm.descriptionKannada,
                        "history" to artForm.history,
                        "historyKannada" to artForm.historyKannada,
                        "culturalSignificance" to artForm.culturalSignificance,
                        "culturalSignificanceKannada" to artForm.culturalSignificanceKannada,
                        "videoUrl" to artForm.videoUrl,
                        "iconEmoji" to artForm.iconEmoji
                    )).await()
            } catch (_: Exception) {}
        }
    }

    suspend fun seedArtisans() {
        SampleData.artisans.forEach { artisan ->
            try {
                firestore.collection("artisans").document(artisan.id)
                    .set(mapOf(
                        "name" to artisan.name,
                        "nameKannada" to artisan.nameKannada,
                        "artForm" to artisan.artForm,
                        "artFormId" to artisan.artFormId,
                        "speciality" to artisan.speciality,
                        "specialityKannada" to artisan.specialityKannada,
                        "yearsOfExperience" to artisan.yearsOfExperience,
                        "phoneNumber" to artisan.phoneNumber,
                        "location" to artisan.location,
                        "locationKannada" to artisan.locationKannada,
                        "latitude" to artisan.latitude,
                        "longitude" to artisan.longitude,
                        "bio" to artisan.bio,
                        "bioKannada" to artisan.bioKannada,
                        "locationType" to artisan.locationType.name
                    )).await()
            } catch (_: Exception) {}
        }
    }

    suspend fun seedEvents() {
        SampleData.events.forEach { event ->
            try {
                firestore.collection("events").document(event.id)
                    .set(mapOf(
                        "name" to event.name,
                        "nameKannada" to event.nameKannada,
                        "artType" to event.artType,
                        "description" to event.description,
                        "date" to event.date,
                        "location" to event.location,
                        "locationKannada" to event.locationKannada,
                        "organizerName" to event.organizerName,
                        "organizerContact" to event.organizerContact
                    )).await()
            } catch (_: Exception) {}
        }
    }

    suspend fun seedAll() {
        seedArtForms()
        seedArtisans()
        seedEvents()
    }
}
