package com.example.practice2.data.repository

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.Snapshot
import androidx.compose.runtime.snapshots.SnapshotStateList
import com.example.practice2.data.model.User
import com.example.practice2.data.network.UserApi
import javax.inject.Inject

interface UserRepository {

    suspend fun getUser() : List<User>
    suspend fun addUser(item: User)
}

class UserRepositoryImpl @Inject constructor(
    private val api: UserApi
): UserRepository {

    override suspend fun getUser(): List<User> = api.getUsers()

    override suspend fun addUser(item: User) {
        api.addUser(mapOf("name" to item.name, "email" to item.email))
    }


}