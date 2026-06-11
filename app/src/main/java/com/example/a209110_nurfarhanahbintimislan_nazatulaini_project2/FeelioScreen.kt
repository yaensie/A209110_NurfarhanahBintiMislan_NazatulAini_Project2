package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.collectAsState
import androidx.navigation.compose.rememberNavController
import android.net.Uri
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme.CheckInScreen
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme.DashboardScreen
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme.LoginScreen
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme.JournalScreen
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme.MeditationScreen
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme.MindfulnessScreen
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme.RegisterScreen
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme.SleepScreen
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.viewmodel.FeelioViewModel
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.viewmodel.QuoteViewModel

/**
 * 🔵 ROUTES (ENUM CLASS like Cupcake example)
 */
enum class FeelioScreen {
    Login,
    Register,
    CheckIn,
    Dashboard,
    Mindfulness,
    Meditation,
    Sleep,
    Journal
}


@Composable
fun FeelioApp(
    viewModel: FeelioViewModel = viewModel(),
    navController: NavHostController = rememberNavController(),

) {
    val quoteViewModel: QuoteViewModel = viewModel()

    //  Collect StateFlow
    val uiState by viewModel.uiState.collectAsState()
    val journals by viewModel.getJournalsByUser(uiState.username).collectAsState(initial = emptyList())

    val journalStreak = viewModel.calculateJournalStreak(journals)

    val sleepEntry by viewModel.sleepEntry.collectAsState()

    val backStackEntry by navController.currentBackStackEntryAsState()

    val quote = quoteViewModel.quote
    val author = quoteViewModel.author


    Scaffold { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = FeelioScreen.Login.name,
            modifier = Modifier.padding(innerPadding)
        ) {

            // ================= LOGIN =================
            composable(FeelioScreen.Login.name) {
                LoginScreen(
                    currentUsername = uiState.username,
                    loginError = uiState.loginError,
                    onLogin = { username, password ->
                        viewModel.loginUser(
                            username = username,
                            password = password,

                            onSuccess = {
                                if (uiState.hasCheckedIn) {
                                    navController.navigate(FeelioScreen.Dashboard.name)
                                } else {
                                    navController.navigate(FeelioScreen.CheckIn.name)
                                }
                            }
                        )
                    },

                    onRegisterClick = {
                        navController.navigate(
                            FeelioScreen.Register.name
                        )
                    }
                )
            }

            composable(FeelioScreen.Register.name) {

                RegisterScreen(

                    onRegister = { username, email, phone, password ->

                        viewModel.registerUser(
                            username = username,
                            email = email,
                            phone = phone,
                            password = password
                        )

                        navController.navigate(FeelioScreen.Login.name) {
                            popUpTo(FeelioScreen.Register.name) {
                                inclusive = true
                            }
                        }
                    },

                    onBackToLogin = {
                        navController.popBackStack()
                    }
                )
            }

            // ================= CHECK IN =================
            composable(FeelioScreen.CheckIn.name) {
                CheckInScreen(
                    username = uiState.username,
                    onContinue = { mood ->
                        viewModel.updateMood(mood)
                        viewModel.setCheckedIn(true)

                        navController.navigate(FeelioScreen.Dashboard.name) {
                            launchSingleTop = true
                        }
                    },
                    onSkip = {
                        viewModel.setCheckedIn(false)

                        navController.navigate(FeelioScreen.Dashboard.name) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            // ================= DASHBOARD =================
            composable(FeelioScreen.Dashboard.name) {
                DashboardScreen(
                    username = uiState.username,
                    email = uiState.email,
                    phone = uiState.phone,
                    journals = journals,
                    journalStreak = journalStreak,
                    onOpenJournal = {
                        navController.navigate(FeelioScreen.Journal.name) {
                            launchSingleTop = true
                        }
                    },
                    onLogout = {
                        viewModel.updateMood("")

                        navController.navigate(FeelioScreen.Login.name) {
                            popUpTo(FeelioScreen.Login.name)
                        }
                    },
                    onCheckInClick = {
                        navController.navigate(FeelioScreen.CheckIn.name)
                    },
                    onNameChange = { newName ->
                        viewModel.updateUsername(newName)
                    },
                    hasCheckedIn = uiState.hasCheckedIn,
                    sleepEntry = sleepEntry,
                    onOpenSleep = {
                        if (sleepEntry == null) {
                            navController.navigate(FeelioScreen.Sleep.name)
                        } else {
                            viewModel.showSleepMessage()
                        }
                    },
                    onOpenMeditation = {
                        navController.navigate(FeelioScreen.Meditation.name)
                    },
                    onOpenMindfulness = {
                        navController.navigate(FeelioScreen.Mindfulness.name) {
                            launchSingleTop = true
                        }
                    },
                    mindfulnessChecked = viewModel.mindfulnessCheckedCount,
                    mindfulnessTotal = viewModel.mindfulnessTotalCount,
                    sleepMessage = viewModel.sleepMessage,
                    onClearMessage = {
                        viewModel.clearMessage()
                    },
                    onSaveProfile = { username, email, phone ->
                        viewModel.updateProfile(username, email, phone)
                    },
                    onCheckInStateChange = { checked ->
                        viewModel.setCheckedIn(checked)
                    },
                    onRefreshQuote = { quoteViewModel.fetchRandomQuote() },
                    quote = quote,
                    author = author,
                )
            }

            composable(FeelioScreen.Mindfulness.name) {
                MindfulnessScreen(
                    tasks = viewModel.mindfulnessTasks,
                    onBack = { navController.popBackStack() },
                    onToggleTask = { index, isDone ->
                        viewModel.toggleTask(index, isDone)
                    },
                    onAddTask = { title ->
                        viewModel.addTask(title)
                    },
                    onEditTask = { index, title ->
                        viewModel.editTask(index, title)
                    }
                )
            }

            composable(FeelioScreen.Meditation.name) {
                MeditationScreen(
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }


            composable(FeelioScreen.Sleep.name) {
                SleepScreen(
                    onSave = { sleep, wake ->
                        viewModel.addSleepLog(sleep, wake)

                        navController.navigate(FeelioScreen.Dashboard.name) {
                            popUpTo(FeelioScreen.Dashboard.name) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }

            // ================= JOURNAL =================
            composable(FeelioScreen.Journal.name) {
                JournalScreen(
                    username = uiState.username,   // ✅ updated
                    mood = uiState.mood,           // ✅ updated
                    //save button
                    onSave = { topic, content, imageUri ->
                        viewModel.addJournal(topic, content, imageUri?.toString())
                        navController.popBackStack()
                    },
                    onBack = {
                        navController.popBackStack()
                    },
                    onHome = {
                        navController.navigate(FeelioScreen.Dashboard.name) {
                            popUpTo(FeelioScreen.Dashboard.name) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
        }
    }
}
