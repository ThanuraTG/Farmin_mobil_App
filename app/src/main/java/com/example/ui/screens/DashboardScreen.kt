package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import com.example.ui.FarmingViewModel
import com.example.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: FarmingViewModel,
    profile: FarmerProfile,
    fields: List<CropField>,
    notifications: List<NotificationItem>,
    activeLang: String,
    onLogout: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    var showAddFieldDialog by remember { mutableStateOf(false) }

    val unreadCount = notifications.count { !it.isRead }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(VividEmerald),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🌱", fontSize = 16.sp)
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = Translations.getString("app_title", activeLang),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                            Text(
                                text = "${profile.name} • ${profile.district}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color.White.copy(alpha = 0.6f)
                                )
                            )
                        }
                    }
                },
                actions = {
                    // Language Switch Icon Button
                    IconButton(
                        onClick = {
                            viewModel.setPreRegLanguage(if (activeLang == "en") "si" else "en")
                        }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(end = 4.dp)
                        ) {
                            Icon(Icons.Default.Translate, contentDescription = "Language", tint = Color.White)
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = if (activeLang == "en") "සිං" else "EN",
                                fontSize = 11.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    // Logout / Unregister Profile
                    IconButton(onClick = onLogout) {
                        Icon(Icons.Default.Logout, contentDescription = "Log out", tint = Color.White.copy(alpha = 0.8f))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DeepForestDark
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = DeepForestDark,
                tonalElevation = 8.dp
            ) {
                listOf(
                    Triple(0, Translations.getString("tab_dashboard", activeLang), Icons.Default.Landscape),
                    Triple(1, Translations.getString("tab_schedule", activeLang), Icons.Default.DateRange),
                    Triple(2, Translations.getString("tab_pests", activeLang), Icons.Default.BugReport),
                    Triple(3, Translations.getString("tab_prices", activeLang), Icons.Default.MonetizationOn),
                    Triple(4, Translations.getString("tab_notifications", activeLang), Icons.Default.Notifications)
                ).forEach { (index, title, icon) ->
                    val isSelected = selectedTab == index
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { selectedTab = index },
                        icon = {
                            BadgedBox(
                                badge = {
                                    if (index == 4 && unreadCount > 0) {
                                        Badge(containerColor = HeatRed) {
                                            Text(unreadCount.toString(), color = Color.White)
                                        }
                                    }
                                }
                            ) {
                                Icon(icon, contentDescription = title)
                            }
                        },
                        label = { Text(title, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = VividEmerald,
                            unselectedIconColor = Color.White.copy(alpha = 0.5f),
                            selectedTextColor = VividEmerald,
                            unselectedTextColor = Color.White.copy(alpha = 0.5f),
                            indicatorColor = Color.White.copy(alpha = 0.12f)
                        )
                    )
                }
            }
        },
        floatingActionButton = {
            if (selectedTab == 0) {
                FloatingActionButton(
                    onClick = { showAddFieldDialog = true },
                    containerColor = Color.White,
                    contentColor = DeepForestDark,
                    elevation = FloatingActionButtonDefaults.elevation(6.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Crop Field")
                }
            }
        },
        containerColor = DeepForestDark
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(DeepForestDark)
        ) {
            when (selectedTab) {
                0 -> MyFieldsTab(viewModel, profile, fields, activeLang)
                1 -> ScheduleTab(fields, activeLang)
                2 -> PestsTab(activeLang)
                3 -> PricesTab(activeLang)
                4 -> NotificationsTab(viewModel, notifications, activeLang)
            }

            // ADD FIELD DIALOG
            if (showAddFieldDialog) {
                AddFieldDialog(
                    activeLang = activeLang,
                    onDismiss = { showAddFieldDialog = false },
                    onConfirm = { name, type, size ->
                        viewModel.addCustomCropField(name, type, size)
                        showAddFieldDialog = false
                    }
                )
            }
        }
    }
}

