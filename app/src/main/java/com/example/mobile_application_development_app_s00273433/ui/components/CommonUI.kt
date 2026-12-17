package com.example.mobile_application_development_app_s00273433.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.mobile_application_development_app_s00273433.R
import com.example.mobile_application_development_app_s00273433.data.scores.MAX_NAME_LENGTH
import java.io.File


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackTopBar(title: String, onBack: () -> Unit, actions: @Composable () -> Unit = {}) {
    CenterAlignedTopAppBar(
        title = { Text(title) },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(painterResource(R.drawable.ic_back_arrow), contentDescription = "Back")
            }
        },
        actions = { actions() },
    )
}

@Composable //this shows the photo linked to a score or placeholder img
fun ScorePhoto(path: String?, contentDescription: String, modifier: Modifier = Modifier) {
    val shaped = modifier.clip(MaterialTheme.shapes.medium)
    if (path == null) {
        Box(shaped.background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment =
            Alignment.Center) {
            Image(
                painterResource(R.drawable.sleigh),
                contentDescription = "$contentDescription (no photo yet)",
                modifier = Modifier.fillMaxSize().padding(12.dp),
            )
        }
    } else {
        AsyncImage(
            model = File(path),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = shaped,
        )
    }
}

@Composable //RENAME setup for multiple screens
fun RenameDialog(currentName: String, onConfirm: (String) -> Unit, onDismiss: () -> Unit)
{
    var text by rememberSaveable { mutableStateOf(currentName) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Rename score") },
        text = {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it.take(MAX_NAME_LENGTH) },
                label = { Text("Name") },
                supportingText = { Text("${text.length} / $MAX_NAME_LENGTH") },
                singleLine = true,
            )
        },
        confirmButton = { TextButton(onClick = { onConfirm(text) }, enabled = text.isNotBlank()) {
            Text("Save") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    )
}

@Composable //popup for deleting a score entry. has an extra "Are you sure?" pop up to prevent accidents.
fun ConfirmDeleteDialog(name: String, score: Int, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Delete score?") },
        text = { Text("Are you sure you want to delete this score? Deleted scores can not be recovered") },
                confirmButton = {
            TextButton(onClick = onConfirm) { Text("Delete", color = MaterialTheme.colorScheme.error) }
        },
            dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
        )
}


