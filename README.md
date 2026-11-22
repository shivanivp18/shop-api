
# Shop API — E-Commerce Backend REST API

A Java Spring Boot REST API for an e-commerce application, featuring product management, JWT authentication, shopping cart operations, order processing, inventory management, and MySQL persistence.

## Tech Stack

- Java 25
- Spring Boot 4
- Spring Security and JWT
- Spring Data JPA and Hibernate
- MySQL 8
- Maven
- Docker and Docker Compose
- JUnit 5 and Mockito

## Features

### Product Management
- Create, retrieve, update, and delete products
- Case-insensitive product search
- Category and price filtering
- Pagination and sorting
- Input validation and HTTP error handling

### Authentication and Authorization
- Customer registration and login
- BCrypt password hashing
- JWT-based authentication
- CUSTOMER and ADMIN roles
- ADMIN-only product modification
- Protected customer endpoints

### Shopping Cart
- Add products to cart
- Retrieve cart contents
- Update quantities
- Remove cart items
- Validate requested quantities against available stock

### Checkout and Orders
- Place orders using cart items
- Retrieve customer order history
- Retrieve individual order details
- Enforce order ownership
- Reduce product stock after checkout
- Clear purchased cart items
- Transactional checkout and rollback
- Concurrency protection against overselling

## Architecture

The application follows a layered backend architecture:

Client → Spring Security → Controller → Service → Repository → MySQL

- **Controller:** Handles REST requests and responses
- **Service:** Implements business logic
- **Repository:** Manages database access
- **Entity:** Represents persisted application data
- **DTO:** Defines API request and response structures

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/register | Register customer |
| POST | /api/auth/login | Login and receive JWT |

### Products

| Method | Endpoint | Description |
|---|---|---|
| GET | /products | Retrieve products |
| GET | /products/{id} | Retrieve product |
| GET | /products/search | Search products |
| GET | /products/category/{category} | Filter by category |
| GET | /products/price | Filter by price |
| GET | /products/paginated | Paginate and sort |
| POST | /products | Create product (ADMIN) |
| PUT | /products/{id} | Update product (ADMIN) |
| DELETE | /products/{id} | Delete product (ADMIN) |

### Shopping Cart

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/cart | Retrieve cart |
| POST | /api/cart/items | Add product |
| PUT | /api/cart/items/{productId} | Update quantity |
| DELETE | /api/cart/items/{productId} | Remove product |

### Checkout and Orders

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/checkout | Place order |
| GET | /api/orders | Customer order history |
| GET | /api/orders/{orderId} | Individual order details |

Protected endpoints require a JWT:

Authorization: Bearer YOUR_ACCESS_TOKEN

## Run with Docker

### Prerequisites
- Docker Desktop
- Docker Compose

### Setup

Create a private `.env` file in the project root with:

DB_PASSWORD=your_database_password
MYSQL_ROOT_PASSWORD=your_mysql_root_password
JWT_SECRET=your_secure_random_jwt_secret

Use strong, unique values. Do not commit `.env` to GitHub.

Start the application:

```bash
docker compose up --build -d
```

Check container status:

```bash
docker compose ps
```

The API is available at:

http://localhost:8080

Stop the containers without deleting database data:

```bash
docker compose down
```

## Run Locally

Prerequisites:
- Java 25
- MySQL 8

Create the `shop_api` database and configure the `shop_user` account.

Set `DB_PASSWORD` and `JWT_SECRET` in your environment.

Run:

```bash
./mvnw spring-boot:run
```

## Automated Testing

The project includes unit and integration tests covering:

- Product service operations
- Shopping cart functionality
- JWT authentication and authorization
- Checkout and order processing
- Database transaction rollback
- Concurrent checkout and stock protection

Integration tests use a separate MySQL database named `shop_api_test`.

To run the test suite:

```bash
./mvnw clean test
```

Database credentials and JWT configuration must be available as environment variables.

## Verified Functionality

- Customer registration: HTTP 201
- Customer login: HTTP 200
- ADMIN endpoint access: HTTP 200
- CUSTOMER product creation denied: HTTP 403
- Product creation: HTTP 201
- Shopping cart operations: HTTP 200/201/204
- Checkout: HTTP 201
- Order retrieval: HTTP 200
- Order ownership isolation: HTTP 404
- Insufficient stock request: HTTP 400
- Concurrent checkout integration test: Passed
- Transaction rollback integration test: Passed
- Maven automated test suite: BUILD SUCCESS

## Future Improvements

- OpenAPI / Swagger documentation
- Automated CI pipeline
- Database schema migrations
- Additional API integration tests

## Author

Shivani Patil

GitHub: https://github.com/shivanivp18/shop-api
