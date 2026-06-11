package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data

import kotlinx.coroutines.flow.Flow

class OfflineJournalRepository(
    private val journalDao: JournalDao
) : JournalRepository {

    //RETRIEVING DATA FROM ROOM (DAO)
    override fun getAllJournals(): Flow<List<JournalEntry>> {
        return journalDao.getAllJournals()
    }

    override fun getJournalsByUser(username: String)
            = journalDao.getJournalsByUser(username)

    //repository forword(INSERT) data to DAO
    override suspend fun insertJournal(journal: JournalEntry) {
        journalDao.insertJournal(journal)
    }

    override suspend fun deleteJournal(journal: JournalEntry) {
        journalDao.deleteJournal(journal)
    }

    override suspend fun updateJournalUsername(oldUsername: String, newUsername: String) {
        journalDao.updateJournalUsername(oldUsername, newUsername)
    }
}