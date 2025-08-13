# TaskFlow
Небольшой бэкенд для задач и исполнителей. Минимум лишнего — понятные API, миграции Flyway, нормальный запуск локально.
**Стек:** Spring Boot 3 (Java 21), PostgreSQL, Flyway, OpenAPI, Actuator/Prometheus, Testcontainers, Docker, GitHub Actions.

## Быстрый старт
```
docker compose up -d db
mvn spring-boot:run
```
Swagger UI: `/swagger-ui.html` • Метрики: `/actuator/prometheus`

## Эндпоинты
- `POST /api/v1/users` → `{ "email":"a@b.com", "name":"Alice" }`
- `GET  /api/v1/users`
- `POST /api/v1/tasks` → `{ "title":"X", "description":"...", "assigneeId":1 }`
- `GET  /api/v1/tasks?status=IN_PROGRESS&page=0&size=10`
- `PATCH /api/v1/tasks/{id}` • `DELETE /api/v1/tasks/{id}`

## Тесты
```
mvn -B verify
```
