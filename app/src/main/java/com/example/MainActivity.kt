package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.FarmingViewModel
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.RegistrationScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Create the FarmingViewModel using standard ViewModelProvider
        val viewModel = ViewModelProvider(this)[FarmingViewModel::class.java]

        setContent {
            // Retrieve states reactively from the ViewModel & Room Database!
            val profile by viewModel.farmerProfile.collectAsStateWithLifecycle()
            val fields by viewModel.allFields.collectAsStateWithLifecycle()
            val notifications by viewModel.allNotifications.collectAsStateWithLifecycle()
            val activeLang by viewModel.activeLang.collectAsStateWithLifecycle()

            // Handle onboarding slide state before registration
            var showRegistrationPage by remember { mutableStateOf(false) }

            // Ensure the application uses Govi thematic styles
            MyApplicationTheme(darkTheme = true) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val activeProfile = profile

                    if (activeProfile == null) {
                        // User is NOT registered yet
                        if (!showRegistrationPage) {
                            // Show the gorgeous Digital Agriculture Welcome screen (Screen 1)
                            WelcomeScreen(
                                currentLanguage = activeLang,
                                onLanguageToggle = { lang ->
                                    viewModel.setPreRegLanguage(lang)
                                },
                                onProceed = {
                                    showRegistrationPage = true
                                }
                            )
                        } else {
                            // Show full farmer registration details form
                            RegistrationScreen(
                                currentLanguage = activeLang,
                                onRegister = { name, phone, district, lang ->
                                    viewModel.registerFarmer(name, phone, district, lang)
                                }
                            )
                        }
                    } else {
                        // User IS registered! Direct they straight to the smart farming dashboard!
                        DashboardScreen(
                            viewModel = viewModel,
                            profile = activeProfile,
                            fields = fields,
                            notifications = notifications,
                            activeLang = activeLang,
                            onLogout = {
                                showRegistrationPage = false
                                viewModel.logout()
                            }
                        )
                    }
                }
            }
        }
    }
}
