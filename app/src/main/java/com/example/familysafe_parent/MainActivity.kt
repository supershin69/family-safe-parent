package com.example.familysafe_parent

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.familysafe_parent.common.composables.CustomButton
import com.example.familysafe_parent.common.composables.CustomOutlinedTextField
import com.example.familysafe_parent.ui.theme.FamilySafe_ParentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FamilySafe_ParentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var textInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }
    Column(
        modifier = modifier.padding(horizontal = 12.dp)
    ) {
        Text(
            text = "Hello $name!",
            modifier = Modifier
        )
        CustomOutlinedTextField(
            value = textInput,
            onValueChange = { textInput = it },
            label = "Email"
        )
        CustomOutlinedTextField(
            value = passwordInput,
            onValueChange = { passwordInput = it },
            label = "Password"
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        CustomButton(
            text = "Sign in",
            onClick = {}
        )
        Spacer(
            modifier = Modifier.height(8.dp)
        )
        CustomButton(
            text = "Skip",
            onClick = {},
            isOutlined = true
        )
        Spacer(
            modifier = Modifier.height(8.dp)
        )
        CustomButton(
            text = "Sign in",
            onClick = {},
            isFullWidth = false
        )
        Spacer(
            modifier = Modifier.height(8.dp)
        )
        CustomButton(
            text = "Skip",
            onClick = {},
            isOutlined = true,
            isFullWidth = false
        )
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FamilySafe_ParentTheme {
        Greeting("Android")
    }
}