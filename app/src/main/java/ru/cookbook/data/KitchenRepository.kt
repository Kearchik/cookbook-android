package ru.cookbook.data

import com.google.gson.Gson
import ru.cookbook.domain.TodoItem
import ru.cookbook.domain.TodoRepository

class KitchenRepository(json: String) : TodoRepository {
    private var tasks = Gson()
        .fromJson(json, Array<TodoItem>::class.java).toList()

    init {
        require(tasks.distinctBy { it.id }.size == tasks.size)
    }

    override fun getTodos() = tasks

    override fun toggleTodo(id: Int) {
        tasks = tasks.map { task ->
            if (task.id == id) task.copy(isCompleted = !task.isCompleted)
            else task
        }
    }
}
