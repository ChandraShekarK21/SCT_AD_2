package com.chintu.to_do_list.data

data class Task(
    val id: Long,
    var title: String,
    var isCompleted: Boolean = false
)