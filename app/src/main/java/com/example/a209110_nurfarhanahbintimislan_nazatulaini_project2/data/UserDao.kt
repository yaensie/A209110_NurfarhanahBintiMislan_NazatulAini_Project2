package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserProfile)

    @Update
    suspend fun updateUser(user: UserProfile)

    @Query("SELECT * FROM user_table WHERE id = :id")
    suspend fun getUserById(id: Int): UserProfile?

    @Query(
        """SELECT * FROM user_table 
            WHERE username = :username
            LIMIT 1"""
    )
    suspend fun getUserByUsername(
        username: String
    ): UserProfile?

    @Query(
        """SELECT * FROM user_table 
            WHERE username = :username AND password = :password
            LIMIT 1"""
    )
    suspend fun getUserByUsername(
        username: String,
        password: String
    ): UserProfile?

    @Query(
        """
        SELECT * FROM user_table
        WHERE username = :username
        AND password = :password
        LIMIT 1
        """
    )
    suspend fun loginUser(
        username: String,
        password: String
    ): UserProfile?
}