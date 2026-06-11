package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data

class OfflineUserRepository(
    private val userDao: UserDao
) : UserRepository {

    override suspend fun registerUser(
        user: UserProfile
    ) {
        userDao.insertUser(user)
    }

    override suspend fun loginUser(
        username: String,
        password: String
    ): UserProfile? {

        return userDao.loginUser(
            username,
            password
        )
    }

    override suspend fun getUserByUsername(
        username: String
    ): UserProfile? {

        return userDao.getUserByUsername(
            username
        )
    }

    override suspend fun getUserById(
        id: Int
    ): UserProfile? {

        return userDao.getUserById(id)
    }
}
