package com.chintu.to_do_list.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.chintu.to_do_list.data.Task

class TodoViewModel : ViewModel() {

    val tasks = mutableStateListOf<Task>()

    fun addTask(title: String) {

        if (title.isBlank()) return

        tasks.add(
            Task(
                id = System.currentTimeMillis(),
                title = title
            )
        )
    }

    fun deleteTask(task: Task) {
        tasks.remove(task)
    }

    fun toggleTask(task: Task) {

        val index = tasks.indexOf(task)

        if (index != -1) {

            tasks[index] =
                task.copy(
                    isCompleted = !task.isCompleted
                )
        }
    }

    fun editTask(
        task: Task,
        newTitle: String
    ) {

        val index = tasks.indexOf(task)

        if (index != -1 && newTitle.isNotBlank()) {

            tasks[index] =
                task.copy(
                    title = newTitle
                )
        }
    }
    fun clearCompletedTasks() {

        tasks.removeAll {
            it.isCompleted
        }
    }
}