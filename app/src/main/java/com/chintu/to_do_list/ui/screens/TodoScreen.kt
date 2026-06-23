package com.chintu.to_do_list.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.chintu.to_do_list.viewmodel.TodoViewModel
import androidx.compose.material3.Checkbox
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import com.chintu.to_do_list.ui.components.AddTaskDialog
import com.chintu.to_do_list.data.Task

@Composable
fun TodoScreen(
    viewModel: TodoViewModel,
    isDarkMode: Boolean,
    onThemeToggle: () -> Unit
) {

    var taskText by remember {
        mutableStateOf("")
    }

    var showEditDialog by remember {
        mutableStateOf(false)
    }

    var selectedTask by remember {
        mutableStateOf<Task?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "To-Do App",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onThemeToggle
        ) {
            Text(
                if (isDarkMode)
                    "☀ Light Mode"
                else
                    "🌙 Dark Mode"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = taskText,
            onValueChange = {
                taskText = it
            },
            label = {
                Text("Enter Task")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {

                viewModel.addTask(taskText)

                taskText = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Task")
        }

        Spacer(modifier = Modifier.height(20.dp))

        val completedTasks =
            viewModel.tasks.count { it.isCompleted }

        val pendingTasks =
            viewModel.tasks.size - completedTasks

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Task Statistics",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Total: ${viewModel.tasks.size}")

                Text("Completed: $completedTasks")

                Text("Pending: $pendingTasks")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (viewModel.tasks.isEmpty()) {

            Text(
                text = "No tasks yet.\nAdd your first task."
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.clearCompletedTasks()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Clear Completed")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Spacer(modifier = Modifier.height(20.dp))


        viewModel.tasks.forEach { task ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Row {

                        Checkbox(
                            checked = task.isCompleted,
                            onCheckedChange = {
                                viewModel.toggleTask(task)
                            }
                        )

                        Text(
                            text = task.title
                        )
                    }

                    Row {

                        IconButton(
                            onClick = {
                                selectedTask = task
                                showEditDialog = true
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "Edit"
                            )
                        }

                        IconButton(
                            onClick = {
                                viewModel.deleteTask(task)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete"
                            )
                        }
                    }
                }
            }
        }
    }
    if (showEditDialog && selectedTask != null) {

        AddTaskDialog(
            title = selectedTask!!.title,

            onDismiss = {
                showEditDialog = false
            },

            onSave = { newTitle ->

                viewModel.editTask(
                    selectedTask!!,
                    newTitle
                )

                showEditDialog = false
            }
        )
    }
}