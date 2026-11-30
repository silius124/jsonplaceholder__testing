# API JsonPlaceholder Test Automation Framework

Автоматизированные тесты для проверки ключевого функционала

---

## Стек
* **Язык:** Java 27
* **Сборка:** Maven
* **Тестовый движок:** JUnit 6
* **API-автоматизация:** REST Assured
* **Отчетность:** Allure Report
* **Дополнительно:** Lombok, Jackson

---

## Структура проекта
src
├── main/java/com/jsonplaceholder/project
└── test
├── java/com/jsonplaceholder/project
│   ├── api/         # Спецификации и эндпоинты для REST Assured
│   ├── models/       # POJO модели для сериализации/десериализации JSON
│   └── tests/       # Тестовые сценарии (UI и API)
└── resources/       # Конфигурационные файлы (.properties), тестовые данные


## Покрытие тестами

### API-тесты:
* [x] CRUD-операции для сущности User
* [x] Валидация JSON схемы ответа
* [x] Проверка статус кодов в заголовках при передаче невалидных данных

---

## Запуск тестов

### Предварительные требования
* Установленная **JDK 17+**
* Установленный **Maven**


### Команды для запуска

1. **Клонировать репозиторий:**
   ```bash
   git clone https://github.com
   cd ваш-репозиторий
   ```

2. **Запустить все тесты:**
   ```bash
   mvn clean test
   ```
   
---

## Контакты
* **Автор:** Холопкин Данил
* **Telegram:** [@silius24](https://t.me/silius24)