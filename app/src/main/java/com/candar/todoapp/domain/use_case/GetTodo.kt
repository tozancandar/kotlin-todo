package com.candar.todoapp.domain.use_case

import com.candar.todoapp.domain.model.Todo
import com.candar.todoapp.domain.repository.TodoRepository

class GetTodo(private val repository: TodoRepository) {
    suspend operator fun invoke(id: Int): Todo {
        return repository.getTodoById(id)
    }
}