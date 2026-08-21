# Employee Management Spring Boot API

Production-ready layered REST API built with Java 17, Spring Boot 3.x, Spring Data JPA, MySQL, Spring Security/JWT, Swagger/OpenAPI, Actuator, Docker, JUnit 5 and Mockito.

## 1. Requirements

- Java 17+
- Maven 3.9+
- MySQL 8+
- Docker Desktop (optional)

## 2. Project structure

```text
src/main/java/com/example/demo
├── config
├── controller
├── dto/request
├── dto/response
├── entity
├── exception
├── mapper
├── repository
├── security
├── service
└── service/impl
```

## 3. Run locally

Create a MySQL database:

```sql
CREATE DATABASE employee_db;
CREATE USER 'employee'@'localhost' IDENTIFIED BY 'employee';
GRANT ALL PRIVILEGES ON employee_db.* TO 'employee'@'localhost';
FLUSH PRIVILEGES;
```

On Windows PowerShell:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/employee_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"
$env:DB_USERNAME="employee"
$env:DB_PASSWORD="employee"
$env:JWT_SECRET="change-this-development-secret-to-a-strong-32-character-value"
mvn spring-boot:run
```

Or:

```bash
mvn clean test
mvn spring-boot:run
```

## 4. Docker

Copy `.env.example` to `.env` and change secrets.

```bash
docker compose up --build
```

Stop:

```bash
docker compose down
```

Stop and remove database volume:

```bash
docker compose down -v
```

## 5. Swagger

Open:

```text
http://localhost:8080/swagger-ui.html
```

OpenAPI JSON:

```text
http://localhost:8080/v3/api-docs
```

Health:

```text
http://localhost:8080/actuator/health
```

## 6. Authentication

Register:

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d "{\"username\":\"admin\",\"password\":\"Password@123\"}"
```

Login:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"username\":\"admin\",\"password\":\"Password@123\"}"
```

Copy the JWT and use:

```text
Authorization: Bearer <JWT>
```

## 7. Employee API

Create:

```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Authorization: Bearer <JWT>" \
  -H "Content-Type: application/json" \
  -d "{\"firstName\":\"Raj\",\"lastName\":\"Waghmare\",\"email\":\"raj@example.com\",\"phone\":\"9876543210\",\"department\":\"IT\",\"salary\":50000,\"joiningDate\":\"2026-01-15\"}"
```

List:

```text
GET /api/employees?page=0&size=10&sortBy=firstName&direction=asc
```

Search:

```text
GET /api/employees/search?name=Raj&page=0&size=10
```

Get:

```text
GET /api/employees/{id}
```

Update:

```text
PUT /api/employees/{id}
```

Delete:

```text
DELETE /api/employees/{id}
```

## 8. Configuration

Supported profiles:

- `dev`: local MySQL and `ddl-auto=update`
- `test`: in-memory H2 configuration can be supplied when adding H2 to the test classpath
- `prod`: external database and `ddl-auto=validate`

All database credentials and JWT secrets can be supplied through environment variables.

## 9. Security

JWT authentication is stateless. Passwords are BCrypt encoded. Employee endpoints require authentication. Swagger, authentication endpoints and health are public.

## 10. Testing

Run:

```bash
mvn clean test
```

The project includes service, controller and exception-handler unit tests.

## 11. Notes

For a real production deployment, use a secrets manager, database migrations such as Flyway/Liquibase, HTTPS, stronger operational logging/monitoring, and a production-grade JWT secret rather than the development defaults.
