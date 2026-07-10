# One-to-One: Student ↔ Card (Spring Boot)

A Spring Boot REST API demonstrating a **one-to-one** relationship between `Student` and `Card`,
backed by PostgreSQL.

## Stack
- Spring Boot 3.3, Java 17, **Gradle**
- Spring Web, Spring Data JPA, Bean Validation
- PostgreSQL
- Lombok
- springdoc-openapi (Swagger UI)
- Global exception handling (`@RestControllerAdvice`)

## Setup

1. Start PostgreSQL (via the bundled Docker Compose — creates `onetoone_db` automatically):
   ```bash
   docker compose up -d
   ```
   Or, if you already run PostgreSQL yourself, create the database:
   ```sql
   CREATE DATABASE onetoone_db;
   ```
2. Adjust credentials in [src/main/resources/application.properties](src/main/resources/application.properties)
   if your PostgreSQL user/password differ (defaults: `postgres` / `postgres`).
3. Run (uses the bundled Gradle wrapper — no global Gradle needed):
   ```bash
   # Windows
   gradlew.bat bootRun
   # macOS / Linux
   ./gradlew bootRun
   ```

## Swagger UI
Once running: http://localhost:8080/swagger-ui.html

## Endpoints
| Method | Path                 | Description                     |
|--------|----------------------|---------------------------------|
| GET    | `/api/students`      | List all students               |
| GET    | `/api/students/{id}` | Get one student                 |
| POST   | `/api/students`      | Create a student with a card    |
| PUT    | `/api/students/{id}` | Update a student and its card   |
| DELETE | `/api/students/{id}` | Delete a student (and its card) |

## Example request
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
        "name": "Jane Doe",
        "email": "jane.doe@example.com",
        "card": { "cardNumber": "CARD-1001", "issuedBy": "University Registrar" }
      }'
```

## Relationship model
`Student` is the **owning side**: the `students` table holds a `card_id` foreign key to `cards`.
`cascade = ALL` + `orphanRemoval = true` mean the card is persisted and deleted along with the student.
