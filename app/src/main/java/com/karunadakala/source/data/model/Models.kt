package com.karunadakala.source.data.model

data class ArtForm(
    val id: String = "",
    val name: String = "",
    val nameKannada: String = "",
    val category: String = "",
    val region: String = "",
    val regionKannada: String = "",
    val description: String = "",
    val descriptionKannada: String = "",
    val history: String = "",
    val historyKannada: String = "",
    val culturalSignificance: String = "",
    val culturalSignificanceKannada: String = "",
    val imageUrl: String = "",
    val videoUrl: String = "",
    val iconEmoji: String = "🎭"
)

data class Artisan(
    val id: String = "",
    val name: String = "",
    val nameKannada: String = "",
    val artForm: String = "",
    val artFormId: String = "",
    val speciality: String = "",
    val specialityKannada: String = "",
    val yearsOfExperience: Int = 0,
    val phoneNumber: String = "",
    val email: String = "",
    val location: String = "",
    val locationKannada: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val photoUrl: String = "",
    val galleryUrls: List<String> = emptyList(),
    val bio: String = "",
    val bioKannada: String = "",
    val locationType: LocationType = LocationType.WORKSHOP
)

enum class LocationType { WORKSHOP, PERFORMANCE }

data class CulturalEvent(
    val id: String = "",
    val name: String = "",
    val nameKannada: String = "",
    val artType: String = "",
    val description: String = "",
    val descriptionKannada: String = "",
    val date: Long = 0L,
    val endDate: Long = 0L,
    val location: String = "",
    val locationKannada: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val organizerName: String = "",
    val organizerContact: String = "",
    val imageUrl: String = "",
    val isUpcoming: Boolean = true
)

data class WorkshopRegistration(
    val id: String = "",
    val fullName: String = "",
    val phoneNumber: String = "",
    val email: String = "",
    val artFormOfInterest: String = "",
    val preferredDate: String = "",
    val registeredAt: Long = System.currentTimeMillis(),
    val status: String = "pending"
)

data class ChatMessage(
    val id: String = "",
    val text: String = "",
    val isFromUser: Boolean = true,
    val timestamp: Long = System.currentTimeMillis()
)
