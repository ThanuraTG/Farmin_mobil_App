package com.example.data

object AgronomyData {

    data class WeatherForecast(
        val temp: Int,
        val conditionEn: String,
        val conditionSi: String,
        val windSpeed: Int,
        val humidity: Int,
        val hourlyTemps: List<Int>
    )

    // District-wise Sri Lankan crop weather configurations
    val districtWeather = mapOf(
        "Anuradhapura" to WeatherForecast(32, "Sunny & Warm", "පෑයූ උණුසුම් කාලගුණය", 14, 62, listOf(28, 30, 32, 33, 33, 31, 29)),
        "Polonnaruwa" to WeatherForecast(31, "Mostly Sunny", "ප්‍රධාන වශයෙන් අව්ව සහිතයි", 12, 65, listOf(27, 29, 31, 32, 32, 30, 28)),
        "Nuwara Eliya" to WeatherForecast(17, "Cloudy & Rainy", "වලාකුළු සහ වැසි සහිත", 18, 88, listOf(14, 15, 17, 18, 17, 16, 15)),
        "Badulla" to WeatherForecast(26, "Partly Cloudy", "මදක් වලාකුළු සහිත", 10, 75, listOf(22, 24, 26, 27, 27, 25, 23)),
        "Jaffna" to WeatherForecast(34, "Hot & Sunny", "අධික උණුසුම් කාලගුණය", 15, 58, listOf(30, 32, 34, 35, 34, 32, 31)),
        "Galle" to WeatherForecast(29, "Coastal Breeze", "මුහුදු සුළං සහිත කාලගුණය", 16, 78, listOf(26, 28, 29, 30, 29, 28, 27)),
        "Colombo" to WeatherForecast(30, "Passing Showers", "වැසි වාර කිහිපයක්", 13, 80, listOf(27, 29, 30, 30, 29, 29, 28))
    )

    // Highly authentic Sri Lankan market prices (Wholesale Dambulla/Colombo)
    data class MarketPrice(
        val cropNameEn: String,
        val cropNameSi: String,
        val priceRangeLkr: String,
        val trend: String, // "UP", "DOWN", "STABLE"
        val market: String
    )

    val marketPrices = listOf(
        MarketPrice("Keeri Samba Paddy", "කීරි සම්බා වී", "140 - 148", "UP", "Dambulla Market"),
        MarketPrice("Samba Paddy", "සම්බා වී", "125 - 132", "STABLE", "Dambulla Market"),
        MarketPrice("Nadu Paddy", "නාඩු වී", "105 - 110", "DOWN", "Dambulla Market"),
        MarketPrice("Coconut (Large)", "පොල් (ලොකු)", "110 - 120 / Unit", "UP", "Colombo Wholesale"),
        MarketPrice("Carrot", "කැරට්", "220 - 250", "UP", "Dambulla Market"),
        MarketPrice("Potato (N'Eliya)", "අර්තාපල් (නුවරඑළිය)", "280 - 310", "STABLE", "Colombo Wholesale"),
        MarketPrice("Green Chili", "අමු මිරිස්", "450 - 520", "DOWN", "Dambulla Market"),
        MarketPrice("Red Onion (Local)", "රතු ළූණු (දේශීය)", "320 - 360", "STABLE", "Colombo Wholesale"),
        MarketPrice("Tomato", "තක්කාලි", "180 - 220", "UP", "Dambulla Market"),
        MarketPrice("Leeks", "ලීක්ස්", "190 - 230", "DOWN", "Dambulla Market")
    )

    // Pest or Disease information
    data class PestDisease(
        val nameEn: String,
        val nameSi: String,
        val cropTargetEn: String,
        val cropTargetSi: String,
        val symptomsEn: String,
        val symptomsSi: String,
        val remedyEn: String,
        val remedySi: String
    )

