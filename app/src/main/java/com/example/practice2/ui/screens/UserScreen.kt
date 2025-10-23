package com.example.practice2.ui.screens

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.practice2.viewmodel.UserViewModel
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun UserScreen(
    userViewModel: UserViewModel = hiltViewModel(),
    innerPaddingValues: PaddingValues
){

    var inputName by remember { mutableStateOf("") }
    var inputEmail by remember { mutableStateOf("") }
    val context = LocalContext.current

    val userList = userViewModel.users

    Column(
        modifier = Modifier
            .padding(innerPaddingValues)
            .fillMaxSize()

    ) {
        OutlinedTextField(
            value = inputName,
            onValueChange = {inputName = it},
            label = { Text("Enter your name") },
            modifier = Modifier.fillMaxWidth().padding(20.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = inputEmail,
            onValueChange = {inputEmail = it},
            label = {Text("Enter your email")},
            modifier = Modifier.fillMaxWidth().padding(20.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (inputName.isNotBlank() && inputEmail.isNotBlank()) {
                    userViewModel.addUser(context, inputName, inputEmail)
                    inputName = ""
                    inputEmail = ""
                }
            },
            modifier = Modifier.fillMaxWidth().padding(30.dp)
        ) {
            Text("Save User")
        }

        LazyColumn {
            items(userList){ user->
                Card(
                    modifier = Modifier.fillMaxWidth()
                        .padding(20.dp)

                ) {
                    Row {
                        Text("Name = ${user.name}")
                        Text("Email ${user.email}")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("ID - ${user.id}")

                }

            }

        }

    }

}
