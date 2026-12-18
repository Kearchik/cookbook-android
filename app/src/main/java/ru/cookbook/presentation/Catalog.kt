package ru.cookbook.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import ru.cookbook.R

data class Recipe(val title: String, val description: String, val image: Int, val steps: String)

val recipes = listOf(
    Recipe("Брускетта", "10 мин · Чиабатта, помидоры и сыр", R.drawable.toast,
        "Подрумяньте ломтики чиабатты. Сверху выложите кубики помидоров и кусочки моцареллы."),
    Recipe("Тыквенный суп", "35 мин · Тыква, морковь и сливки", R.drawable.soup,
        "Нарежьте тыкву и морковь. Залейте водой, отварите до мягкости, добавьте сливки и измельчите блендером."),
    Recipe("Паста с томатами", "20 мин · Спагетти и базилик", R.drawable.pasta,
        "Отварите спагетти. Потушите томаты на сковороде, добавьте пасту, немного воды от варки и свежий базилик."),
    Recipe("Греческий салат", "15 мин · Овощи, фета и оливки", R.drawable.salad,
        "Нарежьте огурцы, перец и помидоры. Добавьте фету, оливки и оливковое масло."),
    Recipe("Панкейки", "25 мин · Ягоды и мёд", R.drawable.pancakes,
        "Смешайте яйцо, стакан молока и стакан муки с чайной ложкой разрыхлителя. Выпекайте с двух сторон до готовности. Добавьте ягоды и мёд."),
    Recipe("Овсяная каша", "12 мин · Банан и ягоды", R.drawable.oats,
        "Сварите хлопья в молоке по инструкции на упаковке. Добавьте ломтики банана и ягоды."),
    Recipe("Маргарита", "25 мин · Томаты и моцарелла", R.drawable.pizza,
        "Смажьте готовую основу томатным соусом. Разложите сыр и томаты, запеките до расплавления сыра. Добавьте базилик."),
    Recipe("Рис с овощами", "30 мин · Морковь и горошек", R.drawable.rice,
        "Отварите рис. Обжарьте морковь и горошек до мягкости, добавьте рис и прогрейте всё вместе."),
    Recipe("Запечённое яблоко", "25 мин · Корица и мёд", R.drawable.apple,
        "Удалите сердцевину яблока, добавьте корицу. Запекайте при 180 °C до мягкости. Перед подачей полейте мёдом.")
)

@Composable
fun Catalog() {
    var expanded by remember { mutableStateOf<Recipe?>(null) }
    LazyColumn(Modifier.testTag("catalog"), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items(recipes, key = { it.title }) { recipe ->
            Card(onClick = { expanded = if (expanded == recipe) null else recipe }) {
                Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Image(painterResource(recipe.image), null, Modifier.size(78.dp))
                    Column(Modifier.padding(start = 16.dp)) {
                        Text(recipe.title, style = CookType.titleLarge, color = Basil)
                        Text(recipe.description, style = CookType.bodyMedium)
                    }
                }
                if (expanded == recipe) {
                    Text(recipe.steps, Modifier.padding(16.dp), style = CookType.bodyLarge)
                }
            }
        }
    }
}