    val pestsAndDiseases = listOf(
        PestDisease(
            nameEn = "Rice Blast (Fungal)",
            nameSi = "කොළ කන්ද රෝගය (දිලීර)",
            cropTargetEn = "Paddy",
            cropTargetSi = "වී වගාව",
            symptomsEn = "Diamond-shaped spots with gray centers on leaves, rotting of nodes and collars, and empty grain heads.",
            symptomsSi = "පත්‍ර මත මැද අළු පැහැති දියමන්ති හැඩැති ලප ඇතිවීම, කරල් සහ පුරුක් කුණුවී සුදු කරල් ඇතිවීම.",
            remedyEn = "Use resistant seed varieties, avoid excessive nitrogen/urea fertilizer, apply organic neem extract spray, or use recommended fungicide (e.g. Tricyclazole) in early stages.",
            remedySi = "ප්‍රතිරෝධී බීජ වර්ග භාවිතය, නයිට්‍රජන්/යුරියා පොහොර අධිකව යෙදීමෙන් වැළකීම, කොහොඹ සාරය ඉසීම හෝ රෝගය උත්සන්න වීමට පෙර දිලීර නාශකයක් යෙදීම."
        ),
        PestDisease(
            nameEn = "Paddy Bug (Gayaneya)",
            nameSi = "ගොයම් මැස්සා (ගැයනෙයා)",
            cropTargetEn = "Paddy",
            cropTargetSi = "වී වගාව",
            symptomsEn = "Sucking of milky sap from young grains causing empty, white chaffy grains with black spots.",
            symptomsSi = "ළපටි කරල්වල කිරි උරා බීම නිසා කරල් සුදු වී බොල් වීම සහ එම බීජ මත කළු පැහැති ලප ඇතිවීම.",
            remedyEn = "Flood the fields to drown nymphs, hand-netting, or hang rotten meat baits to attract and trap pests organically. Clear weeds early.",
            remedySi = "කුඹුරට ජලය බැඳීම, දැල් භාවිතයෙන් ඇල්ලීම හෝ කරවල වැනි නරක් වූ මස් වර්ග ඇම ලෙස භාවිත කර උගුල් ඇටවීම. වල් පැලෑටි පිරිසිදු කිරීම."
        ),
        PestDisease(
            nameEn = "Tea Tortrix (Caterpillar)",
            nameSi = "තේ කොළ හකුලන දළඹුවා",
            cropTargetEn = "Tea",
            cropTargetSi = "තේ වගාව",
            symptomsEn = "Spinning of silk threads to web leaves together, feeding inside the folded leaves.",
            symptomsSi = "පත්‍ර එකිනෙක එක් කර නූල් සදා ඒ තුල සිටිමින් තේ දළු ආහාරයට ගැනීම.",
            remedyEn = "Manual collection and destruction of webbed nests, spray bio-pesticide containing Bacillus thuringiensis, and support natural predator wasps.",
            remedySi = "හකුලා ඇති කොළ අතින් කඩා විනාශ කිරීම, Bacillus thuringiensis අඩංගු ජෛව පළිබෝධනාශක ඉසීම සහ විලෝපිකයන් සංරක්ෂණය කිරීම."
        ),
        PestDisease(
            nameEn = "Coconut Black Beetle",
            nameSi = "පොල් කළු කුරුමිණියා",
            cropTargetEn = "Coconut",
            cropTargetSi = "පොල් වගාව",
            symptomsEn = "Boring into the central heart leaves of young palms, creating V-shaped cuts on leaves when they unfold.",
            symptomsSi = "පොල් පැලවල ගොබයට විද ආහාරයට ගැනීම නිසා කොළ හැරෙන විට ඉංග්‍රීසි V හැඩැති කැපුම් දැකිය හැක.",
            remedyEn = "Maintain clean breeding grounds (compost pits), extract beetles with an iron hook, and apply sand and salt mixture or Neem cake in leaf axils.",
            remedySi = "පොල් වත්ත පිරිසිදුව තබා ගැනීම, යකඩ කූරක් භාවිතයෙන් කුරුමිණියන් ඇද විනාශ කිරීම, ගොබයට වැලි සහ කුඩු ලුණු මිශ්‍රණයක් හෝ කොහොඹ පිண்ணாක් යෙදීම."
        ),
        PestDisease(
            nameEn = "Late Blight (Fungal)",
            nameSi = "පසු අංගමාරය (දිලීර)",
            cropTargetEn = "Potato / Tomato",
            cropTargetSi = "අර්තාපල් / තක්කාලි",
            symptomsEn = "Dark green, water-soaked spots on leaves expanding rapidly with white mold underneath under moist conditions.",
            symptomsSi = "පත්‍ර මත තද කොළ පැහැති ජලය බේරෙන ලප ඇතිවී වේගයෙන් ව්‍යාප්ත වීම සහ තෙත් සහිත කාලගුණයේදී සුදු පුස් ඇතිවීම.",
            remedyEn = "Plant certified disease-free seed tubers, ensure wide spacing for breeze, avoid overhead watering, spray metalaxyl copper mix.",
            remedySi = "නිරෝගී බීජ භාවිතය, පඳුරු අතර වාතාශ්‍රය ලැබීමට ඉඩ තැබීම, පත්‍ර මතට ජලය වැටෙන ලෙස ජල සම්පාදනය වැළකීම, සුදුසු දිලීර නාශක යෙදීම."
        )
    )

