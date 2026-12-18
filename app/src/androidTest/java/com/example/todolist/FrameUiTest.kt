package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class FrameUiTest {
    @get:Rule val app = createAndroidComposeRule<MainActivity>()

    @Test fun checkAndReturn() {
        app.onNodeWithTag("check11").performClick().assertIsOn()
        app.onNodeWithText("Готово: 2 из 6").assertExists()
        app.onNodeWithText("Зарядить аккумуляторы").performClick()
        app.onNodeWithText("Выполнено").assertExists()
        if (app.onAllNodesWithText("‹  Назад").fetchSemanticsNodes().isNotEmpty())
            app.onNodeWithText("‹  Назад").performClick()
        app.onNodeWithTag("check11").assertIsOn()
    }

    @Test fun lastLocation() {
        app.onNodeWithText("Локации").performClick()
        app.onNodeWithTag("places").performScrollToIndex(8)
        app.onNodeWithText("Смотровая").assertIsDisplayed()
    }

    @Test fun framesSurviveRecreation() {
        repeat(3) { app.onNodeWithText("+ Кадр").performClick() }
        app.activityRule.scenario.recreate()
        app.onNodeWithText("Кадров: 3").assertExists()
    }
}
