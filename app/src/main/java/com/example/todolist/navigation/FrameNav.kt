package com.example.todolist.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.todolist.presentation.ui.screen.*
import com.example.todolist.presentation.viewmodel.SessionViewModel

@Composable
fun FrameNav(width: WindowWidthSizeClass, model: SessionViewModel = viewModel()) {
    val nav = rememberNavController()
    val tasks by model.tasks.collectAsState()
    val frames by model.frames.collectAsState()
    var selected by rememberSaveable { mutableIntStateOf(11) }
    val wide = when (width) {
        WindowWidthSizeClass.Compact -> false
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> true
        else -> false
    }
    val task = tasks.find { it.id == selected }
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        NavHost(nav, "Home", Modifier.safeDrawingPadding()) {
            composable("Home") {
                Row(Modifier.fillMaxSize()) {
                    TodoListScreen(tasks, frames, model::capture, model::check,
                        onOpen = { id ->
                            selected = id
                            if (!wide) nav.navigate("Details")
                        },
                        onPlaces = { nav.navigate("Places") },
                        modifier = Modifier.weight(1f),
                        highlight = if (wide) selected else null)
                    if (wide && task != null) {
                        VerticalDivider()
                        TodoDetailScreen(task, Modifier.weight(1f), model::check)
                    }
                }
            }
            composable("Details") {
                if (task != null) TodoDetailScreen(task, Modifier.fillMaxSize(),
                    model::check, back = { nav.popBackStack() })
            }
            composable("Places") { Places { nav.popBackStack() } }
        }
    }
}
