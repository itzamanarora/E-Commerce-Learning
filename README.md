# E-Commerce Learning

A backend-focused e-commerce learning project built with **Spring Boot**. The goal is to understand how real-world commerce features are designed while gradually learning PostgreSQL, Redis, and Apache Kafka.

> Redis and Kafka are planned for upcoming stages of this project. They are not currently implemented.

## Current Features

- Create and list product categories
- Create and list products
- Associate products with categories
- Pagination, sorting, and name-based search
- Request validation with clear validation messages
- Centralized exception handling
- Flyway database migrations
- Swagger/OpenAPI documentation

## Tech Stack

| Area | Technology |
| --- | --- |
| Language | Java 17 |
| Framework | Spring Boot 4 |
| Database | PostgreSQL |
| ORM | Spring Data JPA / Hibernate |
| Migrations | Flyway |
| API Documentation | SpringDoc OpenAPI / Swagger |
| Build Tool | Maven |
| Caching | Redis *(planned)* |
| Messaging | Apache Kafka *(planned)* |

## Project Structure

```text
src/main/java/com/e_commerce/learning
├── controller       # REST API endpoints
├── dto              # Request and response models
├── exception        # Custom exceptions and global handler
├── mapper           # Entity/DTO mappings
├── models           # JPA entities
├── repository       # Spring Data repositories
└── service          # Business logic and implementations
```

## API Endpoints

Base URL: `http://localhost:8080`

### Categories

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/v1/category/create` | Create a category |
| `GET` | `/api/v1/category` | List categories |

Category list query parameters:

```text
page=0
pageSize=10
sortBy=createdAt
search=
```

Example category request:

```json
{
  "name": "Electronics",
  "description": "Mobile phones, laptops, accessories, and more"
}
```

### Products

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/v1/product/create` | Create a product |
| `GET` | `/api/v1/product` | List products |

Product list query parameters:

```text
page=0
pageSize=10
sortBy=createdAt
search=
```

Example product request:

```json
{
  "name": "Wireless Headphones",
  "description": "Noise-cancelling wireless headphones",
  "price": 2999.00,
  "stockQuantity": 25,
  "categoryId": "replace-with-an-existing-category-uuid"
}
```

Swagger UI will be available at:

```text
http://localhost:8080/swagger-ui/index.html
```

## Prerequisites

- JDK 17 or newer
- PostgreSQL 13 or newer
- Maven is optional because the Maven Wrapper is included

## PostgreSQL Setup

Create a PostgreSQL database named `ecommerce_learning`:

```sql
CREATE DATABASE ecommerce_learning;
```

The default database configuration in `src/main/resources/application.properties` is:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce_learning
spring.datasource.username=postgres
spring.datasource.password=root
server.port=8080
```

Update the username and password if your local PostgreSQL credentials are different.

Flyway will create the `categories` and `products` tables automatically when the application starts.

## Running the Project

Clone the repository:

```bash
git clone https://github.com/itzamanarora/E-Commerce-Learning.git
cd E-Commerce-Learning
```

Run with the Maven Wrapper:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
mvnw.cmd spring-boot:run
```

The application should start on `http://localhost:8080`.

## Running Tests

```bash
./mvnw test
```

## Learning Roadmap

This repository is being expanded step by step:

- [ ] Add Redis caching for frequently accessed products and categories
- [ ] Add Redis-based session/cart management
- [ ] Add Apache Kafka for order and inventory events
- [ ] Add cart and checkout workflows
- [ ] Add authentication and role-based authorization
- [ ] Add orders, payments, and inventory management
- [ ] Add unit and integration tests
- [ ] Add Docker and Docker Compose support

## Contributing

This is a personal learning project, but suggestions and improvements are welcome.

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Open a pull request
