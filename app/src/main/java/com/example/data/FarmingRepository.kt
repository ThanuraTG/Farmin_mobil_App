package com.example.data

import kotlinx.coroutines.flow.Flow

class FarmingRepository(private val farmingDao: FarmingDao) {

    val farmerProfile: Flow<FarmerProfile?> = farmingDao.getFarmerProfile()
    val allFields: Flow<List<CropField>> = farmingDao.getAllFields()
    val allNotifications: Flow<List<NotificationItem>> = farmingDao.getAllNotifications()

    suspend fun saveFarmerProfile(profile: FarmerProfile) {
        farmingDao.insertFarmerProfile(profile)
    }

    suspend fun clearFarmerProfile() {
        farmingDao.deleteFarmerProfile()
    }

    suspend fun addCropField(field: CropField) {
        farmingDao.insertField(field)
    }

    suspend fun updateFieldMoisture(fieldId: Int, moisture: Double, lastWatered: String) {
        farmingDao.updateFieldMoisture(fieldId, moisture, lastWatered)
    }

    suspend fun deleteField(fieldId: Int) {
        farmingDao.deleteFieldById(fieldId)
    }

    suspend fun addNotification(notification: NotificationItem) {
        farmingDao.insertNotification(notification)
    }

    suspend fun markNotificationAsRead(id: Int) {
        farmingDao.markNotificationAsRead(id)
    }

    suspend fun clearAllNotifications() {
        farmingDao.clearAllNotifications()
    }

    suspend fun prepopulateDefaultNotifications() {
        val weather1 = NotificationItem(
            titleEn = "Heavy Rain Warning",
            messageEn = "Heavy rain expected (over 75mm) in North Central Province. Ensure proper field drainage to protect young crops.",
            titleSi = "තද වැසි අනතුරු ඇඟවීම",
            messageSi = "උතුරු මැද පළාතට මිලිමීටර් 75 ඉක්මවූ තද වැසි අපේක්ෂා කෙරේ. කුඩා බෝග ආරක්ෂා කර ගැනීම සඳහා ජලවහන පද්ධති සකස් කරන්න.",
            time = "10 mins ago",
            category = "weather"
        )
        val market1 = NotificationItem(
            titleEn = "Keeri Samba Prices Up!",
            messageEn = "Wholesale Keeri Samba paddy price rose to LKR 145/kg at Dambulla Dedicated Economic Center.",
            titleSi = "කීරි සම්බා මිල ඉහළට!",
            messageSi = "දඹුල්ල ආර්ථික මධ්‍යස්ථානයේ කීරි සම්බා වී කිලෝවක තොග මිල රුපියල් 145 දක්වා ඉහළ ගොස් ඇත.",
            time = "2 hours ago",
            category = "market"
        )
        val pest1 = NotificationItem(
            titleEn = "Rice Blast (Kola Kanda) Alert",
            messageEn = "Increasing cases of fungal leaf blast reported in Anuradhapura. Check paddy leaves for diamond-colored spots.",
            titleSi = "කොළ කන්ද රෝග ව්‍යාප්තිය",
            messageSi = "අනුරාධපුර ප්‍රදේශයේ කොළ කන්ද දිලීර රෝග වාර්තා වීම ඉහළ ගොස් ඇත. වී පත්‍රවල දියමන්ති හැඩැති ලප තිබේදැයි පරීක්ෂා කරන්න.",
            time = "1 day ago",
            category = "pest"
        )

        farmingDao.insertNotification(weather1)
        farmingDao.insertNotification(market1)
        farmingDao.insertNotification(pest1)
    }
}
