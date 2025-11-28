package com.candar.todoapp.domain.use_case

data class TodoUseCases(
    val getTodos: GetTodos,
    val getTodo: GetTodo,
    val addTodo: AddTodo,
    val updateTodo: UpdateTodo,
    val deleteTodo: DeleteTodo
)