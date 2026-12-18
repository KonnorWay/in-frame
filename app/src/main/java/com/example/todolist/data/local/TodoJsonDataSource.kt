package com.example.todolist.data.local

import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson

class TodoJsonDataSource(private val readJson: () -> String) {
    fun load(): List<TodoItemDto> {
        val records = Gson().fromJson(readJson(), Array<TodoItemDto>::class.java)
        require(records.map { it.id }.distinct().size == records.size) {
            "Идентификаторы задач должны быть уникальными"
        }
        require(records.all { it.title.isNotBlank() && it.description.isNotBlank() })
        return records.toList()
    }
}
