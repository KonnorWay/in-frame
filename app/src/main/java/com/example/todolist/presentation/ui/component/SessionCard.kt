package com.example.todolist.presentation.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.*
import com.example.todolist.R

@Composable
fun SessionCard(frames: Int, capture: () -> Unit, places: () -> Unit) {
    Card(shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color(0xFF103C39),
            contentColor = Color.White)) {
        Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("ПОРТРЕТ  /  СЕРИЯ 01", style = MaterialTheme.typography.labelSmall,
                        letterSpacing = 1.sp, color = Color(0xFFFBC99C))
                    Text("Кадров: $frames", style = MaterialTheme.typography.headlineSmall)
                }
                Image(painterResource(R.drawable.camera), null, Modifier.size(48.dp))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(capture, Modifier.weight(1f), contentPadding = PaddingValues(4.dp),
                    colors = ButtonDefaults.buttonColors(Color(0xFFFFC897), Color(0xFF382110))) {
                    Text("+ Кадр")
                }
                FilledTonalButton(places, Modifier.weight(1f), contentPadding = PaddingValues(4.dp)) {
                    Text("Локации")
                }
            }
        }
    }
}
