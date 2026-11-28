# BistroByte – Multi-Channel Restaurant Management & Kitchen Execution System

A microservices-based restaurant management platform built using **Java 21, Spring Boot, and Spring Cloud**. BistroByte is designed to streamline restaurant operations through independently deployable services for user authentication, menu management, and order processing.

The application follows a distributed microservices architecture with centralized API routing, service discovery, JWT-based authentication, and dedicated PostgreSQL databases for each service.

## Architecture Overview

BistroByte consists of five independent services:

| Service | Port | Responsibility |
|---|---:|---|
| Eureka Server | 8761 | Service discovery and registration |
| API Gateway | 8080 | Centralized API routing |
| User Service | 8081 | User registration, login, and authentication |
| Menu Service | 8082 | Restaurant menu management |
| Order Service | 8083 | Order creation and retrieval |

### Architecture Flow

```text
                   Client
                     |
                     v
              API Gateway
                :8080
                     |
          +----------+----------+
          |          |          |
          v          v          v
      User Service Menu Service Order Service
        :8081        :8082       :8083
          |            |            |
          v            v            v
      bistro_user  bistro_menu  bistro_order

              Eureka Server
                  :8761
          (Service Discovery)
```

## Technology Stack

| Technology | Version / Purpose |
|---|---|
| Java | 21 |
| Spring Boot | 3.5.4 |
| Spring Cloud | 2025.0.0 |
| Spring Cloud Netflix Eureka | Service Discovery |
| Spring Cloud Gateway | API Gateway |
| Spring Security | Authentication and Authorization |
| JWT | Token-based authentication |
| PostgreSQL | Relational Database |
| Maven | Build and Dependency Management |

## Project Structure

```text
BistroByte-Microservices/
│
├── eureka-server/
├── api-gateway/
├── user-service/
├── menu-service/
├── order-service/
│
└── README.md
```

Each service maintains its own configuration, business logic, and database connectivity.

## Prerequisites

Ensure the following are installed:

- Java Development Kit (JDK) 21
- Apache Maven
- PostgreSQL
- Git
- Postman (recommended for API testing)

## Database Configuration

BistroByte follows a database-per-service approach, ensuring independent data management across microservices.

### Step 1: Create PostgreSQL Databases

Execute the following SQL commands in PostgreSQL:

```sql
CREATE DATABASE bistro_user;
CREATE DATABASE bistro_menu;
CREATE DATABASE bistro_order;
```

### Step 2: Configure Database Credentials

Update the PostgreSQL username and password in the respective `application.properties` files.

**User Service**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bistro_user
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

**Menu Service**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bistro_menu
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

**Order Service**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bistro_order
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

Replace the placeholders with your PostgreSQL credentials.

## Running the Application

Start the microservices in the following order to ensure proper service registration and communication.

### Startup Sequence

**1. Eureka Server**
```bash
cd eureka-server
mvn spring-boot:run
```

**2. User Service**
```bash
cd user-service
mvn spring-boot:run
```

**3. Menu Service**
```bash
cd menu-service
mvn spring-boot:run
```

**4. Order Service**
```bash
cd order-service
mvn spring-boot:run
```

**5. API Gateway**
```bash
cd api-gateway
mvn spring-boot:run
```

### Eureka Dashboard

Once the Eureka Server is running, access:

http://localhost:8761

The dashboard displays registered microservices and their availability.

## API Endpoints

All client requests should be routed through the API Gateway running on port `8080`.

Base URL:

```text
http://localhost:8080
```

### Authentication APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Authenticate user and obtain JWT |

### Menu Management APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/menu` | Retrieve all menu items |
| POST | `/api/menu` | Add a menu item |
| PUT | `/api/menu/{id}` | Update a menu item |
| DELETE | `/api/menu/{id}` | Delete a menu item |

### Order Management APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/orders` | Create a new order |
| GET | `/api/orders/user/{userId}` | Retrieve orders by user ID |
| GET | `/api/orders/{id}` | Retrieve a specific order |

## JWT Authentication

BistroByte uses JSON Web Tokens (JWT) for securing protected API endpoints.

### Authentication Workflow

1. Register a user through `/api/auth/register`.
2. Log in using `/api/auth/login`.
3. Obtain the JWT returned by the authentication service.
4. Include the token in the Authorization header when accessing protected endpoints.

**Authorization Header:**

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

Include this header in requests that require authentication.

## Key Features

- **Microservices Architecture:** Independent services for authentication, menu management, and order processing.
- **Service Discovery:** Eureka Server for dynamic service registration and discovery.
- **Centralized API Gateway:** Single entry point for client requests.
- **JWT Authentication:** Secure token-based authentication.
- **Database per Service:** Independent PostgreSQL databases for improved service isolation.
- **RESTful APIs:** Structured HTTP endpoints for service communication.
- **Scalable Design:** Modular architecture that supports independent service development and deployment.

## Future Enhancements

- Restaurant and kitchen dashboard integration.
- Real-time kitchen order tracking.
- Multi-channel order management.
- Payment gateway integration.
- Docker containerization and orchestration.
- Centralized logging and monitoring.
- Cloud deployment.

## Author

**BistroByte – Microservices Project**

Built to demonstrate practical implementation of Spring Boot Microservices, distributed systems, REST APIs, JWT security, and PostgreSQL integration.

---

*BistroByte – Connecting restaurant operations through scalable microservices.*
