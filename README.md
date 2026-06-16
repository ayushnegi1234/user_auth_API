# User Auth API

Backend REST API built with Spring Boot for user registration and HTTP Basic authentication.

## Features

- Layered architecture: controller, service, repository, entity, DTO, security, exception handling
- MySQL persistence through Spring Data JPA and Hibernate
- User registration with validation and duplicate checks
- BCrypt password hashing
- HTTP Basic authentication
- Automatic schema generation with `spring.jpa.hibernate.ddl-auto=update`

## Requirements

- Java 17+
- Maven 3.9+
- MySQL 8+

## Database Setup

Create a MySQL database or let the JDBC URL create it automatically:

```sql
CREATE DATABASE user_auth_db;
```

Update credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=password
```

## Run

```bash
mvn spring-boot:run
```

The API starts at:

```text
http://localhost:8080
```

## Endpoints

### Register

```http
POST /api/auth/register
Content-Type: application/json
```

```json
{
  "username": "ayush",
  "email": "ayush@example.com",
  "password": "secret123"
}
```

### Login

Use HTTP Basic Auth with the registered username and password.

```http
GET /api/auth/login
Authorization: Basic base64(username:password)
```

Example:

```bash
curl -u ayush:secret123 http://localhost:8080/api/auth/login
```

### Current User

```bash
curl -u ayush:secret123 http://localhost:8080/api/auth/me
```

## Project Structure

```text
src/main/java/com/example/userauth
├── controller
├── dto
├── entity
├── exception
├── repository
├── security
└── service
```
