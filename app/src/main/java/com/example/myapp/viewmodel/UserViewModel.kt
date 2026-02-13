package com.example.myapp.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class UserViewModel : ViewModel() {
    var email = mutableStateOf("")
    var password = mutableStateOf("")
}
