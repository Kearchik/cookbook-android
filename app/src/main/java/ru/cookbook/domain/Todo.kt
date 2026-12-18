package ru.cookbook.domain

data class TodoItem(
    val id: Int, val title: String, val grams: Int,
    val detail: String, val isCompleted: Boolean
)

interface TodoRepository {
    fun getTodos(): List<TodoItem>
    fun toggleTodo(id: Int)
}

class GetTodosUseCase(private val repository: TodoRepository) {
    operator fun invoke() = repository.getTodos()
}

class ToggleTodoUseCase(private val repository: TodoRepository) {
    operator fun invoke(id: Int) = repository.toggleTodo(id)
}
