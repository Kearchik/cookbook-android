# CookBook · Кулинарная книга

Учебное Android-приложение на Kotlin и Jetpack Compose. На главном экране — список покупок для брускетты. Нажмите на продукт, чтобы прочитать совет по подготовке, или поставьте флажок, чтобы отметить покупку.

«Изменить порции» пересчитывает массу трёх продуктов для 1–12 порций. Например, на три порции нужны 240 г чиабатты, 360 г помидоров и 180 г моцареллы. Количество порций сохраняется при повороте. Отметки хранятся в памяти текущего сеанса.

«Книга рецептов» содержит девять блюд. Коснитесь карточки, чтобы раскрыть или скрыть инструкцию. Список покупок и расчёт порций относятся к брускетте.

## Сборка

Откройте корневую папку в Android Studio. Требуются JDK 17, Android SDK 34 и Android 8.0 или новее для запуска.

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
./gradlew connectedDebugAndroidTest
```

## Проверка на эмуляторе

Для автоматической проверки нужен запущенный тестовый эмулятор Android 14 с доступом через adb. После сборки выполните команды ниже. Сценарий меняет разрешение, плотность и ориентацию экрана, поэтому используйте отдельное виртуальное устройство.

```sh
./gradlew assembleDebug assembleDebugAndroidTest
bash capture.sh
```

Сценарий сохраняет снимки экрана, журнал CookLifecycle и протоколы проверок в каталоге results. Для модульных тестов отчёт JUnit находится в app/build/test-results/testDebugUnitTest.

## Структура

- [Data](app/src/main/java/ru/cookbook/data) — чтение [JSON](app/src/main/assets/todos.json) и обновление статуса.
- [Domain](app/src/main/java/ru/cookbook/domain) — модель покупки, контракт репозитория и операции над списком.
- [Presentation](app/src/main/java/ru/cookbook/presentation) — экраны, навигация, тема и KitchenModel.
- [JUnit](app/src/test/java/ru/cookbook) и [Compose UI](app/src/androidTest/java/ru/cookbook) — автоматические тесты.

Шрифт Manrope используется по [SIL Open Font License](OFL.txt).
