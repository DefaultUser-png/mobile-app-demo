package com.example.doordashtwo.ui.screens.login

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.SecureTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.doordashtwo.ui.icons.ic_alternate_email
import com.example.doordashtwo.ui.icons.ic_password
import com.example.doordashtwo.ui.theme.AppTheme


/*
    23:47 // 16.12.2026

    Don't think I'm finishing it but I don't feel like deleting it either
*/

class ActLogin : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { Content() }
    }

    @Preview(showBackground = true)
    @Composable
    fun Content() {
        AppTheme() {
            Column {
                TextField(
                    state = rememberTextFieldState(),
                    leadingIcon = {
                        Icon(
                            imageVector = ic_alternate_email,
                            contentDescription = null
                        )
                    },
                    placeholder = { Text("Email") }
                )
                SecureTextField(
                    state = rememberTextFieldState(),
                    leadingIcon = { Icon(imageVector = ic_password, contentDescription = null) },
                    placeholder = { Text("Password") },
                    textObfuscationMode = TextObfuscationMode.Hidden
                )
            }
        }
    }
}
