# Timepad Integration Service

Сервис для интеграции с платформой Timepad, предоставляющий API для управления мероприятиями, заказами билетов, пользователями и обработки вебхуков. Поддерживает асинхронную обработку, предзаполнение данных пользователя при создании ссылок на оформление заказов и локальное хранение истории заказов.

## Возможности

- Создание ссылок на заказ - генерация ссылок на оформление билетов на Timepad с предзаполнением данных пользователя (имя, фамилия, email, телефон, промокоды).
- Управление пользователями - CRUD операции с пользователями (создание, удаление, получение списка, получение по ID).
- Проксирование API Timepad - получение событий и управление заказами через единый API.
- Обработка вебхуков - асинхронная обработка вебхуков от Timepad с валидацией подписи HMAC-SHA1.
- Локальное хранение заказов - сохранение истории заказов в PostgreSQL с поддержкой обновления статусов.
- Статусная модель заказов - гибкая система статусов с валидацией переходов (PENDING → OK → PAID и т.д.).
- Получение ссылок на оплату - получение актуальной ссылки на оплату по ID заказа.
- Swagger UI - интерактивная документация API.
- Docker-поддержка - готовые контейнеры для PostgreSQL и самого сервиса.

## Технологии

- Язык: Kotlin 2.2.21
- Фреймворк: Spring Boot 4.0.3 (Web MVC, Data JPA, Validation)
- База данных: PostgreSQL 17
- ORM: Hibernate через Spring Data JPA
- API документация: Springdoc OpenAPI (Swagger)
- HTTP-клиент: RestClient (синхронный) с перехватчиками для логирования
- Асинхронность: ThreadPoolTaskExecutor для обработки вебхуков
- JSON: Jackson (ObjectMapper)
- Сборка: Gradle (Kotlin DSL)
- Контейнеризация: Docker + Docker Compose
- Тестирование: JUnit 5, MockK, Instancio, H2

## Установка и запуск

### Требования

- Java 24+
- Docker и Docker Compose
- Gradle (или использовать wrapper)

### Локальный запуск (без Docker)

Клонируем репозиторий:

```bash
git clone https://github.com/Lek232/timepad-integration-service.git
cd timepad-integration-service
```

Настраиваем переменные окружения:

```bash
cp example.env .env
# Отредактировать .env, указав свои значения
```

Создаём базу данных PostgreSQL вручную:

```bash
createdb -U postgres timepadDb
```

Сборка и запуск:

```bash
./gradlew bootJar
java -jar build/libs/*.jar
```

### Запуск через Docker Compose (рекомендуется)

```bash
docker-compose up --build
```

После запуска:

- Сервис доступен по адресу: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html
- PostgreSQL: localhost:5432 (логин/пароль: postgres/1234)

## Конфигурация

Все настройки задаются в application.yaml или через переменные окружения.

Основные параметры:

```yaml
spring:
  datasource:
    url: ${DB_URL:jdbc:postgresql://localhost:5432/timepadDb}
    username: ${DB_USERNAME:postgres}
    password: ${DB_PASSWORD:1234}

timepad:
  connection:
    baseUrl: https://api.timepad.ru
    token: ${TIMEPAD_TOKEN}
  webhooks:
    orderSecretPhrase: ${TIMEPAD_ORDER_SECRET}
  query-param:
    organizationId: ${ORGANIZATION_ID}
```

## Структура проекта

```
src/
├── main/
│   ├── kotlin/com/dtech/timepadintegrationservice/
│   │   ├── component/          # HTTP-клиенты, обработчики ошибок, вебхуки
│   │   ├── configuration/      # Конфигурации Spring
│   │   ├── controller/         # REST-контроллеры
│   │   ├── model/              # DTO, Entity, Enum'ы
│   │   ├── repository/         # JPA репозитории
│   │   └── service/            # Бизнес-логика, мапперы, апдейтеры
│   └── resources/
│       ├── application.yml     # Основной конфиг
│       ├── application-docker.yml
│       └── application-test.yml
├── test/                       # Тесты
├── build.gradle.kts
├── docker-compose.yaml
├── Dockerfile
└── example.env
```

## API Эндпоинты

Swagger UI доступен по адресу: http://localhost:8080/swagger-ui.html

Основные эндпоинты:

```
POST   /api/orders/initiate                  - Создать ссылку на заказ
GET    /api/orders/users/{userId}            - Заказы пользователя
GET    /api/payment/{orderId}                - Ссылка на оплату
POST   /api/users                            - Создать пользователя
GET    /api/users                            - Все пользователи
GET    /api/users/{userId}                   - Пользователь по ID
DELETE /api/users/{userId}                   - Удалить пользователя
GET    /api/events                           - Все события
GET    /api/events/{eventId}                 - Событие по ID
PATCH  /api/events/{eventId}/orders/{orderId}/approve - Подтвердить заказ
PATCH  /api/events/{eventId}/orders/{orderId}/reject   - Отклонить заказ
PATCH  /api/events/{eventId}/orders/{orderId}/delete   - Удалить заказ
POST   /api/webhooks/order                   - Принять вебхук
```

Пример создания ссылки на заказ:

```json
{
    "eventId": 12345,
    "userId": 67890
}
```

## Обработка вебхуков

1. Приём на `/api/webhooks/order`
2. Валидация подписи HMAC-SHA1
3. Асинхронная обработка (пул 2-5 потоков)
4. Сохранение в БД
5. Обновление статусов с валидацией переходов

## Статусы заказов

Валидация переходов между статусами:

```
PENDING  → OK, BOOKED, REJECTED, PAID, NOTPAID, DELETED
OK       → INACTIVE, REJECTED, DELETED
BOOKED   → PAID, NOTPAID, REJECTED, RETURN_PAYMENT_REQUEST, DELETED
PAID     → RETURN_PAYMENT_REQUEST, INACTIVE, DELETED, RETURNED
REJECTED → DELETED, INACTIVE, OK, BOOKED
```

## Тестирование

```bash
./gradlew test
```

## Переменные окружения

| Переменная | Описание |
|------------|----------|
| `DB_URL` | URL для подключения к PostgreSQL |
| `DB_USERNAME` | Имя пользователя БД |
| `DB_PASSWORD` | Пароль БД |
| `TIMEPAD_TOKEN` | API токен Timepad |
| `TIMEPAD_ORDER_SECRET` | Секрет для вебхуков |
| `ORGANIZATION_ID` | ID организации в Timepad |

## Контакты

```
Автор: Толкачев Олег
Email: olega232@gmail.com
Telegram: @Lek1752
Ссылка на проект: https://github.com/Lek232/timepad-integration-service
```