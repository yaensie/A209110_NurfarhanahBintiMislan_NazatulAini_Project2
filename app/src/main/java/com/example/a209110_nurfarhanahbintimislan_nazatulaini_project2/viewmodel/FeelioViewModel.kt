package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.FeelioUiState
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.JournalEntry
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.SleepEntry
import kotlinx.coroutines.flow.MutableStateFlow
import androidx.compose.runtime.getValue
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.MindfulnessTask
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.FeelioDatabase
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.FirebaseRepository
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.JournalRepository
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.OfflineJournalRepository
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.OfflineUserRepository
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.UserProfile
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FeelioViewModel(application: Application) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(FeelioUiState())
    val uiState: StateFlow<FeelioUiState> = _uiState.asStateFlow()

    //private val repository: JournalRepository
    private val database = FeelioDatabase.getDatabase(application)
    private val journalDao = database.journalDao()
    private val userDao = database.userDao()

    private val repository: JournalRepository = OfflineJournalRepository(journalDao)

    private val firebaseRepository = FirebaseRepository()

    private val userRepository = OfflineUserRepository(userDao)

    //retrieve data from database
//    val journals = repository.getAllJournals()
//        .stateIn(
//            scope = viewModelScope,
//            started = SharingStarted.WhileSubscribed(5000),
//            initialValue = emptyList()
//        )

    fun getJournalsByUser(username: String) =
        repository.getJournalsByUser(username)
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )

    val journalStreak: StateFlow<Int> =
        getJournalsByUser(_uiState.value.username)
            .map {
                calculateJournalStreak(it)
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                0
            )

    private val _sleepEntry = MutableStateFlow<SleepEntry?>(null)
    val sleepEntry: StateFlow<SleepEntry?> = _sleepEntry.asStateFlow()

    val mindfulnessCheckedCount: Int
        get() = mindfulnessTasks.count { it.isDone }

    val mindfulnessTotalCount: Int
        get() = mindfulnessTasks.size

    var mindfulnessTasks by mutableStateOf(
        listOf(
            MindfulnessTask(1, "Wake up in the morning"),
            MindfulnessTask(2, "Briskwalks 30 minutes"),
            MindfulnessTask(3, "Make a breakfast"),
            MindfulnessTask(4, "Journal")
        )
    )

    var sleepMessage by mutableStateOf<String?>(null)


    fun registerUser(
        username: String,
        email: String,
        phone: String,
        password: String
    ) {
        viewModelScope.launch {

            val user = UserProfile(

                username = username,
                email = email,
                phone = phone,
                password = password
            )

            userRepository.registerUser(user)
        }
    }

    fun loginUser(
        username: String,
        password: String,
        onSuccess: () -> Unit,
    ) {
        viewModelScope.launch {

            val user =

                userRepository.loginUser(
                    username,
                    password
                )

            if (user != null) {

                _uiState.value =
                    _uiState.value.copy(
                        userId = user.id,
                        username = user.username,
                        email = user.email,
                        phone = user.phone,
                        loginError = ""
                    )

                onSuccess()

            } else {

                _uiState.value =
                    _uiState.value.copy(
                        loginError =
                            "Invalid username or password"
                    )
            }
        }
    }

    fun updateProfile(
        username: String,
        email: String,
        phone: String
    ) {
        viewModelScope.launch {

            val currentUser =
                userDao.getUserById(_uiState.value.userId)

            currentUser?.let { user ->
                val oldUsername = user.username

                // Update User Profile
                userDao.updateUser(
                    user.copy(
                        username = username,
                        email = email,
                        phone = phone
                    )
                )

                // If username changed, update all journals with the new username
                if (oldUsername != username) {
                    repository.updateJournalUsername(oldUsername, username)
                }

                _uiState.value =
                    _uiState.value.copy(
                        username = username,
                        email = email,
                        phone = phone
                    )
            }
        }
    }
    fun updateUsername(name: String) {
        _uiState.value = _uiState.value.copy(username = name)
    }

    fun updateMood(selectedMood: String) {
        _uiState.value = _uiState.value.copy(mood = selectedMood)
    }

    fun setCheckedIn(value: Boolean) {
        _uiState.value = _uiState.value.copy(hasCheckedIn = value)
    }

    fun toggleTask(index: Int, isDone: Boolean) {
        if (index in mindfulnessTasks.indices) {
            mindfulnessTasks = mindfulnessTasks.toMutableList().apply {
                this[index] = this[index].copy(isDone = isDone)
            }
        }

    }

    fun addTask(title: String) {
        mindfulnessTasks = mindfulnessTasks + MindfulnessTask(
            id = mindfulnessTasks.size + 1,
            title = title
        )

    }

    fun editTask(index: Int, title: String) {

        if (index in mindfulnessTasks.indices) {
            mindfulnessTasks = mindfulnessTasks.toMutableList().apply {
                this[index] = this[index].copy(title = title)
            }
        }
    }

    fun addSleepLog(sleepTime: String, wakeTime: String) {

        val formatter = java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault())

        val sleep = formatter.parse(sleepTime) ?: return
        val wake = formatter.parse(wakeTime) ?: return

        var diff = wake.time - sleep.time

        // handle overnight sleep
        if (diff < 0) {
            diff += 24 * 60 * 60 * 1000
        }

        val hours = diff / (1000.0 * 60 * 60)

        val quality = when {
            hours < 5 -> "Poor"
            hours < 7 -> "Okay"
            else -> "Good"
        }

        val dateTime = java.text.SimpleDateFormat(
            "dd MMM yyyy",
            java.util.Locale.getDefault()
        ).format(java.util.Date())

        _sleepEntry.value = SleepEntry(
            sleepTime = sleepTime,
            wakeTime = wakeTime,
            totalHours = "%.1f".format(Locale.US, hours).toDouble(),
            quality = quality,
            dateTime = dateTime
        )
    }

    fun showSleepMessage() {
        sleepMessage = "The sleep log already filled in for today"
    }

    fun clearMessage() {
        sleepMessage = null
    }

    //when user click save, viewmodel receive data
    fun addJournal(
        topic: String,
        content: String,
        imageUri: String?) {
        val currentTime = java.text.SimpleDateFormat(
            "dd MMM yyyy, HH:mm",
            java.util.Locale.getDefault()
        ).format(java.util.Date())

        //entry object created
        val newJournal = JournalEntry(

            username = _uiState.value.username,

            topic = topic,
            content = content,
            dateTime = currentTime,
            imageUri = imageUri
        )

        // call repository to add journal to database
        viewModelScope.launch {

            // Save locally (Room)
            repository.insertJournal(newJournal)

            // Backup to Firestore
            firebaseRepository.saveJournal(
                username = _uiState.value.username,
                topic = topic,
                content = content,
                imageUri = imageUri,
                dateTime = currentTime
            )
        }
    }

    fun calculateJournalStreak(journals: List<JournalEntry>): Int {

        if (journals.isEmpty()) return 0

        val formatter = java.text.SimpleDateFormat(
            "dd MMM yyyy, HH:mm",
            Locale.getDefault()
        )

        val uniqueDates = journals
            .mapNotNull {

                try {
                    formatter.parse(it.dateTime)
                } catch (e: Exception) {
                    null
                }

            }
            .map {
                java.text.SimpleDateFormat(
                    "dd MMM yyyy",
                    Locale.getDefault()
                ).format(it)
            }
            .distinct()
            .sortedDescending()

        var streak = 1

        val dateFormatter = java.text.SimpleDateFormat(
            "dd MMM yyyy",
            Locale.getDefault()
        )

        for (i in 0 until uniqueDates.size - 1) {

            val current = dateFormatter.parse(uniqueDates[i]) ?: break
            val previous = dateFormatter.parse(uniqueDates[i + 1]) ?: break

            val diffDays =
                (current.time - previous.time) /
                        (1000 * 60 * 60 * 24)

            if (diffDays == 1L) {
                streak++
            } else {
                break
            }
        }

        return streak
    }
}
