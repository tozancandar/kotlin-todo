package com.candar.todoapp.data.repository

import com.candar.todoapp.data.local.TodoDao
import com.candar.todoapp.data.mapper.toTodo
import com.candar.todoapp.data.mapper.toTodoEntity
import com.candar.todoapp.domain.model.Todo
import com.candar.todoapp.domain.repository.TodoRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryImpl @Inject constructor(private val dao: TodoDao) : TodoRepository {
    override fun getTodos(): Flow<List<Todo>> {
        return dao.getTodos().map { entities -> entities.map { entity -> entity.toTodo() } }
    }

    override suspend fun getTodoById(id: Int): Todo {
        return dao.getTodoById(id).toTodo()
    }

    override suspend fun insertTodo(todo: Todo) {
        dao.insertTodo(todo.toTodoEntity())
    }

    override suspend fun deleteTodo(todo: Todo) {
        dao.deleteTodo(todo.toTodoEntity())
    }

    override suspend fun updateTodo(todo: Todo) {
        dao.updateTodo(todo.toTodoEntity())
    }
}