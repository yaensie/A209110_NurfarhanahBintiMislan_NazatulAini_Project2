package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore

class FirebaseRepository {

    private val db = FirebaseFirestore.getInstance()

    fun saveJournal(
        username: String,
        topic: String,
        content: String,
        imageUri: String?,
        dateTime: String
    ) {

        val journalData = hashMapOf(
            "username" to username,
            "topic" to topic,
            "content" to content,
            "imageUri" to imageUri,
            "dateTime" to dateTime
        )

        Log.d("FirebaseSync", "Attempting to save journal for user: $username")

        db.collection("journals")
            .add(journalData)
            .addOnSuccessListener { documentReference ->
                Log.d("FirebaseSync", "DocumentSnapshot added with ID: ${documentReference.id}")
            }
            .addOnFailureListener { e ->
                Log.w("FirebaseSync", "Error adding document", e)
            }
    }
}