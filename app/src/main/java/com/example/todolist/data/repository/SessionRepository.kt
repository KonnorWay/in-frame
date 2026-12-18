package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository

class SessionRepository(source: TodoJsonDataSource) : TodoRepository {
    private var tasks = source.load().map {
        TodoItem(it.id, it.title, it.description, it.isCompleted)
    }

    override suspend fun getTodos() = tasks.toList()

    override suspend fun toggleTodo(id: Int) {
        tasks = tasks.map { task ->
            if (task.id == id) task.copy(isCompleted = !task.isCompleted)
            else task
        }
    }
}
