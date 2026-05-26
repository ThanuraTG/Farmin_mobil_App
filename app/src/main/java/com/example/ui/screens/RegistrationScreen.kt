package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen(
    currentLanguage: String,
    onRegister: (name: String, phone: String, district: String, lang: String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var selectedLanguage by remember { mutableStateOf(currentLanguage) }
    var selectedDistrict by remember { mutableStateOf("Anuradhapura") }
    var isDropdownExpanded by remember { mutableStateOf(false) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    val districts = listOf(
        "Anuradhapura", "Polonnaruwa", "Nuwara Eliya", 
        "Badulla", "Jaffna", "Galle", "Colombo"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepForestDark)
            .safeDrawingPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // Logo Header Graphic in Vector Sprouted shapes
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Brush.linearGradient(listOf(VividEmerald, MossGreen))),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Security",
                    tint = Color.White,
                    modifier = Modifier.size(36.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Text Typography Headlines
            Text(
                text = Translations.getString("login_title", selectedLanguage),
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = Translations.getString("login_subtitle", selectedLanguage),
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                lineHeight = 20.sp,
                modifier = Modifier.padding(horizontal = 12.dp)
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Registration Fields Container Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = CardDarkBg),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    
                    // Farmer Name Input
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it; errorMsg = null },
                        label = { Text(Translations.getString("name", selectedLanguage), color = Color.White.copy(0.7f)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VividEmerald,
                            unfocusedBorderColor = Color.White.copy(0.3f),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = "User", tint = VividEmerald) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    // Phone Number Input (Requires numbers, basic security & mobile friendliness!)
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it; errorMsg = null },
                        label = { Text(Translations.getString("phone", selectedLanguage), color = Color.White.copy(0.7f)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VividEmerald,
                            unfocusedBorderColor = Color.White.copy(0.3f),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = "Phone", tint = VividEmerald) },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true
                    )

                    // District Selector Dropdown Box
                    Box(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = selectedDistrict,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text(Translations.getString("district", selectedLanguage), color = Color.White.copy(0.7f)) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = VividEmerald,
                                unfocusedBorderColor = Color.White.copy(0.3f),
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White
                            ),
                            leadingIcon = { Icon(Icons.Default.Business, contentDescription = "Location", tint = VividEmerald) },
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.ArrowDropDown,
                                    contentDescription = "Dropdown Trigger",
                                    tint = Color.White,
                                    modifier = Modifier.clickable { isDropdownExpanded = !isDropdownExpanded }
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                        DropdownMenu(
                            expanded = isDropdownExpanded,
                            onDismissRequest = { isDropdownExpanded = false },
                            modifier = Modifier
                                .fillMaxWidth(0.8f)
                                .background(CardDarkBgSecondary)
                        ) {
                            districts.forEach { district ->
                                DropdownMenuItem(
                                    text = { Text(district, color = Color.White) },
                                    onClick = {
                                        selectedDistrict = district
                                        isDropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    // Language Selection Segment Button Row
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = Translations.getString("pref_lang", selectedLanguage),
                            color = Color.White.copy(0.8f),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // English Option
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { selectedLanguage = "en" },
                                colors = CardDefaults.cardColors(
                                    containerColor = if (selectedLanguage == "en") VividEmerald else CardDarkBgSecondary
                                ),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "English",
                                    color = Color.White,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    textAlign = TextAlign.Center,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            // Sinhala Option
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { selectedLanguage = "si" },
                                colors = CardDefaults.cardColors(
                                    containerColor = if (selectedLanguage == "si") VividEmerald else CardDarkBgSecondary
                                ),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "සිංහල (Sinhala)",
                                    color = Color.White,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    textAlign = TextAlign.Center,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Error display
            errorMsg?.let { err ->
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = err,
                    color = HeatRed,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Action Proceed Button (Submits profile to database ViewModel)
            Button(
                onClick = {
                    if (name.isBlank() || phone.isBlank()) {
                        errorMsg = Translations.getString("err_fields", selectedLanguage)
                    } else {
                        onRegister(name, phone, selectedDistrict, selectedLanguage)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = Translations.getString("btn_register", selectedLanguage),
                    color = DeepForestDark,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