    // Dynamic fertilizer and general crop schedule guides for Sri Lankan farmers
    data class CropScheduleAdvice(
        val cropNameEn: String,
        val cropNameSi: String,
        val durationWeeks: Int,
        val stageAdvices: List<StageAdvice>
    )

    data class StageAdvice(
        val stageEn: String,
        val stageSi: String,
        val daysRange: String,
        val adviceEn: String,
        val adviceSi: String,
        val fertilizerRequiredEn: String,
        val fertilizerRequiredSi: String
    )

    val cropSchedules = listOf(
        CropScheduleAdvice(
            cropNameEn = "Paddy",
            cropNameSi = "වී (ගොයම්)",
            durationWeeks = 14,
            stageAdvices = listOf(
                StageAdvice(
                    stageEn = "Land Preparation & Sowing",
                    stageSi = "බිම් සකස් කිරීම සහ වැපිරීම",
                    daysRange = "Days 0 - 5",
                    adviceEn = "Apply base fertilizer, level soil thoroughly, ensure weed prevention before sowing certified seeds.",
                    adviceSi = "මුලික පොහොර යොදන්න, පස හොඳින් සකස් කර මට්ටම් කරන්න, වපුරන්නට පෙර වල් නාශක යොදන්න.",
                    fertilizerRequiredEn = "Base Mixture (V-fertilizer)",
                    fertilizerRequiredSi = "මූලික පොහොර මිශ්‍රණය (V බන්ධනය)"
                ),
                StageAdvice(
                    stageEn = "First Top Dressing (Tillering)",
                    stageSi = "පළමු ඉහළ ඇඳුම (පඳුරු ඇදීම)",
                    daysRange = "Days 14 - 21",
                    adviceEn = "Apply Urea for leafy growth. Maintain slight water level (2-3cm) in the field.",
                    adviceSi = "කොළ වර්ධනය ඉහළ නැංවීමට යුරියා යොදන්න. කුඹුරේ සුළු ජල මට්ටමක් (සෙ.මී. 2-3) පවත්වා ගන්න.",
                    fertilizerRequiredEn = "Urea Fertilizer",
                    fertilizerRequiredSi = "යුරියා පොහොර"
                ),
                StageAdvice(
                    stageEn = "Second Top Dressing (Panicle Initiation)",
                    stageSi = "දෙවන ඉහළ ඇඳුම (කරල් බඳින අවස්ථාව)",
                    daysRange = "Days 45 - 50",
                    adviceEn = "Apply Muriate of Potash to promote healthy grain filling. Check leaves for any pest attacks.",
                    adviceSi = "කරල් හොඳින් පිරීම සඳහා මියුරියේට් ඔෆ් පොටෑෂ් යොදන්න. පලිබෝධ හානි ඇත්දැයි කොළ පරීක්ෂා කරන්න.",
                    fertilizerRequiredEn = "Potash (MOP) + Urea",
                    fertilizerRequiredSi = "පොටෑෂ් සහ යුරියා මිශ්‍රණය"
                ),
                StageAdvice(
                    stageEn = "Harvesting Prep",
                    stageSi = "අස්වනු නෙලීමට සූදානම",
                    daysRange = "Days 90 - 105",
                    adviceEn = "Drain fields completely 10 days before harvesting to encourage uniform drying of grain.",
                    adviceSi = "අස්වැන්න නෙලීමට දින 10කට පෙර කුඹුරේ ජලය සම්පූර්ණයෙන් සිඳෙන්න හරින්න (කිරි වැදීම අවසන් වූ පසු).",
                    fertilizerRequiredEn = "None (Water drainage required)",
                    fertilizerRequiredSi = "පොහොර අවශ්‍ය නොවේ (ජලය සිඳවන්න)"
                )
            )
        ),
        CropScheduleAdvice(
            cropNameEn = "Tea",
            cropNameSi = "තේ වගාව",
            durationWeeks = 52, // perennial, continuous cycle
            stageAdvices = listOf(
                StageAdvice(
                    stageEn = "Post Pruning",
                    stageSi = "කැපීමෙන් පසු වර්ධනය",
                    daysRange = "Months 0 - 3",
                    adviceEn = "Apply rich nitrogen mix to stimulate active foliage production. Keep the soil mulched to prevent evaporation.",
                    adviceSi = "නව දළු ලා වැඩීමට නයිට්‍රජන් අධික පොහොර යොදන්න. පසෙහි තෙතමනය රැක ගැනීමට වසුන් යොදන්න.",
                    fertilizerRequiredEn = "High Nitrogen T65 Mix",
                    fertilizerRequiredSi = "T65 නයිට්‍රජන් පොහොර මිශ්‍රණය"
                ),
                StageAdvice(
                    stageEn = "Peak Plucking Cycle",
                    stageSi = "දළු නෙලන කාලය",
                    daysRange = "Continuous (Every 7-10 days)",
                    adviceEn = "Pluck two leaves and a bud regularly to stimulate fresh shoots. Apply potash mixture after plucking rounds.",
                    adviceSi = "දළු ලෑම වැඩි කිරීමට පත්‍ර දෙකක් සහ කොහොල්ලෑවක් නිවැරදිව නෙලන්න. වරින් වර නිර්දේශිත පොහොර යොදන්න.",
                    fertilizerRequiredEn = "Tea Upkeep Mixture (U815)",
                    fertilizerRequiredSi = "යූ 815 තේ නඩත්තු පොහොර මිශ්‍රණය"
                )
            )
        ),
        CropScheduleAdvice(
            cropNameEn = "Coconut",
            cropNameSi = "පොල් වගාව",
            durationWeeks = 104, // long term
            stageAdvices = listOf(
                StageAdvice(
                    stageEn = "Seedling Upkeep",
                    stageSi = "පැළ පොල් නඩත්තුව",
                    daysRange = "Months 1 - 12",
                    adviceEn = "Water thoroughly twice a week during dry months. Protect young crown from beetles and termites.",
                    adviceSi = "වියළි කාලගුණයේදී සතියකට දෙවරක් ජලය දමන්න. කිණිති කුරුමිණි සහ වේයන්ගෙන් පැළය බේරාගන්න.",
                    fertilizerRequiredEn = "Young Palm Fertilizer (YPM)",
                    fertilizerRequiredSi = "ළපටි පැළ සඳහා YPM පොහොර මිශ්‍රණය"
                ),
                StageAdvice(
                    stageEn = "Adult Palm Yielding",
                    stageSi = "පොල් අස්වැන්න ලබා ගැනීම",
                    daysRange = "Yearly upkeep",
                    adviceEn = "Create a reservoir ring around trunks (1.5m radius), apply organic manure and potash yearly. Keep husk pile around root for moisture.",
                    adviceSi = "කඳ වටා මීටර් 1.5ක් දුරින් පොහොර වළල්ල කපා කාබනික පොහොර හා පොටෑෂ් වසරකට වරක් දමන්න. පොල් ලෙලි අතුරන්න.",
                    fertilizerRequiredEn = "Adult Palm Mixture (APM) + Manure",
                    fertilizerRequiredSi = "APM වැඩිහිටි පොල් පොහොර + කොම්පෝස්ට්"
                )
            )
        )
    )
}
