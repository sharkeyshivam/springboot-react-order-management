# Order Management Full-Stack App

This project contains:

- `backend`: Spring Boot REST API for order listing, search, details, and create order
- `frontend`: React + Vite UI consuming Spring Boot APIs

## Features

- Order listing
- Order card UI
- Order details view
- Create order form
- Search by order number, customer name, or product name
- H2 in-memory database with seed data
- CORS enabled for React dev server

## Backend APIs

Base URL: `http://localhost:8080/api/orders`

### Get all orders

```bash
GET /api/orders
```

### Search orders

```bash
GET /api/orders?search=laptop
```

### Get order details

```bash
GET /api/orders/{id}
```

### Create order

```bash
POST /api/orders
Content-Type: application/json

{
  "customerName": "Shivam Sahu",
  "productName": "Keyboard",
  "quantity": 2,
  "price": 1500,
  "status": "CREATED",
  "deliveryAddress": "Delhi"
}
```

## Run Backend

```bash
cd backend
mvn spring-boot:run
```

Backend runs on:

```text
http://localhost:8080
```

H2 console:

```text
http://localhost:8080/h2-console
```

JDBC URL:

```text
jdbc:h2:mem:ordersdb
```

Username:

```text
sa
```

Password is empty.

## Run Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on:

```text
http://localhost:5173
```

## Interview Explanation

This application follows a simple layered architecture:

1. React UI calls Spring Boot REST APIs using `fetch`.
2. Controller layer exposes API endpoints.
3. Service layer contains business logic like order creation and search handling.
4. Repository layer uses Spring Data JPA to interact with the database.
5. DTOs are used so the entity is not directly exposed as API contract.
6. H2 is used for local development, but it can be replaced with PostgreSQL/MySQL in production.
