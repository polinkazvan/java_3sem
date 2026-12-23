# Дневник кинокритика

Лабораторная работа №11 — визуальное приложение на Java.

Настольное приложение для ведения личного списка фильмов и сериалов:
что посмотрено, что в планах, оценки и отзывы, статистика просмотров.

## Возможности

- добавление фильмов (длительность) и сериалов (сезоны, серии, длина серии)
- оценка от 1 до 10 и текстовый отзыв, их можно изменить
- сортировка по оценке, названию, году
- статистика: всего / просмотрено / в планах, время просмотра, средняя оценка, любимый жанр
- данные сохраняются в базе SQLite между запусками

## Технологии

- Java 21, Maven
- Swing — интерфейс
- SQLite (sqlite-jdbc) — хранение данных
- Log4j 2 — логирование в консоль и файл `logs/app.log`
- JUnit 5, Mockito — тесты

## Структура

```
src/main/java/org/example/
├── Main.java        — точка входа, сборка слоёв
├── model/           — сущности: Media (абстрактный), Movie, Series, Genre (enum), ValidationException
├── storage/         — работа с БД: MediaRepository (интерфейс), SqliteMediaRepository, MediaFactory, StorageException
├── service/         — бизнес-логика: MediaService, Statistics, SortStrategy (интерфейс) и сортировки
└── view/            — окна: MainWindow, AddMediaDialog, ReviewDialog, StatsDialog
```

## Соответствие требованиям

| Требование                        | Реализация                                                                                                   |
|-----------------------------------|--------------------------------------------------------------------------------------------------------------|
| GUI + 2 диалога                   | Swing: главное окно, диалоги «Добавить», «Оценка», «Статистика»                                              |
| Валидация, ошибки без стектрейсов | проверки в `MediaService`, сообщения через `JOptionPane`, стектрейсы только в лог                            |
| Хранение данных                   | SQLite, файл `movies.db`                                                                                     |
| Инкапсуляция                      | `private` поля, доступ через геттеры                                                                         |
| Наследование                      | `Movie`, `Series` наследуют `Media`                                                                          |
| Полиморфизм                       | `getTotalMinutes()`, `getDetails()`, `getTypeName()` у каждого наследника свои                               |
| Абстрактный класс                 | `Media`                                                                                                      |
| Интерфейсы                        | `MediaRepository`, `SortStrategy`                                                                            |
| enum                              | `Genre`                                                                                                      |
| Слои                              | `model` / `storage` / `service` / `view`                                                                     |
| Паттерны GoF                      | **Strategy** — сортировки, **Factory** — `MediaFactory`                                                      |
| Логирование                       | Log4j 2: консоль (INFO+) и файл (DEBUG+), уровни DEBUG / INFO / WARN / ERROR                                 |
| Тесты                             | 16 тестов (23 запуска) на `MediaService`, `assertThrows`, 2 параметризованных, мок репозитория через Mockito |

## Запуск

**В IntelliJ IDEA:** открыть проект, дождаться загрузки Maven-зависимостей, запустить `Main`.

**Из терминала:**

```bash
mvn compile exec:java -Dexec.mainClass=org.example.Main
```

При первом запуске в корне проекта создаются `movies.db` и `logs/app.log`.

## Тесты

```bash
mvn test
```

Или в IntelliJ: правой кнопкой по `MediaServiceTest` → Run.