package com.candar.todoapp.ui.screens.add_edit_todo

data class AddEditTodoState(
    val title: String = "",
    val description: String? = null,
    val isNew: Boolean = true
)