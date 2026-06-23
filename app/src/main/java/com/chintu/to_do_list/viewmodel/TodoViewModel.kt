package com.chintu.to_do_list.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.chintu.to_do_list.data.Task
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.chintu.to_do_list.utils.PreferenceManager

class TodoViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val preferenceManager =
        PreferenceManager(application)

    private val gson = Gson()

    val tasks = mutableStateListOf<Task>()

    init {
        loadTasks()
    }

    fun addTask(title: String) {

        if (title.isBlank()) return

        tasks.add(
            Task(
                id = System.currentTimeMillis(),
                title = title
            )
        )
        saveTasks()
    }

    fun deleteTask(task: Task) {
        tasks.remove(task)
        saveTasks()
    }

    fun toggleTask(task: Task) {

        val index = tasks.indexOf(task)

        if (index != -1) {

            tasks[index] =
                task.copy(
                    isCompleted = !task.isCompleted
                )
            saveTasks()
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
            saveTasks()
        }
    }
    fun clearCompletedTasks() {

        tasks.removeAll {
            it.isCompleted
        }
        saveTasks()
    }
    private fun saveTasks() {

        val json = gson.toJson(tasks)

        preferenceManager.saveTasks(json)
    }
    private fun loadTasks() {

        val json = preferenceManager.getTasks()

        if (json.isNotEmpty()) {

            val type =
                object : TypeToken<List<Task>>() {}.type

            val savedTasks: List<Task> =
                gson.fromJson(json, type)

            tasks.clear()
            tasks.addAll(savedTasks)
        }
    }

}