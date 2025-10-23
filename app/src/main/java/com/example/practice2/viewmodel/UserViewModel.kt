package com.example.practice2.viewmodel


import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.practice2.data.model.User
import com.example.practice2.domain.AddUserUseCase
import com.example.practice2.domain.GetUserCase
import com.example.practice2.utils.NotificationHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val addUserUseCase: AddUserUseCase,
    private val getUserCase: GetUserCase
) : ViewModel(){
    var users = mutableStateListOf<User>()
        private set

    private var nextId = 3

    init {
        fetchUser()
    }

    fun fetchUser(){
        viewModelScope.launch {
            users.clear()
            users.addAll(getUserCase())
        }
    }

    fun addUser(context : Context, name: String, email: String){
        viewModelScope.launch {
            val item = User(nextId++, name, email)
            addUserUseCase(item)
            fetchUser()
            NotificationHelper.showUserAddedNotification(context, item.id, item.name, item.email)
        }
    }
}