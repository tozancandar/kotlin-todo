package com.candar.todoapp.domain.use_case

import com.candar.todoapp.domain.model.Todo
import com.candar.todoapp.domain.repository.TodoRepository

class DeleteTodo(private val repository: TodoRepository) {
    suspend operator fun invoke(todo: Todo) {
        repository.deleteTodo(todo)
    }
}