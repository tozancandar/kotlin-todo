package com.candar.todoapp.domain.model

import java.util.Date

data class Todo(
    val id: Int? = null,
    val title: String,
    val description: String?,
    val status: TodoStatus = TodoStatus.TODO,
    val creationDate: Date = Date(),
    val updateDate: Date = Date()
)