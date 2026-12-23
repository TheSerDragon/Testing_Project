# Testing_Project

Автотесты на Java и TestNG:

- веб-тесты сайта [Яндекс Погода](https://yandex.ru/pogoda) (Selenium WebDriver, Page Object);
- мобильные тесты Android-приложения Wikipedia (Appium).

## Окружение

| Инструмент | Требуется | Проверено на |
|---|---|---|
| ОС | — | Windows 11 |
| JDK | 11 или выше | Corretto 23.0.2 |
| IDE или Maven | IntelliJ IDEA либо Maven 3.8+ | IntelliJ IDEA 2025.2.1 |
| Браузер | Chrome (по умолчанию), Firefox, Edge | Chrome 159 |
| Node.js и Appium | Appium с драйвером UiAutomator2 | Appium 4.1.0, uiautomator2 10.8.8 |
| Android | эмулятор или устройство | Pixel 7a, Android 17 |
| Приложение | Wikipedia Alpha (`org.wikipedia.alpha`), язык английский | APK из релиза `app-v1` |

Библиотеки подключаются через Maven: Selenium 4.20.0, Appium Java Client 9.2.2, TestNG 7.9.0, WebDriverManager 5.7.0.

## Структура

```
src/test/java/ru/mifi/testing/
├── utils/      Config
├── web/        base, pages, tests
└── mobile/     base, pages, tests
src/test/resources/
├── web-test.properties
└── mobile-test.properties
testng-web.xml
testng-mobile.xml
```

## Клонирование

```bash
git clone https://github.com/TheSerDragon/Testing_Project.git
cd Testing_Project
```

## Веб-тесты

В IDE: правой кнопкой по `testng-web.xml` → Run.

Через Maven:

```bash
mvn clean test
mvn clean test "-Dbrowser=firefox" "-Dheadless=true"
```

| Класс | Сценарии | Запусков |
|---|---|---|
| MainPageTest | открытие главной страницы, отображение основных элементов | 2 |
| CityPageTest | страницы погоды трёх городов (DataProvider) | 3 |
| NavigationTest | переход на карту осадков через меню | 1 |

Если Яндекс показывает капчу, тест завершается с соответствующим сообщением: повторите запуск позже. Окна браузера во время тестов закрывать нельзя.

## Мобильные тесты

### 1. Подготовка (один раз)

1. Установить [Node.js](https://nodejs.org), затем Appium и драйвер:
   ```bash
   npm i -g appium
   appium driver install uiautomator2
   ```
2. Установить [Android Studio](https://developer.android.com/studio) и создать эмулятор в Device Manager (проверено на Pixel 7a, Android 17).
3. Задать переменные окружения `ANDROID_HOME` (путь к Android SDK) и `JAVA_HOME` (путь к JDK). В PowerShell:
   ```powershell
   setx ANDROID_HOME "$env:LOCALAPPDATA\Android\Sdk"
   setx JAVA_HOME "C:\путь\к\jdk"
   ```
   После `setx` нужно открыть новое окно терминала.

### 2. Установка приложения

Запустить эмулятор и скачать APK из [релиза app-v1](https://github.com/TheSerDragon/Testing_Project/releases/tag/app-v1). Установить:

```powershell
& "$env:ANDROID_HOME\platform-tools\adb.exe" install -r путь\к\wikipedia-alpha.apk
```

На других сборках Wikipedia Alpha интерфейс может отличаться, и тесты могут не пройти.

### 3. Запуск

1. Эмулятор запущен, в нём есть интернет, `adb devices` показывает `emulator-5554`.
2. В отдельном окне запустить сервер и не закрывать его (в PowerShell — `appium.cmd`):
   ```bash
   appium
   ```
3. В IDE: правой кнопкой по `testng-mobile.xml` → Run. Либо через Maven:
   ```bash
   mvn clean test "-Dsuite=testng-mobile.xml"
   ```

Другое имя эмулятора задаётся в `mobile-test.properties` или параметром `-Dmobile.deviceName=emulator-5556`.

| Класс | Сценарии | Запусков |
|---|---|---|
| AppLaunchTest | прохождение приветствия и открытие главного экрана | 1 |
| SearchTest | поиск по запросам Java, Selenium, Android (DataProvider) | 3 |
| ArticleTest | заголовок статьи и наличие разделов в оглавлении | 2 |

Текст статьи отображается в WebView и в release-сборке недоступен для автоматизации, поэтому заголовок и разделы проверяются по оглавлению (кнопка Contents).

## Отчёты

При запуске через Maven: `target/surefire-reports/index.html`. При запуске из IDE результаты видны в окне Run.

## Типичные проблемы

| Сообщение | Решение |
|---|---|
| `ConnectException` | не запущен Appium Server |
| `Neither ANDROID_HOME nor ANDROID_SDK_ROOT` | задать переменную и перезапустить Appium из нового окна |
| `Could not find a connected Android device` | запустить эмулятор, проверить `adb devices` |
| поиск не даёт результатов | проверить интернет на эмуляторе |
