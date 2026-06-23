package com.chintu.to_do_list.utils

import android.content.Context

class PreferenceManager(
    context: Context
) {

    private val prefs =
        context.getSharedPreferences(
            "todo_prefs",
            Context.MODE_PRIVATE
        )

    fun saveTasks(tasks: String) {

        prefs.edit()
            .putString("tasks", tasks)
            .apply()
    }

    fun getTasks(): String {

        return prefs.getString(
            "tasks",
            ""
        ) ?: ""
    }
}