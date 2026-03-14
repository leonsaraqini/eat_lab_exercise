# EMT Lab Exercise

This project is a Spring Boot REST API for managing books in a small library system.

It uses:

- Java 21
- Maven Wrapper (`./mvnw`)
- Spring Boot
- Spring Web
- Spring Data JPA
- PostgreSQL
- Flyway database migrations
- Swagger UI / OpenAPI

## What This Project Does

The application exposes HTTP endpoints for working with books:

- list all books
- get one book by ID
- add a new book
- edit an existing book
- delete a book
- mark a book as rented
- filter books by category

The database is preloaded with seed data for countries, authors, and books through Flyway migrations.

## Prerequisites

Install these tools before running the project:

- Java 21
- Docker and Docker Compose

Optional but useful:

- IntelliJ IDEA or another Java IDE
- `curl` for testing endpoints from the terminal

## Tech Setup Summary

The application is configured to run with the `dev` Spring profile by default.

That profile expects PostgreSQL at:

- host: `localhost`
- port: `5433`
- database: `library`
- username: `emc`
- password: `emc`

Those values are already matched by [`docker-compose.yaml`](/Users/leonsaraqini/Faculty/emt_lab_exercise/docker-compose.yaml).

## Project Structure

Key files and folders:

- [`pom.xml`](/Users/leonsaraqini/Faculty/emt_lab_exercise/pom.xml): Maven dependencies and build config
- [`docker-compose.yaml`](/Users/leonsaraqini/Faculty/emt_lab_exercise/docker-compose.yaml): PostgreSQL container for local development
- [`src/main/resources/application.properties`](/Users/leonsaraqini/Faculty/emt_lab_exercise/src/main/resources/application.properties): base Spring config
- [`src/main/resources/application-dev.properties`](/Users/leonsaraqini/Faculty/emt_lab_exercise/src/main/resources/application-dev.properties): development database config
- [`src/main/resources/db/migration`](/Users/leonsaraqini/Faculty/emt_lab_exercise/src/main/resources/db/migration): Flyway schema and seed data
- [`src/main/java/com/example/emt_lab_exercise/web/controller/BookController.java`](/Users/leonsaraqini/Faculty/emt_lab_exercise/src/main/java/com/example/emt_lab_exercise/web/controller/BookController.java): REST API endpoints

Main code organization:

- `model/domain`: JPA entities and enums
- `model/dto`: request and response DTOs
- `repository`: database access
- `service/domain`: domain logic
- `service/application`: application-layer orchestration
- `web/controller`: HTTP endpoints
- `web/handler`: API exception handling

## First-Time Run

### 1. Start the database

From the project root:

```bash
docker compose up -d
```

To confirm the container is running:

```bash
docker compose ps
```

The app will fail to start if PostgreSQL is not available on port `5433`.

### 2. Start the application

Use the Maven wrapper from the project root:

```bash
./mvnw spring-boot:run
```

On Windows:

```bat
mvnw.cmd spring-boot:run
```

What happens on startup:

- Spring Boot starts the web server
- Flyway runs database migrations automatically
- the schema is created if needed
- sample data is inserted

By default, the API will be available at:

- `http://localhost:8080`

## Running Tests

Run:

```bash
./mvnw test
```

Important: tests also require the PostgreSQL database to be running on `localhost:5433`, because the test currently loads the full Spring application context with the active `dev` profile.

## Stopping Everything

Stop the Spring Boot app with `Ctrl+C`.

Stop the database container with:

```bash
docker compose down
```

If you also want to remove the PostgreSQL volume and start from a clean database:

```bash
docker compose down -v
```

## Database Migrations

Flyway migration files are in [`src/main/resources/db/migration`](/Users/leonsaraqini/Faculty/emt_lab_exercise/src/main/resources/db/migration).

Current migrations:

- [`V1__init_schema.sql`](/Users/leonsaraqini/Faculty/emt_lab_exercise/src/main/resources/db/migration/V1__init_schema.sql): creates the database tables
- [`V2__seed_data.sql`](/Users/leonsaraqini/Faculty/emt_lab_exercise/src/main/resources/db/migration/V2__seed_data.sql): inserts initial countries, authors, and books

Tables created:

- `countries`
- `authors`
- `books`

## API Documentation

Swagger UI is enabled.

After the application starts, open:

- `http://localhost:8080/swagger-ui/index.html`

OpenAPI JSON:

- `http://localhost:8080/v3/api-docs`

## API Endpoints

Base path:

- `/api/books`

### 1. Get all books

```http
GET /api/books
```

### 2. Get a book by ID

```http
GET /api/books/{id}
```

### 3. Create a book

```http
POST /api/books/add
Content-Type: application/json
```

Request body:

```json
{
  "name": "Clean Code",
  "category": "NOVEL",
  "authorId": 1,
  "state": "GOOD",
  "availableCopies": 5
}
```

### 4. Update a book

```http
PUT /api/books/edit/{id}
Content-Type: application/json
```

Request body:

```json
{
  "name": "Clean Code - Updated",
  "category": "NOVEL",
  "authorId": 1,
  "state": "GOOD",
  "availableCopies": 4
}
```

### 5. Delete a book

