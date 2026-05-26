package com.example.data

import androidx.room.*

@Entity(tableName = "farmer_profile")
data class FarmerProfile(
    @PrimaryKey val id: Int = 1,
    val name: String,
    val phone: String,
    val district: String,
    val preferredLanguage: String, // "en" (English) or "si" (Sinhala)
    val isRegistered: Boolean = false
)

@Entity(tableName = "crop_fields")
data class CropField(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fieldName: String,
    val cropType: String, // e.g., "Paddy", "Tea", "Coconut", "Cinnamon", "Potato"
    val sizeHectares: Double,
    val sowingDate: String,
    val soilMoisture: Double = 35.0, // initial percentage
    val lastWateredTime: String = "Not today"
)

@Entity(tableName = "notifications")
data class NotificationItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titleEn: String,
    val messageEn: String,
    val titleSi: String,
    val messageSi: String,
    val time: String,
    val isRead: Boolean = false,
    val category: String // "weather", "market", "pest", "water", "fertilizer"
)
