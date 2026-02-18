package com.example.blogi.feature_profile.ui

import android.widget.Switch
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Switch

@Composable
fun ProfileScreen (
    darkTheme: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text (text = "Profile Screen",
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onBackground)

    Text(
        text = if (darkTheme) "Dark Mode: ON"
        else "Dark Mode: OFF",
        color = MaterialTheme.colorScheme.onBackground
    )
    Switch(
        checked = darkTheme,
        onCheckedChange = onDarkModeChange

    )
    }
}