package ru.cookbook.presentation

import androidx.compose.runtime.*
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import ru.cookbook.domain.*

class KitchenModel(
    repository: TodoRepository,
    private val saved: SavedStateHandle
) : ViewModel() {
    private val read = GetTodosUseCase(repository)
    private val toggle = ToggleTodoUseCase(repository)

    var tasks by mutableStateOf(read())
        private set

    fun mark(id: Int) {
        toggle(id)
        tasks = read()
    }

    var portions by mutableIntStateOf(saved["portions"] ?: 1)
        private set

    fun count(value: Int) {
        portions = value.coerceIn(1, 12)
        saved["portions"] = portions
    }
}
