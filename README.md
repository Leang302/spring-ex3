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
Once running: http://localhost:8081/swagger-ui.html

## Endpoints

### Students
| Method | Path                 | Description                                        |
|--------|----------------------|---------------------------------------------------|
| GET    | `/api/students`      | List all students                                 |
| GET    | `/api/students/{id}` | Get one student                                   |
| POST   | `/api/students`      | Create a student (optionally link a card by id)   |
| PUT    | `/api/students/{id}` | Update a student (set/change/clear card by id)    |
| DELETE | `/api/students/{id}` | Delete a student                                  |

### Cards
| Method | Path              | Description                                     |
|--------|-------------------|-------------------------------------------------|
| GET    | `/api/cards`      | List all cards                                  |
| GET    | `/api/cards/{id}` | Get one card                                    |
| POST   | `/api/cards`      | Create a card                                   |
| PUT    | `/api/cards/{id}` | Update a card                                   |
| DELETE | `/api/cards/{id}` | Delete a card (detached from its student first) |

## Example: create a card, then a student linked to it
```bash
# 1. Create a card -> returns { "id": 1, ... }
curl -X POST http://localhost:8081/api/cards \
  -H "Content-Type: application/json" \
  -d '{ "cardNumber": "CARD-1001", "issuedBy": "University Registrar" }'

# 2. Create a student and link card 1 in the same request
curl -X POST http://localhost:8081/api/students \
  -H "Content-Type: application/json" \
  -d '{ "name": "Jane Doe", "email": "jane.doe@example.com", "cardId": 1 }'

# Change or clear the card later via update:
#   "cardId": 2    -> switch to card 2
#   "cardId": null -> detach the card (card row is kept)
```

## Relationship model
`Student` is the **owning side**: the `students` table holds a unique `card_id` foreign key to `cards`.
Cards are managed independently through the Cards API, so the association cascades only
`PERSIST`/`MERGE` (no `orphanRemoval`) — detaching or deleting a student leaves the card in place.
A card can be held by at most one student (enforced by the unique `card_id` column).
