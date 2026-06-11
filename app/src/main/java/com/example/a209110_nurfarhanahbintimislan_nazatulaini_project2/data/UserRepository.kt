package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data

interface UserRepository {

    suspend fun registerUser(
        user: UserProfile
    )

    suspend fun loginUser(
        username: String,
        password: String
    ): UserProfile?

    suspend fun getUserByUsername(
        username: String
    ): UserProfile?

    suspend fun getUserById(
        id: Int
    ): UserProfile?
}