// ---------------------- TAB 1: MY FIELDS ----------------------
@Composable
fun MyFieldsTab(
    viewModel: FarmingViewModel,
    profile: FarmerProfile,
    fields: List<CropField>,
    activeLang: String
) {
    val scrollState = rememberScrollState()
    
    // Retrieve localized weather forecast for district
    val weather = AgronomyData.districtWeather[profile.district] ?: AgronomyData.districtWeather["Anuradhapura"]!!

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        
        // --- WEATHER WIDGET (Matching Middle Screenshot) ---
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = CardDarkBg),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.WbSunny,
                            contentDescription = "Weather",
                            tint = HeatYellow,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = Translations.getString("weather", activeLang),
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = Color.White
                        )
                    }

                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.12f))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = if (activeLang == "si") weather.conditionSi else weather.conditionEn,
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.9f),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "${weather.temp}⁰c",
                        fontSize = 44.sp,
                        fontWeight = FontWeight.Light,
                        color = Color.White
                    )

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "💨  Wind: ${weather.windSpeed} km/h",
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            text = "💧 Humidity: ${weather.humidity}%",
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }

                // Colored heat progression bar (from components.kt)
                WeatherProgressHeatbar()
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- WATER MOISTURE & CONTROL WIDGET (Matching Middle Screenshot) ---
        val focusedField = fields.firstOrNull() // focuses on first field as default
        if (focusedField != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = CardDarkBg),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.WaterDrop,
                                contentDescription = "Water level",
                                tint = BlueWater,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "${Translations.getString("water", activeLang)} (${focusedField.fieldName})",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = Color.White
                            )
                        }

                        Text(
                            text = if (focusedField.soilMoisture < 45.0) 
                                Translations.getString("danger_level", activeLang) 
                            else 
                                Translations.getString("optimal_level", activeLang),
                            fontSize = 11.sp,
                            color = if (focusedField.soilMoisture < 45.0) HeatRed else HeatGreen,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Interactive Soil Moisture Value
                        Text(
                            text = String.format("%.1f%%", focusedField.soilMoisture),
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(end = 16.dp)
                        )

                        // Sparkline Canvas graph matching screenshot!
                        WaterSparkline(
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Action controls (+ Watering or + Snooze) exactly like screenshot
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { 
                                viewModel.waterField(focusedField.id, focusedField.fieldName, focusedField.cropType) 
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = CardDarkBgSecondary),
                            shape = CircleShape
                        ) {
                            Text(
                                text = Translations.getString("btn_watering", activeLang),
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }

                        Button(
                            onClick = { 
                                viewModel.snoozeWatering(focusedField.fieldName) 
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = CardDarkBgSecondary),
                            shape = CircleShape
                        ) {
                            Text(
                                text = Translations.getString("btn_snooze", activeLang),
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- CROP FIELDS GRID/LIST ---
        Text(
            text = Translations.getString("my_fields", activeLang),
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color.White,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        if (fields.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = Translations.getString("empty_fields", activeLang),
                    color = Color.White.copy(alpha = 0.5f),
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp
                )
            }
        } else {
            fields.forEach { field ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp),
                    colors = CardDefaults.cardColors(containerColor = CardDarkBg),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Local Crop Icon indicator
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(CardDarkBgSecondary),
                                contentAlignment = Alignment.Center
                            ) {
                                val icon = when (field.cropType) {
                                    "Paddy" -> "🌾"
                                    "Tea" -> "🍃"
                                    "Coconut" -> "🥥"
                                    "Potato" -> "🥔"
                                    "Cinnamon" -> "🪵"
                                    else -> "🌱"
                                }
                                Text(icon, fontSize = 22.sp)
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {
                                Text(
                                    text = field.fieldName,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 15.sp
                                )
                                Text(
                                    text = "${field.cropType} • ${field.sizeHectares} Hectares",
                                    fontSize = 12.sp,
                                    color = Color.White.copy(alpha = 0.6f)
                                )
                            }
                        }

                        IconButton(onClick = { viewModel.deleteField(field.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete Field", tint = HeatRed.copy(0.7f))
                        }
                    }
                }
            }
        }
    }
}

