package com.example.myapplication.ui.theme.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.R

@Composable
fun Login(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // -------- Background image --------
        Image(
            painter = painterResource(id = R.drawable.img_1), // تأكد أن img_1 موجودة في res/drawable
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // -------- White fade overlay (optional) --------


        // -------- LOGIN FORM --------
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = 120.dp,   // ⇦ AUGMENTE POUR DESCENDRE PLUS
                    start = 32.dp,
                    end = 32.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(160.dp))

          /*  Text(
                text = "Login",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )*/
            Text(
                text = "Login",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .align(Alignment.Start) // s'aligne à gauche
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .align(Alignment.Start), // s'aligne à gauche
                verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Don't have an account? ",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Text(
                    text = "Sign up",
                    fontSize = 14.sp,
                    color = Color(0xFFF28CA8),
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.clickable {
                        navController.navigate("signup")
                    }
                )

            }

            Spacer(modifier = Modifier.height(17.dp))

            // --- Email field ---
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                placeholder = { Text("enter your email") },
                shape = RoundedCornerShape(30.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))


            // --- Password field ---

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                leadingIcon = { Icon(Icons.Default.Lock, null) },
                placeholder = { Text("password") },
                shape = RoundedCornerShape(30.dp),

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Forgot password?",
                color = Color(0xFFF28CA8),
                fontSize = 14.sp,
                modifier = Modifier
                    .align(Alignment.Start) // s'aligne à gauche
                    .clickable { }
            )

            Spacer(modifier = Modifier.height(7.dp))

            // --- Login Button ---
            Button(

                onClick = {navController.navigate("products") /* Login action */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFF28CA8),
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .wrapContentWidth()
                    .height(47.dp)
                    .align(Alignment.End)
            ) {
                Text(
                    text = "Login",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
