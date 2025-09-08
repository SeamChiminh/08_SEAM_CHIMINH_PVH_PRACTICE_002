package com.example.pracitce002.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFrom
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pracitce002.R

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SignInScreen() {
    Scaffold(
        topBar = {

        }
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.padding(top = 90.dp),
            ) {
                Image(
                    painter = painterResource(id = R.drawable.group),
                    contentDescription = "icon carrot",
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 40.dp)

                ) {
                Text(
                    "Sign Up", fontSize = 26.sp, fontWeight = FontWeight.W600,
                    modifier = Modifier.padding(bottom = 10.dp)
                )
                Text("Enter your credentials to continue", fontSize = 16.sp, color = Color(0XFF7C7C7C))
            }

            var userName by remember { mutableStateOf("") }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 20.dp),
            ) {
                Text(
                    "Username", fontSize = 16.sp, color = Color(0XFF7C7C7C),
                    modifier = Modifier.padding(bottom = 10.dp)
                )
                TextField(
                    value = userName,
                    onValueChange = { userName = it },
                    placeholder = { Text("Enter your username", fontWeight = FontWeight.W400, fontSize = 18.sp)},
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                    ),
                )
            }

            var email by remember { mutableStateOf("") }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
            ) {
                Text(
                    "Email", fontSize = 16.sp, color = Color(0XFF7C7C7C),
                    modifier = Modifier.padding(bottom = 10.dp)
                )
                TextField(
                    value = email,
                    onValueChange = { email = it },
                    placeholder = { Text("Enter your email", fontWeight = FontWeight.W400, fontSize = 18.sp)},
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                    ),
                )
            }

            var pass by remember { mutableStateOf("") }
            var passwordVisible by remember { mutableStateOf(false) }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 20.dp),
            ) {
                Text(
                    "Password", fontSize = 16.sp, color = Color(0XFF7C7C7C),
                    modifier = Modifier.padding(bottom = 10.dp)
                )
                TextField(
                    value = pass,
                    onValueChange = { pass = it },
                    placeholder = { Text("Enter your password", fontWeight = FontWeight.W400, fontSize = 18.sp) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                    ),
                    singleLine = true,
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val image = if (passwordVisible)
                            Icons.Filled.Visibility
                        else
                            Icons.Filled.VisibilityOff
                        val description = if (passwordVisible) "Hide password" else "Show password"

                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(imageVector = image, contentDescription = description)
                        }
                    }
                )

                Text(
                    "By continuing you agree to our Terms of Service\n" +
                            "and Privacy Policy.", fontSize = 14.sp, color = Color(0XFF7C7C7C),
                    modifier = Modifier
//                        .align(Alignment.s)
                        .padding(top = 15.dp)
                        .clickable { TODO("Forgot Password") },
                )

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0XFF53B175),
                    ),
                    contentPadding = PaddingValues(
                        top = 28.dp,
                        bottom = 28.dp,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 25.dp),
                    shape = MaterialTheme.shapes.extraLarge

                ) {
                    Text("Sign Up", fontSize = 22.sp)
                }

                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.Center,
//
                ){
                    Text("Already have an account? ", fontSize = 16.sp,  fontWeight = FontWeight.W600)
                    Text("Singup", fontSize = 16.sp, color = Color(0XFF53B175),  fontWeight = FontWeight.W600)
                }
            }
        }


    }
}
