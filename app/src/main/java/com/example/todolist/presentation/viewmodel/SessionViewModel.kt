package com.example.todolist.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.SessionRepository
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class SessionViewModel(app: Application, private val state: SavedStateHandle) :
    AndroidViewModel(app) {
    private val repository = SessionRepository(TodoJsonDataSource {
        app.assets.open("todos.json").bufferedReader().use { it.readText() }
    })
    private val load = GetTodosUseCase(repository)
    private val toggle = ToggleTodoUseCase(repository)
    private val current = MutableStateFlow<List<TodoItem>>(emptyList())
    val tasks = current.asStateFlow()
    val frames = state.getStateFlow("frames", 0)

    init { viewModelScope.launch { current.value = load() } }

    fun capture() {
        state["frames"] = frames.value + 1
    }

    fun check(id: Int) {
        viewModelScope.launch {
            toggle(id)
            current.value = load()
        }
    }
}
