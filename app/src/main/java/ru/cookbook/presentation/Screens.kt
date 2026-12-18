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
            verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Card(shape = CookShapes.large, colors = CardDefaults.cardColors(containerColor = Basil)) {
                Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("РЕЦЕПТ ДНЯ", color = Cream, letterSpacing = 2.sp, fontSize = 11.sp)
                        Text("Брускетта", style = CookType.headlineLarge, color = Color.White, fontSize = 27.sp)
                        Spacer(Modifier.height(6.dp))
                        Text("10 мин  ·  Порций: ${model.portions}", color = Cream, style = CookType.bodyMedium)
                    }
                    Image(painterResource(R.drawable.toast), null, Modifier.size(100.dp))
                }
            }
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("Покупки", style = CookType.titleLarge, modifier = Modifier.weight(1f))
                Text("Куплено $done из ${model.tasks.size}", color = Tomato, style = CookType.labelLarge)
            }
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                model.tasks.forEach { task ->
                    val tint = if (task.isCompleted) Color(0xFFE0EFDE) else Color.White
                    Row(Modifier.fillMaxWidth().background(tint).padding(6.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(task.isCompleted, { model.mark(task.id) }, Modifier.testTag("check${task.id}"),
                            colors = CheckboxDefaults.colors(checkedColor = Basil))
                        Row(Modifier.weight(1f).clickable { open("Details/${task.id}") }.padding(vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Text(task.title, style = CookType.bodyLarge, modifier = Modifier.weight(1f))
                            Text("${task.grams * model.portions} г", color = Basil, style = CookType.labelLarge)
                            Text("   ›  ", color = Tomato, fontSize = 22.sp)
                        }
                    }
                    if (task != model.tasks.last()) HorizontalDivider(color = Cream)
                }
                LinearProgressIndicator(progress = { done.toFloat() / model.tasks.size },
                    modifier = Modifier.fillMaxWidth(), color = Basil, trackColor = Cream)
            }
            Button({ open("Counter") }, Modifier.fillMaxWidth().height(52.dp), shape = CookShapes.medium) {
                Text("Изменить порции")
            }
            OutlinedButton({ open("Catalog") }, Modifier.fillMaxWidth().height(52.dp), shape = CookShapes.medium) {
                Text("Книга рецептов")
            }
        }
        if (wide) Box(Modifier.weight(1f)) { Instruction(selected ?: model.tasks.first(), model.portions) }
    }
}

@Composable
fun Instruction(task: TodoItem, portions: Int) {
    Column(Modifier.verticalScroll(rememberScrollState()).padding(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Card(shape = CookShapes.large, colors = CardDefaults.cardColors(containerColor = Cream)) {
            Column(Modifier.fillMaxWidth().padding(20.dp)) {
                Text("Продукт ${task.id} из 3", color = Tomato, style = CookType.labelLarge)
                Text(task.title, style = CookType.headlineLarge, color = Basil)
                Spacer(Modifier.height(8.dp))
                Text("${task.grams * portions} г  ·  Порций: $portions", style = CookType.bodyLarge)
            }
        }
        Text("Как подготовить", style = CookType.titleLarge)
        Text(task.detail, style = CookType.bodyLarge)
        HorizontalDivider(color = Cream)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(painterResource(R.drawable.toast), null, Modifier.size(72.dp))
            Column(Modifier.padding(start = 16.dp)) {
                Text("Брускетта", style = CookType.titleLarge, color = Basil)
                Text("Закуска  ·  10 минут", style = CookType.bodyMedium)
            }
        }
    }
}

@Composable
fun Counter(model: KitchenModel) {
    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Сколько порций?", style = CookType.headlineLarge)
        Card(shape = CookShapes.large, colors = CardDefaults.cardColors(containerColor = Basil)) {
            Row(Modifier.fillMaxWidth().padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(model.portions.toString(), color = Color.White,
                    style = CookType.headlineLarge.copy(fontSize = 64.sp, lineHeight = 75.sp))
                Column(Modifier.padding(start = 24.dp)) {
                    Text("Брускетта", style = CookType.titleLarge, color = Color.White)
                    Text("Всего ${model.tasks.sumOf { it.grams } * model.portions} г", color = Cream)
                }
            }
        }
        Text("Ингредиенты", style = CookType.titleLarge)
        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            model.tasks.forEach { item ->
                Row(Modifier.fillMaxWidth().padding(16.dp)) {
                    Text(item.title, Modifier.weight(1f))
                    Text("${item.grams * model.portions} г", color = Basil, style = CookType.labelLarge)
                }
            }
        }
        Button({ model.count(model.portions + 1) }, Modifier.fillMaxWidth().height(52.dp),
            enabled = model.portions < 12, shape = CookShapes.medium) { Text("Добавить порцию") }
        TextButton({ model.count(model.portions - 1) }, Modifier.fillMaxWidth(), enabled = model.portions > 1) {
            Text("Убрать порцию")
        }
    }
}
