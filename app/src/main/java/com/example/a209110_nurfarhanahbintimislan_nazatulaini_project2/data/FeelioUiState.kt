package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data

import androidx.room.Entity
import androidx.room.PrimaryKey

data class FeelioUiState(
    val userId: Int = -1,
    val username: String = "",
    val email: String = "",
    val phone: String = "",
    val mood: String = "",
    val hasCheckedIn: Boolean = false,
    val journal: String = "",

    val loginError: String = "",
)

@Entity(tableName = "user_table")
data class UserProfile(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val username: String,
    val email: String,
    val phone: String,
    val password: String
)

// represent database table
@Entity(tableName = "journal_table")
data class JournalEntry(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val username: String,

    val topic: String,
    val content: String,
    val dateTime: String,
    val imageUri: String? = null

)

data class SleepEntry(
    val sleepTime: String,
    val wakeTime: String,
    val totalHours: Double,
    val quality: String,
    val dateTime: String
)

data class MindfulnessTask(
    val id: Int,
    val title: String,
    var isDone: Boolean = false
)

data class MeditationExercise(
    val title: String,
    val duration: String,
    val instructions: String
)