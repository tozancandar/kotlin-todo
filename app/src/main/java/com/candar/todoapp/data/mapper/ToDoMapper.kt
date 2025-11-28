package com.candar.todoapp.data.mapper

import com.candar.todoapp.data.local.TodoEntity
import com.candar.todoapp.domain.model.Todo


fun TodoEntity.toTodo(): Todo {
    return Todo(
        id = id,
        title = title,
        description = description,
        status = status,
        creationDate = creationDate,
        updateDate = updateDate
    )
}

fun Todo.toTodoEntity(): TodoEntity {
    return TodoEntity(
        id = id,
        title = title,
        description = description,
        status = status,
        creationDate = creationDate,
        updateDate = updateDate
    )
}