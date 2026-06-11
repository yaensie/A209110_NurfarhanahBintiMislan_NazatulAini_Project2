package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

//connect entity, DAO, database - create tablee
@Database(
    entities = [JournalEntry::class,
               UserProfile::class],
    version = 4,
    exportSchema = false
)
abstract class FeelioDatabase : RoomDatabase() {

    abstract fun journalDao(): JournalDao
    abstract fun userDao(): UserDao

    companion object {

        @Volatile
        private var INSTANCE: FeelioDatabase? = null

        fun getDatabase(context: Context): FeelioDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FeelioDatabase::class.java,
                    "feelio_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance

                instance
            }
        }
    }
}