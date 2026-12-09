# Вычислитель отличий (Java)

[![CI](https://github.com/A-Brusnitsyn/java-project-71/actions/workflows/build.yml/badge.svg)](https://github.com/A-Brusnitsyn/java-project-71/actions/workflows/build.yml)
[![hexlet-check](https://github.com/A-Brusnitsyn/java-project-71/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/A-Brusnitsyn/java-project-71/actions)

Консольная утилита, которая сравнивает два файла JSON или YAML по ключам первого уровня и выводит разницу в трёх форматах. Вы разбираете аргументы командной строки через picocli, читаете оба формата через Jackson и выносите каждый формат вывода в свой класс. Тесты на JUnit вы пишете сами, а сборка в GitHub Actions проверяет стиль и порог покрытия.

Учебный проект Хекслета: https://ru.hexlet.io/programs/java
Как это должно работать: https://asciinema.org/a/NFIQgLVMu1ymFsqg4ESeOQeXi

## Стек

- Java

## Установка

<!-- Опишите установку: клонирование, зависимости, переменные окружения -->

```bash
git clone https://github.com/A-Brusnitsyn/java-project-71.git
cd java-project-71
```

## Использование

Сборка проекта
```bash
./gradlew build
```
Запуск через Gradle
Аргументы передаются после --:

```bash
# С форматированием stylish (по умолчанию)
./gradlew run --args="file1.json file2.json"

# Явный формат stylish
./gradlew run --args="file1.json file2.json -f stylish"

# Plain-формат
./gradlew run --args="file1.yml file2.yml -f plain"

# JSON-формат
./gradlew run --args="file1.json file2.json -f json"
```

## Asciinema
https://asciinema.org/a/5wn4O6opOqKd6bLX - JSON parse
https://asciinema.org/a/GArTkKCIm9MX8mG5 - YML parse
https://asciinema.org/a/hKrfLYXEzr0IhAWf - Stylish
https://asciinema.org/a/Igwhyw3AKz5B0jfc - Plain format
https://asciinema.org/a/kJAHNJ8cIECxrhCJ - JSON format
---

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

## О Хекслете

[Хекслет](https://ru.hexlet.io/) — школа программирования: авторские программы обучения с практикой, поддержкой наставников и реальными проектами, которые остаются в резюме. Этот репозиторий — один из таких проектов.


