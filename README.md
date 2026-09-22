# BistroByte – Multi-Channel Restaurant Management & Kitchen Execution System

Services:
1. eureka-server      : 8761
2. api-gateway        : 8080
3. user-service       : 8081
4. menu-service       : 8082
5. order-service      : 8083

Java: 21
Spring Boot: 3.5.4
Spring Cloud: 2025.0.0

Start order:
1. Eureka Server
2. User Service
3. Menu Service
4. Order Service
5. API Gateway

Gateway endpoints:
POST /api/auth/register
POST /api/auth/login
GET  /api/menu
POST /api/menu
PUT  /api/menu/{id}
DELETE /api/menu/{id}
POST /api/orders
GET  /api/orders/user/{userId}
GET  /api/orders/{id}

Use the JWT returned by /api/auth/login as:
Authorization: Bearer <token>

Database:
- user-service -> bistro_user
- menu-service -> bistro_menu
- order-service -> bistro_order

Create these PostgreSQL databases first:
CREATE DATABASE bistro_user;
CREATE DATABASE bistro_menu;
CREATE DATABASE bistro_order;

Update database username/password in each application.properties.
"# BistroByte-Microservices" 
"# BistroByte-Microservices" 
