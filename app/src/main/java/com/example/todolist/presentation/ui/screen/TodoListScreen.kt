package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.component.SessionCard

@Composable
fun TodoListScreen(tasks: List<TodoItem>, frames: Int, capture: () -> Unit,
                   check: (Int) -> Unit, onOpen: (Int) -> Unit, onPlaces: () -> Unit,
                   modifier: Modifier, highlight: Int?) {
    val done = tasks.count { it.isCompleted }
    val colors = MaterialTheme.colorScheme
    LazyColumn(modifier.testTag("tasks"), contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { Text("В кадре", style = MaterialTheme.typography.headlineLarge) }
        item { SessionCard(frames, capture, onPlaces) }
        item {
            Row(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                Text("Подготовка", Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                Text("Готово: $done из ${tasks.size}", color = colors.primary,
                    style = MaterialTheme.typography.bodyMedium)
            }
        }
        items(tasks, key = { it.id }) { task ->
            val fill = if (task.id == highlight) colors.secondaryContainer
                else androidx.compose.ui.graphics.Color(0xFFEDF3F0)
            Card(onClick = { onOpen(task.id) },
                colors = CardDefaults.cardColors(containerColor = fill)) {
                Row(Modifier.fillMaxWidth().padding(4.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(task.isCompleted, { check(task.id) }, Modifier.testTag("check${task.id}"))
                    Text(task.title, Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                    Text("›", Modifier.padding(end = 14.dp), color = colors.primary,
                        style = MaterialTheme.typography.headlineSmall)
                }
            }
        }
    }
}
