package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface FarmingDao {
    // Farmer profile
    @Query("SELECT * FROM farmer_profile WHERE id = 1 LIMIT 1")
    fun getFarmerProfile(): Flow<FarmerProfile?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFarmerProfile(profile: FarmerProfile)

    @Query("DELETE FROM farmer_profile WHERE id = 1")
    suspend fun deleteFarmerProfile()

    // Crop fields
    @Query("SELECT * FROM crop_fields ORDER BY id DESC")
    fun getAllFields(): Flow<List<CropField>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertField(field: CropField)

    @Query("UPDATE crop_fields SET soilMoisture = :moisture, lastWateredTime = :lastWatered WHERE id = :fieldId")
    suspend fun updateFieldMoisture(fieldId: Int, moisture: Double, lastWatered: String)

    @Query("DELETE FROM crop_fields WHERE id = :fieldId")
    suspend fun deleteFieldById(fieldId: Int)

    // Notifications
    @Query("SELECT * FROM notifications ORDER BY id DESC")
    fun getAllNotifications(): Flow<List<NotificationItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotification(notification: NotificationItem)

    @Query("UPDATE notifications SET isRead = 1 WHERE id = :notificationId")
    suspend fun markNotificationAsRead(notificationId: Int)

    @Query("DELETE FROM notifications")
    suspend fun clearAllNotifications()
}
