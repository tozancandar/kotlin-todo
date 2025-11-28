package com.candar.todoapp.ui.screens.todo_list

import com.candar.todoapp.domain.model.Todo

data class TodoListState(val todos: List<Todo> = emptyList(), val isLoading: Boolean = false)