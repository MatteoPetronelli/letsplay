# lets-play

A Spring Boot REST API for managing products with MongoDB persistence and JWT-based security.

## Overview

`lets-play` is a Java Spring Boot backend that stores products in MongoDB and protects write operations with JWT authentication. The application exposes a product API and uses Spring Security to enforce ownership and admin-based authorization for updates and deletions.

## Technology Stack

- Java 25
- Spring Boot 4.0.6
- Spring Web MVC
- Spring Data MongoDB
- Spring Security
- JWT authentication via `com.auth0:java-jwt`
- MongoDB

## Requirements

- Java 25 SDK
- Maven (or use the included `mvnw` wrapper)
- Running MongoDB instance

## Configuration

Application settings are located in `src/main/resources/application.properties`:

```properties
spring.application.name=letsplay
spring.data.mongodb.uri=mongodb://localhost:27017/letsplay
```

Update `spring.data.mongodb.uri` if you use a different MongoDB host, port, or database name.

## Running Locally

From the project root:

```bash
./mvnw spring-boot:run
```

Or with Maven installed:

```bash
mvn spring-boot:run
```

The application starts on port `8080` by default.

## API Endpoints

### Public

- `GET /products`
  - Returns all products.

### Protected (JWT required)

- `POST /products`
  - Create a new product.
  - Request body must include `name`, `description`, and `price`.
- `PUT /products/{id}`
  - Update an existing product.
  - Only the owner or a user with `ROLE_ADMIN` may update the product.
- `DELETE /products/{id}`
  - Delete a product.
  - Only the owner or a user with `ROLE_ADMIN` may delete the product.

## Security Behavior

- `GET /products` is publicly accessible.
- All other routes require authentication.
- JWT tokens are parsed from the `Authorization` header as `Bearer <token>`.
- The security configuration allows unauthenticated requests to `/auth/**`, while protecting product write operations.

## Domain Model

### Product

- `id`
- `name`
- `description`
- `price`
- `userId`

### User

- `id`
- `name`
- `email`
- `password`
- `role`

## Notes

- Passwords are encoded with `BCryptPasswordEncoder`.
- JWT tokens are generated and validated by `JwtUtil`.
- Product ownership is enforced in `ProductController`.
- If you add authentication endpoints, use `/auth/**` as the base path.

