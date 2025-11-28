package com.candar.todoapp.ui.screens.todo_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.candar.todoapp.domain.use_case.TodoUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoListViewModel @Inject constructor(private val todoUseCases: TodoUseCases) : ViewModel() {
    private val _uiState = MutableStateFlow(TodoListState())
    val uiState = _uiState.asStateFlow()

    init {
        getTodos()
    }

    fun onEvent(event: TodoListEvent) {
        when (event) {
            is TodoListEvent.DeleteTodo -> {
                viewModelScope.launch {
                    val todo = _uiState.value.todos.find { it.id == event.id }
                    if (todo != null) {
                        todoUseCases.deleteTodo(todo)
                    }
                }
            }

            is TodoListEvent.UpdateTodo -> {
                viewModelScope.launch {
                    todoUseCases.updateTodo(event.todo)
                }
            }
        }
    }

    private fun getTodos() {
        viewModelScope.launch {
            todoUseCases.getTodos().onEach { todos -> _uiState.update { it.copy(todos = todos) } }
                .launchIn(viewModelScope)
        }
    }
}