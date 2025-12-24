package com.example.ca2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ca2.ui.theme.CA2Theme
import com.example.ca2.ui.theme.EnableDarkMode
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Login()
        }
    }
}

@Composable
fun Login() {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var btn by remember { mutableStateOf("User") }
    var isDarkMode by remember { mutableStateOf(false) }
    val context = LocalContext.current
    var signedUp by remember { mutableStateOf(false) }
    EnableDarkMode(isDark = isDarkMode) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (signedUp) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Signed up",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.height(80.dp)
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "User",
                        modifier = Modifier.height(80.dp)
                    )
                }

                Text(
                    "Signup",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(top = 50.dp)
                )
                Spacer(
                    modifier = Modifier
                        .height(140.dp)
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize(),
                ) {
                    Text(
                        "Username",
                        fontSize = 16.sp,
                        modifier = Modifier
                            .padding(horizontal = 20.dp),
                        fontWeight = FontWeight.Bold
                    )
                    TextField(
                        value = username,
                        onValueChange = { username = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),

                        )
                    Spacer(
                        modifier = Modifier
                            .height(30.dp)
                    )

                    Text(
                        "Password",
                        fontSize = 16.sp,
                        modifier = Modifier
                            .padding(horizontal = 20.dp),
                        fontWeight = FontWeight.Bold
                    )
                    TextField(
                        value = password,
                        onValueChange = { password = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),
                        visualTransformation = PasswordVisualTransformation()
                    )
                    Spacer(
                        modifier = Modifier.height(50.dp)
                    )
                    Text(
                        "Select user type",
                        modifier = Modifier
                            .padding(horizontal = 20.dp),
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { btn = "User" },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = btn == "User",
                            onClick = { btn = "User" }
                        )
                        Text("User")
                        Spacer(modifier = Modifier.width(150.dp))
                        RadioButton(
                            selected = btn == "Admin",
                            onClick = { btn = "Admin" }
                        )
                        Text("Admin")
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,

                        ) {
                        Text(
                            "Dark Mode",
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                        Spacer(modifier = Modifier.width(150.dp))
                        Switch(
                            checked = isDarkMode,
                            onCheckedChange = { isDarkMode = it }
                        )
                    }
                    Button(
                        onClick = {
                            Log.d("Login", "Signed up button Clicked")
                            Toast.makeText(context, "Signed up successfully", Toast.LENGTH_LONG)
                                .show()
                            Intent(context, MainActivity::class.java).also { intent ->
                                context.startActivity(intent)
                            }
                            signedUp = true
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                    ) {
                        Text("Signup")
                    }
                }
            }
        }
    }
}


@Preview (showBackground = true)
@Composable
fun LoginPreview(){
    CA2Theme {
        Login()
    }
}