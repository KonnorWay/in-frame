# В кадре

Планировщик портретной фотосессии на Kotlin и Jetpack Compose. Модуль 3, практические задания 1–8.

<p>
  <img src="screenshots/home.png" width="220" alt="План съёмки">
  <img src="screenshots/places.png" width="220" alt="Локации">
  <img src="screenshots/details.png" width="220" alt="Инструкция к задаче">
</p>

Перед съёмкой откройте «Локации» и выберите подходящий свет. Нажмите на название задачи, чтобы прочитать инструкцию. Флажок меняет готовность без перехода на другой экран. Кнопка «+ Кадр» ведёт ручной подсчёт снимков. Доступ к камере не требуется.

## Сборка

Откройте корень проекта в Android Studio. Используйте JDK 17, Android SDK Platform 35 и Build Tools 35.0.1. Для первого запуска Gradle понадобится интернет. Выберите модуль `app` и устройство с Android 7.0 (API 24) или новее.

```sh
chmod +x gradlew
./gradlew assembleDebug testDebugUnitTest
./gradlew connectedDebugAndroidTest
```

В Windows пропустите строку с `chmod`, вместо `./gradlew` используйте `.\gradlew.bat`. Вторая команда требует подключённого эмулятора или телефона. Файл установки появится в `app/build/outputs/apk/debug/app-debug.apk`.

## Карта заданий

| № | Сценарий | Реализация |
|---|---|---|
| 1 | Прокрутка девяти локаций | [Places.kt](app/src/main/java/com/example/todolist/presentation/ui/screen/Places.kt) |
| 2 | Палитра, шрифт Rubik и скругления | [Тема Material 3](app/src/main/java/com/example/todolist/ui/theme), [шрифт](app/src/main/res/font), [лицензия](OFL.txt) |
| 3 | Сворачивание и поворот экрана | [MainActivity.kt](app/src/main/java/com/example/todolist/MainActivity.kt), фильтр Logcat `tag:FrameLife` |
| 4 | Подсчёт кадров | [SessionViewModel.kt](app/src/main/java/com/example/todolist/presentation/viewmodel/SessionViewModel.kt), [карточка серии](app/src/main/java/com/example/todolist/presentation/ui/component/SessionCard.kt) |
| 5 | Переход к инструкции и возврат | [FrameNav.kt](app/src/main/java/com/example/todolist/navigation/FrameNav.kt), [экран задачи](app/src/main/java/com/example/todolist/presentation/ui/screen/TodoDetailScreen.kt) |
| 6 | Выбор числа колонок | [Классы ширины окна](app/src/main/java/com/example/todolist/navigation/FrameNav.kt), [список](app/src/main/java/com/example/todolist/presentation/ui/screen/TodoListScreen.kt) |
| 7 | Задачи фотосессии | [JSON](app/src/main/assets/todos.json), [Data](app/src/main/java/com/example/todolist/data), [Domain](app/src/main/java/com/example/todolist/domain), [Presentation](app/src/main/java/com/example/todolist/presentation) |
| 8 | Проверки логики и интерфейса | [JUnit](app/src/test/java/com/example/todolist/SessionTest.kt), [Compose UI](app/src/androidTest/java/com/example/todolist/FrameUiTest.kt) |

## Проверка на эмуляторе

Отметьте «Зарядить аккумуляторы». Готовность изменится с 1 до 2 из 6. Трижды нажмите «+ Кадр» и поверните телефон. Значение 3 останется в карточке. В широком окне описание открывается рядом со списком.

![Две колонки](screenshots/landscape.png)

Модель хранит количество кадров в SavedStateHandle. Статусы задач сохраняются в памяти на время работы модели. При новом запуске после остановки процесса приложение снова читает исходный JSON. [Все снимки экрана](screenshots).
