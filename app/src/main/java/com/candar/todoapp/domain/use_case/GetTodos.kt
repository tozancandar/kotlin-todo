package com.candar.todoapp.domain.use_case

import com.candar.todoapp.domain.model.Todo
import com.candar.todoapp.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow

class GetTodos(private val repository: TodoRepository) {
    operator fun invoke(): Flow<List<Todo>> {
        return repository.getTodos()
    }
}