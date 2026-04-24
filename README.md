# 💬 Клиент-серверное приложение KMP

Простое приложение для обмена текстовыми сообщениями в реальном времени через WebSocket.

## 📦 Функциональность

### 🖥 Сервер

* Обрабатывает WebSocket-подключения.
* Принимает сообщения от клиентов.
* Рассылает сообщения всем подключённым клиентам (**broadcast**).
* Логирует сообщения в консоль:

  ```
  [12.04 15:30] clientId: Привет всем!
  ```

### 💻 Клиент (Compose Desktop)

* Подключение к серверу по IP и порту.
* Отображение статуса соединения
* Отправка сообщений.
* Отключение от сервера.
* Отображение списка сообщений (время + отправитель).
* Уникальный `clientId` (UUID) для каждого клиента.

---

## 🏗 Архитектура проекта

```text
ClientServerApp/
│
├── 📦 client/                         # Клиентское приложение
│   │
│   ├── data/                          # Data layer
│   │   ├── network/                   # WebSocket клиент
│   │   └── repository/                # Реализация репозиториев
│   │
│   ├── domain/                        # Domain layer
│   │   ├── repository/                # Интерфейсы
│   │   └── usecase/                   # Бизнес-логика
│   │
│   ├── presentation/                  # UI (MVVM)
│   │   ├── components/                # UI-компоненты
│   │   ├── screen/                    # Экраны
│   │   └── vm/
│   │       └── state/                 # Состояния (StateFlow)
│   │
│   └── di/                            # Dependency Injection
│
├── 🖥 server/                         # Серверное приложение
│   │
│   ├── data/                          # Data layer
│   │   └── repository/                # Хранилище сообщений
│   │
│   ├── domain/                        # Бизнес-логика
│   │   └── usecase/                   # Обработка сообщений
│   │
│   ├── network/                       # WebSocket обработка
│   ├── service/                       # Сервисный слой
│   ├── session/                       # Управление сессиями
│   └── di/                            # Dependency Injection
│
├── 🔗 shared/                         # Общий модуль (KMP)
│   │
│   ├── data/                          # DTO + мапперы
│   │   ├── dto/
│   │   └── mapper/
│   │
│   ├── domain/                        # Общие модели
│   │   └── model/
│   │
│   └── utils/                         # Утилиты
```


### 🔧 Технологии

| Область       | Технология                        |
| ------------- | --------------------------------- |
| Язык          | Kotlin Multiplatform              |
| Асинхронность | Coroutines + Flow                 |
| Сеть          | Ktor (Client + Server, WebSocket) |
| Сериализация  | kotlinx.serialization             |
| UI            | Compose Desktop                   |
| DI            | Ручной (модули/синглтоны)         |


## 🚀 Запуск приложения

### 1. Клонирование

```bash
git clone https://github.com/Bphoenix134/ClientServerApp.git
cd ClientServerApp
```

---

### 2. Запуск сервера

```bash
./gradlew :server:run
```

Или через IDE:

* `server/src/main/kotlin/server/Server.kt`

После запуска:

```
ws://127.0.0.1:8080/chat
```

---

### 3. Запуск клиента

```bash
./gradlew :client:run
```

Или через IDE:

* `client/src/main/kotlin/client/presentation/Main.kt`

---

## 🔄 Формат обмена данными (JSON)

```json
{
  "timestamp": 1712824500000,
  "message": "Hello, World!",
  "clientId": "550e8400-e29b-41d4-a716-446655440000"
}
```

**Поля:**

* `timestamp` — время (Unix, ms)
* `message` — текст
* `clientId` — идентификатор клиента

---

## 📚 Дополнительные возможности

* ✅ Уникальный `clientId`
* ✅ Статус соединения в UI
* ✅ Переподключение
* ✅ Compose Desktop UI