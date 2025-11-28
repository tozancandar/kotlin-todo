package com.candar.todoapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.candar.todoapp.domain.model.TodoStatus
import java.util.Date

@Entity(tableName = "todos")
data class TodoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int? = 0,
    val title: String,
    val description: String?,
    val status: TodoStatus = TodoStatus.TODO,
    val creationDate: Date = Date(),
    val updateDate: Date = Date()
)