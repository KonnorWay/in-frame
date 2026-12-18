package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.todolist.R
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(task: TodoItem, modifier: Modifier, check: (Int) -> Unit,
                     back: (() -> Unit)? = null) {
    LazyColumn(modifier, contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (back != null) item { TextButton(back) { Text("‹  Назад") } }
        item {
            Image(painterResource(R.drawable.place1), null,
                Modifier.fillMaxWidth().height(100.dp))
        }
        item { Text(task.title, style = MaterialTheme.typography.headlineSmall) }
        item { Text(task.description, style = MaterialTheme.typography.bodyLarge) }
        item {
            FilterChip(task.isCompleted, { check(task.id) },
                label = { Text(if (task.isCompleted) "Выполнено" else "В работе") })
        }
    }
}
