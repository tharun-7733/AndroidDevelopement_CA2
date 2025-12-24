package com.example.ca2.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

@Composable
fun EnableDarkMode(
    isDark: Boolean,
    content: @Composable () -> Unit
){
    val colors =
        if(isDark){
            darkColorScheme()
        }
    else{
            lightColorScheme()
        }
    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}