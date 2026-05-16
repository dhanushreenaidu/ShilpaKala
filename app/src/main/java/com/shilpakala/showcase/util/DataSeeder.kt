package com.shilpakala.showcase.util

import com.shilpakala.showcase.domain.model.*
import com.shilpakala.showcase.domain.repository.GalleryRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DataSeeder @Inject constructor(
    private val galleryRepository: GalleryRepository
) {
    suspend fun seedAll() {
        try {
            // 1. Ensure realistic sculptors are present
            val existingArtists = galleryRepository.getAllArtists().first()
            if (existingArtists.isEmpty()) {
                seedArtists()
            }
            
            // 2. ACTIVELY REMOVE FAKE SCULPTURES (IDs starting with SK20)
            // This cleans up the gallery as requested by the user
            galleryRepository.getAllSculptures().first().forEach { sculpture ->
                if (sculpture.id.startsWith("SK20")) {
                    galleryRepository.deleteSculpture(sculpture.id)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun clearAndSeed() {
        galleryRepository.clearAllData()
        seedAll()
    }

    private suspend fun seedArtists(): List<Artist> {
        // No check for existing, we want a clean set

        val artistData = listOf(
            Artist(
                id = "A1",
                name = "Ravi Shilpi",
                photoUrl = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e",
                biography = "A master granite sculptor from Shivarapatna known for intricate Hoysala temple carvings and divine idol craftsmanship.",
                yearsOfExperience = 28,
                specialtyStyles = listOf("Hoysala", "Granite", "Temple Art"),
                workshopLocation = "Shivarapatna, Karnataka",
                contactNumber = "919876543210",
                portfolioStats = mapOf("Sculptures" to "180+", "Awards" to "6")
            ),
            Artist(
                id = "A2",
                name = "Mahadeva Acharya",
                photoUrl = "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d",
                biography = "Specializes in large-scale temple sculptures inspired by ancient Karnataka architecture.",
                yearsOfExperience = 34,
                specialtyStyles = listOf("Temple Sculptures", "Black Stone"),
                workshopLocation = "Mysuru, Karnataka",
                contactNumber = "919845612340",
                portfolioStats = mapOf("Projects" to "95+", "Exhibitions" to "12")
            ),
            Artist(
                id = "A3",
                name = "Lakshman Sthapathi",
                photoUrl = "https://images.unsplash.com/photo-1504593811423-6dd665756598",
                biography = "Traditional artisan preserving sacred idol carving techniques passed down across generations.",
                yearsOfExperience = 22,
                specialtyStyles = listOf("Soapstone", "Sacred Idols"),
                workshopLocation = "Belur, Karnataka",
                contactNumber = "919980112233",
                portfolioStats = mapOf("Clients" to "80+", "Temple Works" to "40")
            ),
            Artist(
                id = "A4",
                name = "Narayana Murthy Shilpi",
                photoUrl = "https://images.unsplash.com/photo-1504257432389-52343af06ae3",
                biography = "Known for detailed pillar carvings and mythological stone reliefs.",
                yearsOfExperience = 19,
                specialtyStyles = listOf("Relief Carving", "Granite"),
                workshopLocation = "Halebidu, Karnataka",
                contactNumber = "919999887766",
                portfolioStats = mapOf("Installations" to "60+", "Awards" to "3")
            ),
            Artist(
                id = "A5",
                name = "Ramesh Kalakar",
                photoUrl = "https://images.unsplash.com/photo-1494790108377-be9c29b29330",
                biography = "Expert in wooden temple idols and handcrafted decorative carvings.",
                yearsOfExperience = 16,
                specialtyStyles = listOf("Wood Carving", "Temple Decor"),
                workshopLocation = "Udupi, Karnataka",
                contactNumber = "919741258963",
                portfolioStats = mapOf("Woodworks" to "120+", "Exports" to "15")
            ),
            Artist(
                id = "A6",
                name = "S. G. Vasudev",
                photoUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6a/S_G_Vasudev_IMG_20180930_152113.jpg/512px-S_G_Vasudev_IMG_20180930_152113.jpg",
                biography = "Celebrated artist blending contemporary artistic influence with classical Indian sculpture traditions.",
                yearsOfExperience = 40,
                specialtyStyles = listOf("Contemporary Heritage", "Bronze"),
                workshopLocation = "Bengaluru, Karnataka",
                contactNumber = "919876001122",
                portfolioStats = mapOf("Exhibitions" to "50+", "Collections" to "200+")
            ),
            Artist(
                id = "A7",
                name = "Veeranna Shilpakar",
                photoUrl = "https://images.unsplash.com/photo-1519085360753-af0119f7cbe7",
                biography = "Crafts intricate black stone sculptures inspired by Vijayanagara temple motifs.",
                yearsOfExperience = 24,
                specialtyStyles = listOf("Black Stone", "Vijayanagara"),
                workshopLocation = "Hampi, Karnataka",
                contactNumber = "919880123456",
                portfolioStats = mapOf("Temple Works" to "70+", "Awards" to "4")
            ),
            Artist(
                id = "A8",
                name = "Keshava Murthy",
                photoUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d",
                biography = "A skilled artisan creating spiritual idols and decorative temple installations.",
                yearsOfExperience = 18,
                specialtyStyles = listOf("Marble", "Temple Installations"),
                workshopLocation = "Shravanabelagola, Karnataka",
                contactNumber = "919812345678",
                portfolioStats = mapOf("Installations" to "45+", "Clients" to "100+")
            )
        )

        artistData.forEach { galleryRepository.addArtist(it) }
        return galleryRepository.getAllArtists().first()
    }
}

