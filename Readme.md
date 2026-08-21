# Aston Restaurant API

REST API для управления отзывами и рейтингами сети ресторанов. Тестовое задание Aston.

## Стек

- Java 17
- Spring Boot (Spring Web, Spring Data JPA, Spring JDBC)
- H2 Database (in-memory)
- Maven
- JUnit 5 + Mockito

## Архитектура

- CRUD для `City` и `Restaurant` — через Spring Data JPA.
- Получение ресторанов города с сортировкой по рейтингу и добавление отзыва с пересчётом рейтинга — через Spring JDBC (`JdbcTemplate`, сырой SQL).
- Все зависимости внедряются через конструктор (Dependency Injection), бины управляются Spring IoC-контейнером.
- Ошибки обрабатываются централизованно через `@RestControllerAdvice` — отсутствие ресурса даёт 404, некорректные данные — 400.

## Запуск

```bash
git clone https://github.com/<твой_логин>/aston-restaurant-app.git
cd aston-restaurant-app
./mvnw spring-boot:run
```

Приложение поднимается на `http://localhost:8080`. Консоль H2 — `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:restaurantdb`, user: `sa`, без пароля).

## Основные эндпоинты

| Метод | URL | Описание |
|---|---|---|
| GET | /api/cities | список городов |
| POST | /api/cities | создать город |
| GET | /api/restaurants | список ресторанов |
| POST | /api/restaurants | создать ресторан |
| PUT | /api/restaurants/{id} | обновить ресторан |
| DELETE | /api/restaurants/{id} | удалить ресторан |
| GET | /api/cities/{cityName}/restaurants | рестораны города, отсортированы по рейтингу (Spring JDBC) |
| POST | /api/restaurants/{id}/votes | добавить отзыв, рейтинг пересчитывается автоматически (Spring JDBC) |
| GET | /api/restaurants/{id}/votes | отзывы ресторана |
| DELETE | /api/votes/{id} | удалить отзыв |

## Тесты

```bash
./mvnw test
```