```http
DELETE /api/books/delete/{id}
```

### 6. Mark a book as rented

```http
PUT /api/books/rent/{id}
```

This reduces the number of available copies.

### 7. Filter books by category

```http
GET /api/books/filter?category=NOVEL
```

## Valid Enum Values

### `Category`

Valid values from [`Category.java`](/Users/leonsaraqini/Faculty/emt_lab_exercise/src/main/java/com/example/emt_lab_exercise/model/domain/Category.java):

- `NOVEL`
- `THRILER`
- `HISTORY`
- `FANTASY`
- `BIOGRAPHY`
- `CLASSICS`
- `DRAMA`

Note: `THRILER` is spelled exactly that way in the code and database enum usage, so requests must use `THRILER`, not `THRILLER`.

### `Condition`

Valid values from [`Condition.java`](/Users/leonsaraqini/Faculty/emt_lab_exercise/src/main/java/com/example/emt_lab_exercise/model/domain/Condition.java):

- `GOOD`
- `BAD`

## Example `curl` Commands

Get all books:

```bash
curl http://localhost:8080/api/books
```

Get book with ID 1:

```bash
curl http://localhost:8080/api/books/1
```

Create a book:

```bash
curl -X POST http://localhost:8080/api/books/add \
  -H "Content-Type: application/json" \
  -d '{
    "name": "The Pragmatic Programmer",
    "category": "NOVEL",
    "authorId": 1,
    "state": "GOOD",
    "availableCopies": 3
  }'
```

Update a book:

```bash
curl -X PUT http://localhost:8080/api/books/edit/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Updated Book",
    "category": "FANTASY",
    "authorId": 1,
    "state": "GOOD",
    "availableCopies": 2
  }'
```

Rent a book:

```bash
curl -X PUT http://localhost:8080/api/books/rent/1
```

Delete a book:

```bash
curl -X DELETE http://localhost:8080/api/books/delete/1
```

Filter by category:

```bash
curl "http://localhost:8080/api/books/filter?category=CLASSICS"
```

## Example Response Shape

The API returns books in a structure similar to:

```json
{
  "id": 1,
  "createdAt": "2026-03-14T06:00:00",
  "updatedAt": "2026-03-14T06:00:00",
  "name": "Harry Potter and the Philosopher's Stone",
  "category": "FANTASY",
  "authorId": 1,
  "authorFullName": "J.K. Rowling",
  "state": "GOOD",
  "availableCopies": 5
}
```

## Seed Data

On a fresh database, Flyway inserts:

- 5 countries
- 5 authors
- 5 books

This makes it possible to use the API immediately after startup without manually creating authors first.

Example seeded author IDs used by books include:

- `1`: J.K. Rowling
- `2`: George Orwell
- `3`: Victor Hugo
- `4`: Johann Goethe
- `5`: Petre M. Andreevski

## Error Handling

The project has centralized exception handling for the book controller in [`BookControllerExceptionHandler.java`](/Users/leonsaraqini/Faculty/emt_lab_exercise/src/main/java/com/example/emt_lab_exercise/web/handler/BookControllerExceptionHandler.java).

Typical error cases:

- `404 Not Found` when a book or author does not exist
- `400 Bad Request` when trying to rent a book with no available copies
- `400 Bad Request` for some business-rule violations

Validation is also applied to create and update requests. For example:

- `name` must not be blank
- `category` must not be null
- `authorId` must not be null
- `state` must not be null
- `availableCopies` must be `0` or greater

## Common Problems

### Application fails to start with database connection errors

Cause:

- PostgreSQL is not running
- port `5433` is already used by another process

Fix:

```bash
docker compose up -d
docker compose ps
```

If needed, check whether port `5433` is occupied on your machine and stop the conflicting service.

### `./mvnw` does not work

Possible reasons:

- Java is not installed
- Java version is not compatible
- file permissions are missing

Check Java:

```bash
java -version
```

The project is configured for Java 21 in [`pom.xml`](/Users/leonsaraqini/Faculty/emt_lab_exercise/pom.xml).

### Swagger page does not open

Make sure the app is running, then open:

- `http://localhost:8080/swagger-ui/index.html`

## Development Notes

- The active profile is set in [`application.properties`](/Users/leonsaraqini/Faculty/emt_lab_exercise/src/main/resources/application.properties) as `dev`.
- Hibernate DDL mode is `validate`, so schema changes should be made through Flyway migrations, not by relying on automatic table creation.
- The database configuration for development is in [`application-dev.properties`](/Users/leonsaraqini/Faculty/emt_lab_exercise/src/main/resources/application-dev.properties).

## Recommended Local Workflow

1. Start PostgreSQL with Docker.
2. Run the app with `./mvnw spring-boot:run`.
3. Open Swagger UI and test the endpoints.
4. Run `./mvnw test` after making changes.

## Current Verification Status

Documented commands were checked against the project configuration.

Verified:

- the app uses Java 21 and Maven Wrapper
- the default profile is `dev`
- PostgreSQL is expected on `localhost:5433`
- Flyway migrations and seed scripts are present
- the REST endpoints described above exist

Observed during verification:

- running `./mvnw test` without PostgreSQL running fails because the application context tries to connect to the configured database
