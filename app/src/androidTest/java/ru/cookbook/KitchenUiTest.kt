package ru.cookbook

import android.graphics.Bitmap
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Rule
import org.junit.Test
import java.io.File

class KitchenUiTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()

    @Test fun threeTitles() {
        listOf("Чиабатта", "Помидоры", "Моцарелла").forEach {
            ui.onAllNodesWithText(it).onFirst().assertExists()
        }
        shot("home")
    }

    @Test fun checkbox() {
        ui.onNodeWithTag("check1").assertIsOff().performClick().assertIsOn()
        ui.onNodeWithText("Куплено 1 из 3").assertExists()
        shot("done")
    }

    @Test fun roundTrip() {
        ui.onAllNodesWithText("Помидоры").onFirst().performClick()
        ui.onNodeWithText("Продукт 2 из 3").assertExists()
        if (InstrumentationRegistry.getArguments().getString("wide") == "true") {
            ui.onNodeWithTag("check1").assertIsDisplayed()
            ui.onNodeWithText("Продукт 2 из 3").assertIsDisplayed()
        }
        shot("detail")
        ui.onNodeWithText("Назад").performClick()
        ui.onNodeWithTag("check1").assertExists()
    }

    @Test fun catalogScroll() {
        ui.onNodeWithText("Книга рецептов").performScrollTo().performClick()
        ui.onNodeWithTag("catalog").assertExists()
        shot("start")
        ui.onNodeWithText("Брускетта").performClick()
        ui.onNodeWithText("Подрумяньте", substring = true).assertIsDisplayed()
        shot("recipe")
        ui.onNodeWithTag("catalog").performScrollToIndex(8)
        ui.onNodeWithText("Запечённое яблоко").assertIsDisplayed()
        shot("end")
    }

    @Test fun savedCounter() {
        ui.onNodeWithText("Изменить порции").performScrollTo().performClick()
        ui.onNodeWithText("1").assertExists()
        shot("one")
        repeat(2) { ui.onNodeWithText("Добавить порцию").performClick() }
        ui.activityRule.scenario.recreate()
        ui.onNodeWithText("3").assertIsDisplayed()
        ui.onNodeWithText("360 г").assertIsDisplayed()
        shot("three")
    }

    private fun shot(name: String) {
        ui.waitForIdle()
        Thread.sleep(500)
        val inst = InstrumentationRegistry.getInstrumentation()
        val image = inst.uiAutomation.takeScreenshot()
        val dir = inst.targetContext.getExternalFilesDir(null)
        File(dir, "$name.png").outputStream().use {
            image.compress(Bitmap.CompressFormat.PNG, 100, it)
        }
    }
}
