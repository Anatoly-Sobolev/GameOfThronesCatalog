# Каталог персонажей «Игры престолов»

ЛР5 на Compose Multiplatform продолжает каталог из ЛР4. Приложение загружает персонажей из An API of Ice and Fire, сохраняет страницы и просмотренные карточки, тему, язык и избранное. При ширине от 840 dp список и карточка отображаются рядом. В браузере выбранный экран имеет собственный адрес.

[Проверки и скриншоты ЛР5](docs/lab-5/README.md) · [Пояснительная записка по ЛР5 и ЛР6 (PDF)](docs/lab-5/report.pdf) · [Редактируемая записка](docs/lab-5/report.docx)

![Каталог Compose в широком окне](docs/lab-5/screenshots/wide.png)

Каталог загружает по 20 персонажей. Поиск обращается к API по полному имени, например Jon Snow. Из карточки можно открыть отца, если API вернул эту связь.

## Запуск

Команды выполняются из корня проекта. На macOS и Linux замените `.\gradlew.bat` на `./gradlew`.

| Платформа | Команда в PowerShell |
| --- | --- |
| Desktop | `.\gradlew.bat :desktopApp:run` |
| Web / Wasm | `.\gradlew.bat :webApp:wasmJsBrowserDevelopmentRun` |
| Проверка Android без упаковки | `.\gradlew.bat :androidApp:compileDebugKotlin` |
| Проверка версий Web / JS и Wasm | `.\gradlew.bat :webApp:compileKotlinJs :webApp:compileKotlinWasmJs` |
| Проверка ресурсов RU и EN | `python tools/check-strings.py` |

В проверенном окружении Gradle Wrapper запускается на JDK 17, а сборка и приложение Desktop используют Azul JDK 21 из настроек Gradle. Для компиляции Android нужен SDK 37. Android Studio открывает модуль `androidApp`.

## Проверка браузера без сети

```powershell
.\gradlew.bat :webApp:wasmJsBrowserDevelopmentExecutableDistribution
python -m http.server 8080 --bind 127.0.0.1 --directory webApp/build/dist/wasmJs/developmentExecutable
```

Откройте `http://127.0.0.1:8080`, дождитесь списка, отметьте звёздочкой открытого персонажа. В браузере включите Network → Disable cache и Offline. После перезагрузки видны сохранённые список и карточка. Например, адрес `/#/characters/1` открывает первую карточку. В «Избранном» можно скачать JSON с сохранёнными сведениями.

## Устройство

- Общий модуль `shared` описывает контракт `KeyValueStore`. Desktop пишет в файлы в `~/.got-catalog`, Android использует SharedPreferences, Web — localStorage, iOS — NSUserDefaults.
- `CharacterRepositoryImpl` получает данные через Ktor и сохраняет страницы по запросу и номеру. Пустая страница и отсутствие ключа имеют разный смысл. Карточка и необязательная связь с отцом запрашиваются отдельно.
- `Navigator` хранит стек объектов экранов. Для широкого окна Navigation 3 использует сцену `CatalogScene` с двумя панелями. На Web адрес восстанавливает стек после перезагрузки, в том числе при переходах назад и вперёд.
- Тексты интерфейса лежат в `shared/src/commonMain/composeResources`. ViewModel передаёт экрану состояние и обработчик действий.

[Скриншоты ЛР4](docs/lab-4/screenshots) · [Скриншоты ЛР1](docs/lab-1/screenshots) · [Отчёт по ЛР4](docs/lab-4/report.docx) · [Отчёт по ЛР1](docs/lab-1/report.docx)