// ---------------------- TAB 2: SCHEDULE & GAUGE ----------------------
@Composable
fun ScheduleTab(
    fields: List<CropField>,
    activeLang: String
) {
    val scrollState = rememberScrollState()
    val totalHectares = fields.sumOf { it.sizeHectares }
    
    // Static lists for schedule items (highly realistic organic agriculture guidelines)
    val todayTasks = listOf(
        Pair("Water Paddy fields (Early morning)", true),
        Pair("Apply Organic compost fertilizer to Coconut bases", false),
        Pair("Examine Potato crop leaves for late blight wet spots", false),
        Pair("Check wholesale vegetable prices before selling", false)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        
        // Header card matching "Schedule For The Day" third screenshot
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = CardDarkBg),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = Translations.getString("schedule", activeLang),
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        color = Color.White
                    )
                    
                    Text(
                        text = "21 August 2025",
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.6f),
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Crop distribution speedometer arc gauge (from components.kt)
                CropAllocationGauge(totalHectares = totalHectares)

                Spacer(modifier = Modifier.height(12.dp))

                // Distribution split list (exactly matching the third screenshot's layout details)
                Text(
                    text = Translations.getString("crop_dist", activeLang),
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                fields.forEach { field ->
                    val percentage = if (totalHectares > 0) (field.sizeHectares / totalHectares) * 100 else 0.0
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when (field.cropType) {
                                            "Paddy" -> HeatGreen
                                            "Tea" -> SageGreen
                                            "Coconut" -> HeatYellow
                                            else -> VividEmerald
                                        }
                                    )
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(field.fieldName, fontSize = 12.sp, color = Color.White.copy(0.9f))
                        }
                        Row {
                            Text(
                                text = String.format("%.1f%%", percentage),
                                fontSize = 12.sp,
                                color = Color.White.copy(0.6f),
                                modifier = Modifier.padding(end = 12.dp)
                            )
                            Text(
                                text = "${field.sizeHectares} Ha",
                                fontSize = 12.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Daily Checklist
        Text(
            text = "Tasks Board",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color.White,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        todayTasks.forEach { (task, isDone) ->
            var checkedState by remember { mutableStateOf(isDone) }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                colors = CardDefaults.cardColors(containerColor = CardDarkBg),
                shape = RoundedCornerShape(10.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = checkedState,
                        onCheckedChange = { checkedState = it },
                        colors = CheckboxDefaults.colors(checkedColor = VividEmerald, uncheckedColor = Color.White.copy(0.5f))
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = task,
                        color = if (checkedState) Color.White.copy(alpha = 0.5f) else Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ADVISORY SERVICES: CROP SCHEDULE ADVICE
        Text(
            text = Translations.getString("harvest_advice", activeLang),
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color.White,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        AgronomyData.cropSchedules.forEach { cycle ->
            val cropText = if (activeLang == "si") cycle.cropNameSi else cycle.cropNameEn
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                colors = CardDefaults.cardColors(containerColor = CardDarkBg),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("🌾", fontSize = 20.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = cropText,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    cycle.stageAdvices.forEach { stage ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp, bottom = 4.dp)
                        ) {
                            Text(
                                text = "📅 ${stage.daysRange} • ${if (activeLang == "si") stage.stageSi else stage.stageEn}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = VividEmerald
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${Translations.getString("fertilizer", activeLang)} ${if (activeLang == "si") stage.fertilizerRequiredSi else stage.fertilizerRequiredEn}",
                                fontSize = 12.sp,
                                color = HeatYellow,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = if (activeLang == "si") stage.adviceSi else stage.adviceEn,
                                fontSize = 11.sp,
                                color = Color.White.copy(alpha = 0.8f),
                                lineHeight = 16.sp,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                            Divider(color = Color.White.copy(0.08f), modifier = Modifier.padding(top = 10.dp))
                        }
                    }
                }
            }
        }
    }
}

// ---------------------- TAB 3: PESTS SEARCH & DETAILS ----------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PestsTab(activeLang: String) {
    var searchQuery by remember { mutableStateOf("") }
    
    val filteredPests = remember(searchQuery) {
        if (searchQuery.isBlank()) {
            AgronomyData.pestsAndDiseases
        } else {
            AgronomyData.pestsAndDiseases.filter {
                it.nameEn.contains(searchQuery, ignoreCase = true) ||
                it.nameSi.contains(searchQuery, ignoreCase = true) ||
                it.cropTargetEn.contains(searchQuery, ignoreCase = true) ||
                it.cropTargetSi.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = Translations.getString("pests", activeLang),
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color.White,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Search Bar (Low internet usage, client-side, super responsive!)
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text(Translations.getString("search_hint", activeLang), color = Color.White.copy(0.5f)) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = VividEmerald,
                unfocusedBorderColor = Color.White.copy(0.2f),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = VividEmerald) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(filteredPests) { pest ->
                var expanded by remember { mutableStateOf(false) }

                Card(
                    modifier = Modifier.fillMaxWidth().clickable { expanded = !expanded },
                    colors = CardDefaults.cardColors(containerColor = CardDarkBg),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (activeLang == "si") pest.nameSi else pest.nameEn,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = Color.White
                                )
                                Text(
                                    text = "${if (activeLang == "si") pest.cropTargetSi else pest.cropTargetEn} pest",
                                    fontSize = 12.sp,
                                    color = VividEmerald,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            
                            Icon(
                                imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = "Expand info",
                                tint = Color.White
                            )
                        }

                        if (expanded) {
                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "Symptom Diagnosis:",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = HeatYellow
                            )
                            Text(
                                text = if (activeLang == "si") pest.symptomsSi else pest.symptomsEn,
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.8f),
                                lineHeight = 18.sp,
                                modifier = Modifier.padding(bottom = 10.dp, top = 2.dp)
                            )

                            Text(
                                text = "Remedy Treatment:",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = HeatGreen
                            )
                            Text(
                                text = if (activeLang == "si") pest.remedySi else pest.remedyEn,
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.8f),
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

// ---------------------- TAB 4: WHOLESALE MARKET PRICES ----------------------
@Composable
fun PricesTab(activeLang: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = Translations.getString("market", activeLang),
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color.White,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(AgronomyData.marketPrices) { price ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = CardDarkBg),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = if (activeLang == "si") price.cropNameSi else price.cropNameEn,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = Color.White
                            )
                            Text(
                                text = price.market,
                                fontSize = 11.sp,
                                color = Color.White.copy(alpha = 0.6f)
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "LKR ${price.priceRangeLkr}",
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(end = 12.dp)
                            )

                            // Trend badge icon (+/-)
                            when (price.trend) {
                                "UP" -> {
                                    Box(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .clip(CircleShape)
                                            .background(HeatGreen.copy(0.2f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(Icons.Default.ArrowUpward, contentDescription = "UP", tint = HeatGreen, modifier = Modifier.size(14.dp))
                                    }
                                }
                                "DOWN" -> {
                                    Box(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .clip(CircleShape)
                                            .background(HeatRed.copy(0.2f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(Icons.Default.ArrowDownward, contentDescription = "DOWN", tint = HeatRed, modifier = Modifier.size(14.dp))
                                    }
                                }
                                else -> {
                                    Box(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .clip(CircleShape)
                                            .background(Color.White.copy(0.1f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(Icons.Default.Remove, contentDescription = "STABLE", tint = Color.LightGray, modifier = Modifier.size(14.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ---------------------- TAB 5: OFFLINE NOTIFICATIONS CENTER ----------------------
@Composable
fun NotificationsTab(
    viewModel: FarmingViewModel,
    notifications: List<NotificationItem>,
    activeLang: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = Translations.getString("notification", activeLang),
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.White
            )

            // Clear All Button
            Text(
                text = "Clear All",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = HeatRed,
                modifier = Modifier
                    .clickable { viewModel.clearNotifications() }
                    .padding(4.dp)
            )
        }

        if (notifications.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = Translations.getString("empty_notifs", activeLang),
                    color = Color.White.copy(alpha = 0.5f),
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp
                )
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(notifications) { item ->
                    val isUnread = !item.isRead
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { if (isUnread) viewModel.markAsRead(item.id) },
                        colors = CardDefaults.cardColors(
                            containerColor = if (isUnread) CardDarkBgSecondary else CardDarkBg
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Category Icon Indicator
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when (item.category) {
                                            "weather" -> HeatYellow.copy(0.2f)
                                            "market" -> HeatGreen.copy(0.2f)
                                            "pest" -> HeatRed.copy(0.2f)
                                            else -> BlueWater.copy(0.2f)
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                val glyph = when (item.category) {
                                    "weather" -> "⚡"
                                    "market" -> "💵"
                                    "pest" -> "🐛"
                                    else -> "💧"
                                }
                                Text(glyph, fontSize = 16.sp)
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (activeLang == "si") item.titleSi else item.titleEn,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = Color.White,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isUnread) {
                                        Box(
                                            modifier = Modifier
                                                .size(8.dp)
                                                .clip(CircleShape)
                                                .background(VividEmerald)
                                        )
                                    }
                                }
                                Text(
                                    text = if (activeLang == "si") item.messageSi else item.messageEn,
                                    fontSize = 12.sp,
                                    color = Color.White.copy(alpha = 0.75f),
                                    lineHeight = 16.sp,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                                Text(
                                    text = item.time,
                                    fontSize = 9.sp,
                                    color = Color.White.copy(alpha = 0.5f),
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// ---------------------- HELPER: ADD FIELD DIALOG ----------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddFieldDialog(
    activeLang: String,
    onDismiss: () -> Unit,
    onConfirm: (name: String, type: String, hectares: Double) -> Unit
) {
    var fieldName by remember { mutableStateOf("") }
    var selectedCrop by remember { mutableStateOf("Paddy") }
    var scaleHectares by remember { mutableStateOf("") }
    var isDropExpanded by remember { mutableStateOf(false) }

    val cropOptions = listOf("Paddy", "Tea", "Coconut", "Cinnamon", "Potato")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = Translations.getString("btn_add_field", activeLang),
                fontWeight = FontWeight.Bold,
                color = Color.White,
                fontSize = 18.sp
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Field Name Input
                OutlinedTextField(
                    value = fieldName,
                    onValueChange = { fieldName = it },
                    label = { Text(Translations.getString("field_name", activeLang), color = Color.White.copy(0.7f)) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = VividEmerald,
                        unfocusedBorderColor = Color.White.copy(0.2f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                // Crop Type Dropdown
                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = selectedCrop,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text(Translations.getString("crop_type", activeLang), color = Color.White.copy(0.7f)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VividEmerald,
                            unfocusedBorderColor = Color.White.copy(0.2f),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.Default.ArrowDropDown,
                                contentDescription = "Dropdown Trigger",
                                tint = Color.White,
                                modifier = Modifier.clickable { isDropExpanded = !isDropExpanded }
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                    DropdownMenu(
                        expanded = isDropExpanded,
                        onDismissRequest = { isDropExpanded = false },
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(CardDarkBgSecondary)
                    ) {
                        cropOptions.forEach { crop ->
                            DropdownMenuItem(
                                text = { Text(crop, color = Color.White) },
                                onClick = {
                                    selectedCrop = crop
                                    isDropExpanded = false
                                }
                            )
                        }
                    }
                }

                // Field Size Input
                OutlinedTextField(
                    value = scaleHectares,
                    onValueChange = { scaleHectares = it },
                    label = { Text(Translations.getString("field_size", activeLang), color = Color.White.copy(0.7f)) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = VividEmerald,
                        unfocusedBorderColor = Color.White.copy(0.2f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val scale = scaleHectares.toDoubleOrNull() ?: 1.0
                    onConfirm(fieldName, selectedCrop, scale)
                },
                colors = ButtonDefaults.buttonColors(containerColor = VividEmerald)
            ) {
                Text("Confirm", color = Color.White, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = Color.White.copy(0.7f))
            }
        },
        containerColor = CardDarkBg,
        shape = RoundedCornerShape(16.dp)
    )
}
