package com.example.ui.screens

object Translations {

    private val data = mapOf(
        "app_title" to Pair("Govi Saviya", "ගොවි සවිය"),
        "app_subtitle" to Pair("Smart Farming Assistant", "බුද්ධිමත් කෘෂිකාර්මික සහායකයා"),
        "digital_agri" to Pair("DIGITAL AGRICULTURE", "ඩිජිටල් කෘෂිකර්මය"),
        "solutions_practice" to Pair("Digital Farming Solutions in Practice", "ප්‍රායෝගික ඩිජිටල් ගොවිතැන් විසඳුම්"),
        "login_title" to Pair("Farmer Registration", "ගොවි ලියාපදිංචිය"),
        "login_subtitle" to Pair("Create your local profile to access offline advice, Sri Lankan market prices, and weather forecasts.", "දේශීය වෙළඳපොල මිල ගණන්, කාලගුණය සහ කෘෂි උපදෙස් ලබා ගැනීමට ගිණුමක් සාදා ගන්න."),
        "name" to Pair("Full Name", "සම්පූර්ණ නම"),
        "phone" to Pair("Phone Number", "දුරකථන අංකය"),
        "district" to Pair("Select District", "දිස්ත්‍රික්කය තෝරන්න"),
        "pref_lang" to Pair("Preferred Language", "කැමති භාෂාව"),
        "btn_register" to Pair("Get Started", "ආරම්භ කරන්න"),
        "registered_title" to Pair("Welcome, Govi Mahatha!", "සාදරයෙන් පිළිගනිමු!"),
        "my_fields" to Pair("My Fields", "මගේ වගාවන්"),
        "weather" to Pair("Weather Status", "කාලගුණ තොරතුරු"),
        "crop_dist" to Pair("Crop Distribution", "බෝග ව්‍යාප්තිය"),
        "schedule" to Pair("Schedule For The Day", "දෛනික සැලැස්ම"),
        "water" to Pair("Soil Water Level", "පසෙහි තෙතමනය"),
        "danger_level" to Pair("Low - Watering Recommended", "තෙතමනය අඩුයි - වතුර දමන්න"),
        "optimal_level" to Pair("Optimal Moisture Level", "සුදුසු තෙතමනය පවතී"),
        "btn_watering" to Pair("+ Watering", "+ ජලය සැපයුවා"),
        "btn_snooze" to Pair("+ Snooze", "+ පසුවට මක්ක කරන්න"),
        "harvest_advice" to Pair("Fertilizer & Crop Advice", "පොහොර සහ බෝග උපදෙස්"),
        "market" to Pair("Market Wholesale", "දඹුල්ල / කොළඹ තොග මිල"),
        "pests" to Pair("Pests & Diseases Lookup", "පළිබෝධ සහ රෝග හඳුනාගනිමු"),
        "notification" to Pair("Notifications", "දැනුම්දීම්"),
        "btn_add_field" to Pair("Register Field", "නව වගාවක් එක් කරන්න"),
        "field_name" to Pair("Field Name (e.g. Rice 1)", "කුඹුරේ/වත්තෙ නම (උදා: මාතර කුඹුර)"),
        "crop_type" to Pair("Crop Type", "බෝග වර්ගය"),
        "field_size" to Pair("Field Size (Hectares)", "බිම් ප්‍රමාණය (හෙකටෙයාර්)"),
        "tab_dashboard" to Pair("Fields", "වගාවන්"),
        "tab_schedule" to Pair("Schedule", "සැලැස්ම"),
        "tab_pests" to Pair("Pests", "පළිබෝධ"),
        "tab_prices" to Pair("Prices", "මිල ගණන්"),
        "tab_notifications" to Pair("Alerts", "දැනුම්දීම්"),
        "logout" to Pair("Unregister", "පැතිකඩ මකන්න"),
        "err_fields" to Pair("Please fill all details correctly.", "කරුණාකර සියලු විස්තර නිවැරදිව පුරවන්න."),
        "empty_notifs" to Pair("No incoming notifications for today.", "නව දැනුම්දීම් කිසිවක් නැත."),
        "empty_fields" to Pair("No active fields registered yet. Tap 'Register Field' to add.", "ලියාපදිංචි කල වගාවන් කිසිවක් නැත. නව එකක් එක් කරන්න."),
        "search_hint" to Pair("Search pests, treatments...", "රෝග හෝ ප්‍රතිකාර සොයන්න..."),
        "stage_dur" to Pair("Growth Stage Duration:", "වර්ධන කාලය:"),
        "fertilizer" to Pair("Fertilizer Advice:", "පොහොර උපදේශය:"),
        "stage" to Pair("Growth Stage:", "වර්තමාන වර්ධන පියවර:"),
        "advice" to Pair("Instructions:", "උපදෙස් සහ පියවර:")
    )

    fun getString(key: String, lang: String): String {
        val entry = data[key] ?: return key
        return if (lang == "si") entry.second else entry.first
    }
}
