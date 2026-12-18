package ru.cookbook

import java.io.File
import org.junit.Assert.*
import org.junit.Test
import ru.cookbook.data.KitchenRepository
import ru.cookbook.domain.*

class KitchenTest {
    private val repo = KitchenRepository(File("src/main/assets/todos.json").readText())
    private val get = GetTodosUseCase(repo)
    private val toggle = ToggleTodoUseCase(repo)

    @Test fun loadThreeTasks() {
        assertEquals(3, get().size)
    }

    @Test fun toggleOnlySelectedTask() {
        val before = get()
        toggle(1)
        assertTrue(get().first().isCompleted)
        assertEquals(before.drop(1), get().drop(1))
        toggle(1)
        assertEquals(before, get())
    }
}
