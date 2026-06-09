# Car Dealership API

Backend service for a car dealership. The project models a catalog of cars and car models, configurable custom orders, in-stock orders, test drive requests, spare parts, users, and role-based access for dealership employees and customers.

## Features

- Car catalog with filtering for available cars.
- Car model management with base configurations and compatible component options.
- In-stock and custom order workflows.
- Test drive request management and test-drive car pool.
- Spare part inventory management.
- User management with BCrypt password hashing.
- JWT-based authorization with Keycloak realm roles.
- PostgreSQL persistence through Spring Data JPA.
- Liquibase migrations and seed data.
- OpenAPI documentation through Swagger UI.
- Unit and integration tests with JUnit 5 and Testcontainers.

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Web, Spring Security, OAuth2 Resource Server
- Spring Data JPA, PostgreSQL
- Liquibase
- MapStruct, Lombok
- Gradle
- Docker Compose, Keycloak
- JUnit 5, Testcontainers

## Architecture

The code is split into application layers:

- `domain` contains entities, value objects, domain enums, repository contracts, and domain exceptions.
- `application` contains use-case interfaces, services, DTOs, and mappers.
- `infrastructure` contains JPA adapters, Spring Data repositories, security, and configuration.
- `presentation` contains REST controllers and exception handling.

## Requirements

- JDK 21
- Docker and Docker Compose
- Git
- `curl` and `jq` for the token example below

## Local Run

Start PostgreSQL and Keycloak:

```bash
docker compose -f docker/docker-compose.yml up -d postgres keycloak
```

Run the application:

```bash
./gradlew bootRun
```

The API is available at:

- `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

The local Keycloak realm is imported from `docker/keycloak/realm-export.json`.

Development users:

| Username | Password | Realm roles |
| --- | --- | --- |
| `admin` | `admin` | `ADMIN`, `MANAGER`, `WAREHOUSE_ADMIN`, `USER` |
| `manager` | `manager` | `MANAGER`, `USER` |
| `warehouse` | `warehouse` | `WAREHOUSE_ADMIN` |
| `user` | `user` | `USER` |

These credentials are for local development only.

Get a development access token:

```bash
ACCESS_TOKEN=$(curl -s -X POST "http://localhost:8180/realms/myrealm/protocol/openid-connect/token" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "grant_type=password" \
  -d "client_id=car-dealership-api" \
  -d "username=admin" \
  -d "password=admin" | jq -r ".access_token")
```

Use it with secured endpoints:

```bash
curl -H "Authorization: Bearer $ACCESS_TOKEN" http://localhost:8080/api/cars/available
```

## Configuration

Defaults are development-only and can be overridden with environment variables:

| Variable | Default |
| --- | --- |
| `DB_HOST` | `localhost` |
| `DB_PORT` | `5432` |
| `DB_NAME` | `app` |
| `DB_USER` | `app` |
| `DB_PASSWORD` | `app` |
| `KEYCLOAK_ISSUER_URI` | `http://localhost:8180/realms/myrealm` |

You can copy `.env.example` and adjust values for your local environment.

## Tests

Run unit tests:

```bash
./gradlew test
```

Run integration tests:

```bash
./gradlew integrationTest
```

Integration tests use Testcontainers and require Docker.

## Docker Image

Build the application image:

```bash
docker build -f docker/Dockerfile -t car-dealership-api .
```

## API Areas

- `/api/cars`
- `/api/car-models`
- `/api/orders`
- `/api/test-drives`
- `/api/spare-parts`
- `/api/users`

Detailed request and response schemas are available in Swagger UI after the application starts.
