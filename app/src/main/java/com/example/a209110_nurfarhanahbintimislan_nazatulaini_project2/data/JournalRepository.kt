package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data

import kotlinx.coroutines.flow.Flow

interface JournalRepository {

    fun getAllJournals(): Flow<List<JournalEntry>>

    fun getJournalsByUser(username: String): Flow<List<JournalEntry>>

    suspend fun insertJournal(journal: JournalEntry)

    suspend fun deleteJournal(journal: JournalEntry)

    suspend fun updateJournalUsername(oldUsername: String, newUsername: String)
}