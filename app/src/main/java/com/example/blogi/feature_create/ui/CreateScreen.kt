package com.example.blogi.feature_create.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CreateScreen (
    onSavePost: (String, String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("")}

    val titleCount = title.length
    val contentCount = content.length
    val isValid = title.trim().isNotEmpty() && content.trim().isNotEmpty()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Uus postitus",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Kirjuta pealkiri ja sisu. Vajuta Salvesta, et postitus lisada avalehe.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )

        HorizontalDivider()

        OutlinedTextField(
            value = title,
            onValueChange = { if(it.length <=80) title = it },
            modifier = Modifier.fillMaxSize(),
            label = { Text (text = "Pealkiri") },
            placeholder = { Text ("Nt: Kuidsa õppida Android Studiot") },
            singleLine = true,
            supportingText = { Text("${titleCount}/80")}
        )

        OutlinedTextField(
            value = content,
            onValueChange = {content = it},
            modifier = Modifier.fillMaxWidth().heightIn(min=200.dp),
            label = { Text("Sisu") },
            placeholder = { Text ("Kirjuta postitusi sisu") },
            minLines = 8,
            maxLines = 16,
            singleLine = false,
            supportingText = { Text("${contentCount}/2000") }
        )

        Button(
            onClick = {
                onSavePost(title, content)
                title = ""
                content = ""
            },
            enabled = isValid,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Salvesta")
        }
    }
}