package ru.cookbook.presentation

import androidx.compose.foundation.*
import androidx.compose.ui.res.painterResource
import ru.cookbook.R
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.*
import ru.cookbook.domain.TodoItem

@Composable
fun KitchenNav(model: KitchenModel, width: WindowWidthSizeClass) {
    val nav = rememberNavController()
    val wide = when (width) {
        WindowWidthSizeClass.Compact -> false
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> true
        else -> false
    }
    Surface(Modifier.fillMaxSize(), color = Paper, contentColor = Palette.onBackground) {
        Column(Modifier.padding(horizontal = 20.dp)) {
            val route = nav.currentBackStackEntryAsState().value?.destination?.route
            Row(Modifier.fillMaxWidth().height(58.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("CookBook", color = Tomato, style = CookType.titleLarge)
                Spacer(Modifier.weight(1f))
                if (route != "Home") TextButton(onClick = { nav.popBackStack() }) { Text("Назад") }
            }
            NavHost(nav, startDestination = "Home") {
                composable("Home") {
                    Plan(model, wide, null) { nav.navigate(it) }
                }
                composable("Details/{id}") { entry ->
                    val task = model.tasks.first { it.id.toString() == entry.arguments?.getString("id") }
                    if (wide) Plan(model, true, task) {
                        nav.navigate(it) { popUpTo("Home") }
                    } else Instruction(task, model.portions)
                }
                composable("Catalog") { Catalog() }
                composable("Counter") { Counter(model) }
            }
        }
    }
}

@Composable
fun Plan(model: KitchenModel, wide: Boolean, selected: TodoItem?, open: (String) -> Unit) {
    val done = model.tasks.count { it.isCompleted }
    Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Card(colors = CardDefaults.cardColors(containerColor = Cream)) {
                Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Image(painterResource(R.drawable.toast), null, Modifier.size(84.dp))
                    Column(Modifier.padding(start = 12.dp)) {
                        Text("Брускетта", style = CookType.headlineLarge, color = Basil)
                        Text("10 мин  ·  Порций: ${model.portions}")
                    }
                }
            }
            Text("Куплено $done из ${model.tasks.size}", color = Tomato)
            LinearProgressIndicator(progress = { done.toFloat() / model.tasks.size }, modifier = Modifier.fillMaxWidth())
            model.tasks.forEach { task ->
                Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(task.isCompleted, { model.mark(task.id) }, Modifier.testTag("check${task.id}"))
                        Column(Modifier.weight(1f).clickable { open("Details/${task.id}") }.padding(8.dp)) {
                            Text(task.title, style = CookType.titleLarge)
                            Text("${task.grams * model.portions} г", style = CookType.bodyMedium, color = Palette.onSurfaceVariant)
                        }
                        Text("›  ", color = Tomato, fontSize = 26.sp)
                    }
                }
            }
            Button({ open("Counter") }, Modifier.fillMaxWidth().height(52.dp)) { Text("Изменить порции") }
            OutlinedButton({ open("Catalog") }, Modifier.fillMaxWidth().height(52.dp)) { Text("Книга рецептов") }
        }
        if (wide) Box(Modifier.weight(1f)) { Instruction(selected ?: model.tasks.first(), model.portions) }
    }
}

@Composable
fun Instruction(task: TodoItem, portions: Int) {
    Column(Modifier.verticalScroll(rememberScrollState()).padding(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Продукт ${task.id} из 3", color = Tomato)
        Text(task.title, style = CookType.headlineLarge)
        Text("${task.grams * portions} г  ·  Порций: $portions", color = Tomato)
        Card { Text(task.detail, Modifier.padding(22.dp), style = CookType.bodyLarge) }
    }
}

@Composable
fun Counter(model: KitchenModel) {
    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Сколько порций?", style = CookType.headlineLarge)
        Text(model.portions.toString(), color = Tomato,
            style = CookType.headlineLarge.copy(fontSize = 76.sp, lineHeight = 95.sp))
        Card(Modifier.fillMaxWidth()) {
            model.tasks.forEach { item ->
                Row(Modifier.fillMaxWidth().padding(16.dp)) {
                    Text(item.title, Modifier.weight(1f))
                    Text("${item.grams * model.portions} г", color = Basil)
                }
            }
        }
        Spacer(Modifier.height(20.dp))
        Button({ model.count(model.portions + 1) }, Modifier.fillMaxWidth().height(52.dp),
            enabled = model.portions < 12) { Text("Добавить порцию") }
        TextButton({ model.count(model.portions - 1) }, enabled = model.portions > 1) {
            Text("Убрать порцию")
        }
    }
}
