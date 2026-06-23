package com.chintu.to_do_list.ui.components


import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.window.DialogProperties

@Composable
fun AddTaskDialog(
    title: String,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {

    var text by remember {
        mutableStateOf(title)
    }

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text("Edit Task")
        },

        text = {

            OutlinedTextField(
                value = text,
                onValueChange = {
                    text = it
                }
            )
        },

        confirmButton = {

            Button(
                onClick = {
                    onSave(text)
                }
            ) {
                Text("Save")
            }
        },

        dismissButton = {

            Button(
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        }
    )
}