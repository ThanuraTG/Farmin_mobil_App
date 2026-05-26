package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class FarmingViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: FarmingRepository

    // Raw Room flows
    val farmerProfile: StateFlow<FarmerProfile?>
    val allFields: StateFlow<List<CropField>>
    val allNotifications: StateFlow<List<NotificationItem>>

    // Pre-registration selected language
    private val _preRegLanguage = MutableStateFlow("en")
    val preRegLanguage: StateFlow<String> = _preRegLanguage.asStateFlow()

    init {
        val database = AppDatabase.getInstance(application)
        val dao = database.farmingDao()
        repository = FarmingRepository(dao)

        farmerProfile = repository.farmerProfile.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

        allFields = repository.allFields.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        allNotifications = repository.allNotifications.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun setPreRegLanguage(lang: String) {
        viewModelScope.launch {
            _preRegLanguage.value = lang
            // If already registered, update preferred language in DB
            farmerProfile.value?.let { profile ->
                repository.saveFarmerProfile(profile.copy(preferredLanguage = lang))
            }
        }
    }

    fun registerFarmer(name: String, phone: String, district: String, language: String) {
        viewModelScope.launch {
            val profile = FarmerProfile(
                name = name,
                phone = phone,
                district = district,
                preferredLanguage = language,
                isRegistered = true
            )
            repository.saveFarmerProfile(profile)
            
            // Check if there are no notifications, and prepopulate
            repository.clearAllNotifications()
            repository.prepopulateDefaultNotifications()

            // Prepopulate 3 realistic crop fields to make the dashboard look like the screenshot immediately!
            val df = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val dateStr = df.format(Date())
            
            repository.addCropField(
                CropField(
                    fieldName = "Maha Paddy Field",
                    cropType = "Paddy",
                    sizeHectares = 14.4,
                    sowingDate = dateStr,
                    soilMoisture = 28.7, // exactly as screenshot's "Water: 28.7%"
                    lastWateredTime = "7:30 AM"
                )
            )
            repository.addCropField(
                CropField(
                    fieldName = "Uva Tea Estate",
                    cropType = "Tea",
                    sizeHectares = 12.6,
                    sowingDate = dateStr,
                    soilMoisture = 65.2,
                    lastWateredTime = "Yesterday"
                )
            )
            repository.addCropField(
                CropField(
                    fieldName = "Kurunegala Grove",
                    cropType = "Coconut",
                    sizeHectares = 17.5,
                    sowingDate = dateStr,
                    soilMoisture = 44.5,
                    lastWateredTime = "2 days ago"
                )
            )
        }
    }

    fun addCustomCropField(name: String, type: String, size: Double) {
        viewModelScope.launch {
            val df = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val dateStr = df.format(Date())
            val field = CropField(
                fieldName = name,
                cropType = type,
                sizeHectares = size,
                sowingDate = dateStr,
                soilMoisture = 60.0,
                lastWateredTime = "Just now"
            )
            repository.addCropField(field)

            // Dynamic notify
            val formatTime = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
            repository.addNotification(
                NotificationItem(
                    titleEn = "New Field Registered",
                    messageEn = "Successfully added '$name' ($size Ha) of $type to your fields.",
                    titleSi = "නව බෝග ක්ෂේත්‍රයක් ලියාපදිංචි කෙරුණි",
                    messageSi = "'$name' ($size ஹெக) $type බෝගය සාර්ථකව ඔබගේ ලැයිස්තුවට එක් කරන ලදී.",
                    time = formatTime,
                    category = "fertilizer"
                )
            )
        }
    }

    fun waterField(fieldId: Int, fieldName: String, cropType: String) {
        viewModelScope.launch {
            val formatTime = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
            repository.updateFieldMoisture(fieldId, 95.0, formatTime)

            // Add real-time notification
            val notification = NotificationItem(
                titleEn = "Watering completed for $fieldName",
                messageEn = "Soil moisture level raised and stabilized at 95% for $cropType crop.",
                titleSi = "$fieldName සඳහා ජල සම්පාදනය නිමයි",
                messageSi = "පසෙහි තෙතමනය 95% දක්වා වැඩි කර ස්ථාවර කෙරුණි ($cropType බෝගය).",
                time = "Just now",
                category = "water"
            )
            repository.addNotification(notification)
        }
    }

    fun snoozeWatering(fieldName: String) {
        viewModelScope.launch {
            val formatTime = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
            val notification = NotificationItem(
                titleEn = "Watering Snoozed",
                messageEn = "Irrigation reminder for field '$fieldName' snoozed for 4 hours.",
                titleSi = "ජල සම්පාදනය පමා කරන ලදී",
                messageSi = "'$fieldName' ක්ෂේත්‍රයේ ජල සම්පාදන මතක් කිරීම පැය 4කට පමා කරන ලදී.",
                time = formatTime,
                category = "water"
            )
            repository.addNotification(notification)
        }
    }

    fun markAsRead(id: Int) {
        viewModelScope.launch {
            repository.markNotificationAsRead(id)
        }
    }

    fun clearNotifications() {
        viewModelScope.launch {
            repository.clearAllNotifications()
        }
    }

    fun deleteField(fieldId: Int) {
        viewModelScope.launch {
            repository.deleteField(fieldId)
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.clearFarmerProfile()
            repository.clearAllNotifications()
        }
    }

    // Language selector combining current state
    val activeLang: StateFlow<String> = farmerProfile
        .map { it?.preferredLanguage ?: _preRegLanguage.value }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "en")
}
