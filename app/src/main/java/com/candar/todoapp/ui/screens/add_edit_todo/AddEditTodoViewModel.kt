package com.candar.todoapp.ui.screens.add_edit_todo

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.candar.todoapp.domain.model.Todo
import com.candar.todoapp.domain.use_case.TodoUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Date

@HiltViewModel
class AddEditTodoViewModel @Inject constructor(
    private val todoUseCases: TodoUseCases, savedStateHandler: SavedStateHandle
) : ViewModel() {
    private val _uiState = MutableStateFlow(AddEditTodoState())
    val uiState = _uiState.asStateFlow()
    private var currentTodo: Todo? = null
    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    init {
        savedStateHandler.get<Int>("todoId")?.let { todoId ->
            viewModelScope.launch {
                try {
                    todoUseCases.getTodo(todoId).also { todo ->
                        currentTodo = todo
                        _uiState.update {
                            it.copy(
                                title = todo.title, description = todo.description, isNew = false
                            )
                        }
                    }
                } catch (e: Exception) {
                }
            }
        }
    }

    fun onEvent(event: AddEditTodoEvent) {
        when (event) {
            is AddEditTodoEvent.EnteredTitle -> {
                _uiState.update { it.copy(title = event.value) }
            }

            is AddEditTodoEvent.EnteredDescription -> {
                _uiState.update { it.copy(description = event.value) }
            }

            is AddEditTodoEvent.SaveTodo -> {
                if (validateTodo()) {
                    viewModelScope.launch {
                        try {
                            if (currentTodo == null) {
                                todoUseCases.addTodo(
                                    Todo(
                                        title = _uiState.value.title,
                                        description = _uiState.value.description
                                    )
                                )
                            } else {
                                todoUseCases.updateTodo(
                                    currentTodo!!.copy(
                                        title = _uiState.value.title,
                                        description = _uiState.value.description,
                                        updateDate = Date()
                                    )
                                )
                            }
                            _eventFlow.emit(UiEvent.SaveNote)
                        } catch (e: Exception) {
                        }
                    }
                }
            }
        }
    }

    private fun validateTodo(): Boolean = !_uiState.value.title.isEmpty()

    sealed class UiEvent {
        object SaveNote : UiEvent()
    }
}