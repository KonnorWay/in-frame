package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.todolist.R

data class Place(val title: String, val hint: String, val art: Int)

val places = listOf(
    Place("Набережная", "Снимайте против света за час до заката.", R.drawable.place1),
    Place("Оранжерея", "Поставьте модель у матового стекла.", R.drawable.place2),
    Place("Старый двор", "Используйте арку как рамку для портрета.", R.drawable.place3),
    Place("Лестница", "Ведите взгляд по диагонали перил.", R.drawable.place4),
    Place("Парк", "Ищите ровную тень без светлых пятен.", R.drawable.place5),
    Place("Галерея", "Выстройте кадр по оси колоннады.", R.drawable.place6),
    Place("Терраса", "Оставьте над головой полоску неба.", R.drawable.place7),
    Place("Витрина", "Поймайте отражение улицы в стекле.", R.drawable.place8),
    Place("Смотровая", "Отделите силуэт от линии горизонта.", R.drawable.place9)
)

@Composable
fun Places(back: () -> Unit) {
    Column(Modifier.padding(horizontal = 16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Локации", Modifier.weight(1f), style = MaterialTheme.typography.headlineSmall)
            TextButton(back) { Text("‹  Назад") }
        }
        LazyColumn(Modifier.testTag("places"), verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 8.dp)) {
            items(places, key = { it.art }) { place ->
                Card(colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color(0xFFEDF3F0))) {
                    Row(Modifier.fillMaxWidth().padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Image(painterResource(place.art), null,
                            Modifier.size(74.dp).clip(MaterialTheme.shapes.small))
                        Column(Modifier.padding(start = 12.dp)) {
                            Text(place.title, style = MaterialTheme.typography.titleMedium)
                            Text(place.hint, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
