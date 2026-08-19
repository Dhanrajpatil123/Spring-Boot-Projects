# E-Commerce Order Management API

A complete, layered REST API built with **Spring Boot 3**, **Spring Security** (session/cookie-based auth), and **Spring Data JPA / MySQL**. Built to demonstrate a production-style backend architecture: DTOs, service interfaces + implementations, repositories, custom exceptions, centralized error handling, and role-based authorization.

## Tech stack

- Java 17, Spring Boot 3.3
- Spring Web, Spring Data JPA, Spring Security, Bean Validation
- MySQL
- Lombok
- springdoc-openapi (Swagger UI)

## Architecture

```
config/            SecurityConfig, OpenApiConfig, DataInitializer
controller/         REST endpoints
dto/request/        Validated request payloads
dto/response/       Response payloads (never expose entities directly)
model/              JPA entities
repository/         Spring Data JPA repositories
service/            Service interfaces
service/impl/       Service implementations (business logic)
exception/custom/   Domain-specific exceptions
exception/handler/  @RestControllerAdvice global exception handler
security/           UserDetails, UserDetailsService
mapper/             Entity <-> DTO mapping
util/                Shared constants
```

## Authentication model (session/cookie based - no JWT)

1. `POST /api/auth/register` — public, creates a new `USER` account.
2. `POST /api/auth/login` — send an `Authorization: Basic base64(email:password)` header. On success, Spring Security opens an HTTP session and the response sets a session cookie (`ECOMMERCE_SESSION`).
3. All subsequent requests just need that cookie — Postman and browsers resend it automatically, no need to keep sending the Basic Auth header.
4. `POST /api/auth/logout` — invalidates the session.

A default admin account is seeded on first startup:
- email: `admin@example.com`
- password: `admin123`
(configurable via `ADMIN_EMAIL` / `ADMIN_PASSWORD` env vars — change these before any real deployment)

> Note: CSRF protection is disabled for ease of testing via Postman/curl. If you expose this to browser-based frontends that rely on cookies for auth, re-enable CSRF token handling (`CookieCsrfTokenRepository`) — see Spring Security docs.

## Getting started

### 1. Prerequisites
- JDK 17+
- Maven 3.8+
- MySQL running locally (or update `DB_HOST` etc.)

### 2. Configure the database
By default it connects to `jdbc:mysql://localhost:3306/ecommerce_db` (auto-created) with user `root` / password `root`. Override via environment variables:

```bash
export DB_HOST=localhost
export DB_PORT=3306
export DB_NAME=ecommerce_db
export DB_USERNAME=root
export DB_PASSWORD=your_password
```

### 3. Run
```bash
mvn spring-boot:run
```
The API starts on `http://localhost:8080`. Swagger UI: `http://localhost:8080/swagger-ui.html`.

## Sample requests (curl)

**Register**
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Jane Doe","email":"jane@example.com","password":"secret123"}'
```

**Login (establishes a session cookie; -c saves it to cookies.txt)**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -u jane@example.com:secret123 \
  -c cookies.txt
```

**Create a category (admin only — login as admin first to get its cookie)**
```bash
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -b admin_cookies.txt \
  -d '{"name":"Electronics","description":"Gadgets and devices"}'
```

**Create a product (admin only)**
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -b admin_cookies.txt \
  -d '{"name":"Wireless Mouse","description":"Ergonomic mouse","price":19.99,"stock":100,"categoryId":1}'
```

**Browse products (public, paginated/searchable)**
```bash
curl "http://localhost:8080/api/products?search=mouse&pageNo=0&pageSize=10&sortBy=price&sortDir=asc"
```

**Place an order (authenticated user)**
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -b cookies.txt \
  -d '{"items":[{"productId":1,"quantity":2}]}'
```

**View my orders**
```bash
curl "http://localhost:8080/api/orders/my" -b cookies.txt
```

**Cancel an order**
```bash
curl -X PUT http://localhost:8080/api/orders/1/cancel -b cookies.txt
```

**Admin: update order status**
```bash
curl -X PUT http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -b admin_cookies.txt \
  -d '{"status":"SHIPPED"}'
```

## Endpoint summary

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | /api/auth/register | Public | Register a new user |
| POST | /api/auth/login | Basic Auth | Log in, get session cookie |
| POST | /api/auth/logout | Authenticated | Invalidate session |
| GET | /api/categories | Public | List categories |
| GET | /api/categories/{id} | Public | Get one category |
| POST | /api/categories | Admin | Create category |
| PUT | /api/categories/{id} | Admin | Update category |
| DELETE | /api/categories/{id} | Admin | Delete category |
| GET | /api/products | Public | List/search/filter products (paginated) |
| GET | /api/products/{id} | Public | Get one product |
| POST | /api/products | Admin | Create product |
| PUT | /api/products/{id} | Admin | Update product |
| DELETE | /api/products/{id} | Admin | Delete product |
| POST | /api/orders | User/Admin | Place an order (validates & decrements stock) |
| GET | /api/orders/my | User/Admin | List my orders (paginated) |
| GET | /api/orders/{id} | User/Admin | Get one order (owner or admin only) |
| PUT | /api/orders/{id}/cancel | User/Admin | Cancel an order (restocks items) |
| GET | /api/orders | Admin | List all orders (paginated) |
| PUT | /api/orders/{id}/status | Admin | Update order status |

## Key implementation details worth mentioning in an interview

- **DTO/Entity separation** — entities never leave the service layer; controllers only see DTOs.
- **Stock integrity** — placing an order decrements stock inside a `@Transactional` method and validates availability first, throwing `InsufficientStockException` (→ 400) if not enough stock. Cancelling restocks the items.
- **Ownership checks** — a regular user can only view/cancel their own orders; an admin can act on any order (`UnauthorizedActionException` → 403 otherwise).
- **Order state machine** — cancel only allowed from `PENDING`/`CONFIRMED`; terminal states (`CANCELLED`, `DELIVERED`) reject further transitions (`InvalidOrderStateException` → 400).
- **Centralized error handling** — a single `@RestControllerAdvice` maps every exception type (including Bean Validation failures) to a consistent JSON error shape with field-level messages.
- **Pagination & search** — `/api/products` supports `search`, `categoryId`, `pageNo`, `pageSize`, `sortBy`, `sortDir`.
