package com.example.practice2.domain

import com.example.practice2.data.model.User
import com.example.practice2.data.repository.UserRepository
import javax.inject.Inject

class AddUserUseCase @Inject constructor(
    val repository: UserRepository
) {
    suspend operator fun invoke(item: User){
        repository.addUser(item)
    }
}