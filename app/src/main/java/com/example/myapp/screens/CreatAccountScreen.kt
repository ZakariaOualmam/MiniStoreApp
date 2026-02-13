package com.example.myapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.myapp.R
import com.example.myapp.viewmodel.UserViewModel

@Composable
fun CreateAccountScreen(
    navController: NavController,
    userVM: UserViewModel
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(R.drawable.creat_acount),
            contentDescription = null,
            modifier = Modifier.height(150.dp)
        )

        Text("Create Account", fontSize = 28.sp, fontWeight = FontWeight.Bold)

        OutlinedTextField(
            value = userVM.email.value,
            onValueChange = { userVM.email.value = it },
            label = { Text("Email") }
        )

        OutlinedTextField(
            value = userVM.password.value,
            onValueChange = { userVM.password.value = it },
            label = { Text("Password") }
        )

        Button(onClick = {
            navController.navigate("store")
        }) {
            Text("Create")
        }

        Text(
            "Already have account? Login",
            modifier = Modifier.clickable {
                navController.popBackStack()
            }
        )
    }
}
