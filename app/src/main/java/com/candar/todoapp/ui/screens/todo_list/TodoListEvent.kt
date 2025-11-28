package com.candar.todoapp.ui.screens.todo_list

import com.candar.todoapp.domain.model.Todo

sealed class TodoListEvent {
    data class DeleteTodo(val id: Int) : TodoListEvent()
    data class UpdateTodo(val todo: Todo) : TodoListEvent()
}