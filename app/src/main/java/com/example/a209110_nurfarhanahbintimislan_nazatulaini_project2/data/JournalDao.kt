package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface JournalDao {


    @Insert(onConflict = OnConflictStrategy.REPLACE)

    // generate SQL ENTRY for INSERT
    suspend fun insertJournal(journal: JournalEntry)

    @Delete
    suspend fun deleteJournal(journal: JournalEntry)

    // GET all journals ----------------
    @Query("SELECT * FROM journal_table ORDER BY id DESC")
    //FLOW RETURNS JOURNAL DATA
    fun getAllJournals(): Flow<List<JournalEntry>>

    @Query("SELECT * FROM journal_table WHERE username = :username")
    fun getJournalsByUser(username: String): Flow<List<JournalEntry>>

    @Query("UPDATE journal_table SET username = :newUsername WHERE username = :oldUsername")
    suspend fun updateJournalUsername(oldUsername: String, newUsername: String)

    // DELETE one journal
    @Query("DELETE FROM journal_table WHERE id = :journalId")
    suspend fun deleteJournal(journalId: Int)

    // DELETE all journals
    @Query("DELETE FROM journal_table")
    suspend fun deleteAllJournals()
}