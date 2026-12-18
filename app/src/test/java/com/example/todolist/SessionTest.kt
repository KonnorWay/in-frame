package com.example.todolist

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.SessionRepository
import com.example.todolist.domain.usecase.*
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import java.io.File

class SessionTest {
    private val source = TodoJsonDataSource { File("src/main/assets/todos.json").readText() }
    private val repo = SessionRepository(source)
    private val read = GetTodosUseCase(repo)
    private val toggle = ToggleTodoUseCase(repo)

    @Test fun initialPlan() = runBlocking {
        assertEquals(6, read().size)
        assertEquals(listOf(13), read().filter { it.isCompleted }.map { it.id })
    }

    @Test fun onlyOneChange() = runBlocking {
        val before = read()
        toggle(12)
        val after = read()
        assertTrue(after.single { it.id == 12 }.isCompleted)
        assertEquals(before.filterNot { it.id == 12 }, after.filterNot { it.id == 12 })
    }

    @Test fun reversible() = runBlocking {
        val before = read()
        toggle(11)
        toggle(11)
        assertEquals(before, read())
    }

    @Test fun missingId() = runBlocking {
        val before = read()
        toggle(-1)
        assertEquals(before, read())
    }

    @Test(expected = IllegalArgumentException::class)
    fun duplicateIds() {
        val entry = """{"id":1,"title":"Кадр","description":"Дубль","isCompleted":false}"""
        TodoJsonDataSource { "[$entry,$entry]" }.load()
    }
}
