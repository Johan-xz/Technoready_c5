# 🧾 **Order API — Spring Boot 3 (Java 17)**

A RESTful API built with **Spring Boot 3**, **Spring Data JPA**, and **Lombok**, designed to manage customer orders.

This project includes environment configurations for **development (H2)** and **production (PostgreSQL)**, global exception handling, and complete API documentation using **Swagger (Springdoc OpenAPI)**.

---

## 🧠 **Main Features**

- Full CRUD for managing orders (Create, Read, Update, Delete)
- Persistence handled via JPA / Hibernate
- Validation using Jakarta annotations (`@NotBlank`, `@Positive`)
- Global exception handling using `ControllerAdvice`
- Interactive documentation with Swagger / OpenAPI
- Multi-environment configuration (`dev` / `prod`)
- Clean modular structure (Controller, Service, Repository, DTO, Config, Exception)

---

## 🏗️ **Project Structure**

```
OrderAPI/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/johan/orderapi/
│   │   │   ├── OrderApiApplication.java
│   │   │   ├── config/
│   │   │   │   ├── OpenApiConfig.java
│   │   │   │   └── WebConfig.java (optional for CORS)
│   │   │   ├── controller/OrderController.java
│   │   │   ├── dto/OrderRequest.java
│   │   │   ├── exception/
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   └── ResourceNotFoundException.java
│   │   │   ├── model/OrderApiModel.java
│   │   │   ├── repository/OrderRepository.java
│   │   │   ├── service/
│   │   │   │   ├── OrderService.java
│   │   │   │   └── impl/OrderServiceImpl.java
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── application-dev.yml
│   │       ├── application-prod.yml
│   │       └── static/ & templates/ (optional)
│   └── test/java/com/johan/orderapi/
└── README.md

```

---

## ⚙️ **Prerequisites**

Before running the project, make sure you have the following installed:

| Tool | Recommended version |
| --- | --- |
| **Java** | 17 or later |
| **Maven** | 3.8+ |
| **PostgreSQL** | 13+ (optional for production) |
| **IDE** | VS Code, IntelliJ IDEA, or Spring Tool Suite |

---

## 🚀 **Project Setup**

### 🔹 1. Clone the repository

```bash
git clone <https://github.com/Johan-xz/Technoready_c5.git>
cd Technoready

```

### 🔹 2. Build and install dependencies

```bash
mvn clean install

```

### 🔹 3. Run the project

Use the appropriate profile depending on your environment:

### 🧑‍💻 Development (H2 in-memory database)

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev

```

Access the H2 console:

👉 [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

(JDBC URL: `jdbc:h2:mem:order_db`)

### 🏭 Production (PostgreSQL)

Set your environment variables:

```bash
set DB_HOST=localhost
set DB_PORT=5432
set DB_NAME=orderdb
set DB_USER=postgres
set DB_PASSWORD=postgres

```

Then run:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod

```

---

## 🌍 **Environment Configurations (`.yml` files)**

| File | Database | DDL Auto | SQL Logging | Environment |
| --- | --- | --- | --- | --- |
| `application-dev.yml` | H2 (in-memory) | `update` | Enabled | Development |
| `application-prod.yml` | PostgreSQL | `none` | Disabled | Production |

### 📄 `application.yml` (base configuration)

Defines default profile (`dev`), server port, and logging level.

---

## 📚 **Swagger API Documentation**

Once the application is running:

👉 Swagger UI:

[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

👉 OpenAPI JSON specification:

[http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

You can interact with your API directly, test all endpoints (GET, POST, PUT, DELETE), and view real JSON responses without coding a frontend.

---

## 🧩 **Endpoints Overview**

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/api/orders` | Get all orders |
| `GET` | `/api/orders/{id}` | Retrieve an order by ID |
| `POST` | `/api/orders` | Create a new order |
| `PUT` | `/api/orders/{id}` | Update an existing order |
| `DELETE` | `/api/orders/{id}` | Delete an order |

---

## 🛠 **Technologies Used**

| Component | Technology |
| --- | --- |
| Backend Framework | Spring Boot 3.5.6 |
| Language | Java 17 |
| ORM / Database Layer | Spring Data JPA / Hibernate |
| Databases | H2 (Development), PostgreSQL (Production) |
| Documentation | Javadoc ,Springdoc OpenAPI / Swagger UI |
| Build Tool | Maven |
| Logging | SLF4J + Logback |
| Validation | Jakarta Validation API |
| Config Format | YAML (`.yml`files) |

---

## ⚡ **Global Exception Handling**

Handled via `GlobalExceptionHandler.java` using `@ControllerAdvice`.

Returns well-structured JSON responses for errors such as validation failures or missing resources.

Example error (404 Not Found):

```json
{
  "timestamp": "2025-03-26T21:17:34.123",
  "status": 404,
  "error": "Not Found",
  "message": "Order not found with ID: 99"
}

```

---

## 🔐 **Profiles Summary**

| Profile | Database | File | Description |
| --- | --- | --- | --- |
| `dev` | H2 in-memory | `application-dev.yml` | Development environment |
| `prod` | PostgreSQL | `application-prod.yml` | Production environment |

To switch manually:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod

```

---

## 🧰 **Project Commands**

| Action | Command |
| --- | --- |
| Build project | `mvn clean install` |
| Compile only | `mvn compile` |
| Run app | `mvn spring-boot:run` |
| Run tests | `mvn test` |
| Package JAR | `mvn package` |

---

## 🧾 **Example JSON for POST Request**

**Endpoint:**

`POST /api/orders`

**Request Body:**

```json
{
  "customerName": "John Doe",
  "total": 250.75
}

```

**Response:**

```json
{
  "id": 1,
  "customerName": "John Doe",
  "total": 250.75
}

```

---