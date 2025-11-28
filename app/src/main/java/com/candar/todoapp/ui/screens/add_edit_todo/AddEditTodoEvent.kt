package com.candar.todoapp.ui.screens.add_edit_todo

sealed class AddEditTodoEvent {
    data class EnteredTitle(val value: String) : AddEditTodoEvent()
    data class EnteredDescription(val value: String) : AddEditTodoEvent()
    object SaveTodo : AddEditTodoEvent()
}