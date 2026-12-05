# Product Inventory API

A RESTful Product Inventory API built with **Java 21, Spring Boot, PostgreSQL, and Spring Data JPA**.

This project provides endpoints to manage products, including creating, retrieving, updating, and deleting records. It also supports bulk creation, request validation, exception handling, pagination, and sorting.

## Technologies

- **Java 21**
- **Spring Boot**
- **Spring Web** – REST API development
- **Spring Data JPA** – Database access and persistence
- **PostgreSQL** – Relational database
- **Jakarta Validation** – Request validation
- **Maven** – Dependency management and build automation
- **Postman** – API testing

## Features

- Create a product
- Retrieve all products
- Retrieve a product by ID
- Update product information
- Update product prices
- Delete products
- Create multiple products in one request
- Validate incoming requests
- Centralized exception handling
- Pagination and sorting
- Custom paginated response DTOs
- PostgreSQL database integration

## Project Structure

```text
src/
├── main/
│   ├── java/ProductInventory/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── exception/
│   │   ├── mapper/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── service/
│   │   └── ProductInventoryApplication.java
│   └── resources/
│       └── application.properties
└── test/
```

The application follows a layered architecture:

```text
Client (Postman)
      |
      v
Controller
      |
      v
Service
      |
      v
Repository
      |
      v
PostgreSQL
```

DTOs are used to handle API requests and responses, while the mapper converts between DTOs and entities.

## Getting Started

### Prerequisites

Make sure you have installed:

- Java 21 or later
- PostgreSQL
- Git

### 1. Clone the repository

```bash
git clone https://github.com/AdilInm2000/product-inventory.git
cd product-inventory
```

### 2. Create the PostgreSQL database

Open PostgreSQL and create the database:

```sql
CREATE DATABASE product_inventory;
```

Connect to the database and create the products table:

```sql
CREATE TABLE products (
    id BIGINT PRIMARY KEY,
    name TEXT NOT NULL,
    category TEXT NOT NULL,
    price NUMERIC(10,2) NOT NULL CHECK (price > 0)
);
```

### 3. Configure database credentials

The application reads the database password from an environment variable.

On Linux:

```bash
export DB_PASSWORD="your_database_password"
```

Make sure your PostgreSQL username and database settings match those in `application.properties`.

**Important:** Never commit actual database passwords or other sensitive credentials to GitHub.

### 4. Run the application

Using the Maven Wrapper:

```bash
./mvnw spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## API Endpoints

Base URL:

```text
http://localhost:8080/api/products
```

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products` | Retrieve products |
| GET | `/api/products/{id}` | Retrieve a product by ID |
| POST | `/api/products` | Create a product |
| POST | `/api/products/bulk` | Create multiple products |
| PUT | `/api/products/{id}` | Update a product |
| PATCH | `/api/products/{id}/price` | Update product price |
| DELETE | `/api/products/{id}` | Delete a product |

## Example Requests

### Create a product

**POST** `/api/products`

```json
{
    "id": 1,
    "name": "Laptop",
    "category": "Electronics",
    "price": 899.99
}
```

### Update a product

**PUT** `/api/products/1`

```json
{
    "name": "Gaming Laptop",
    "category": "Electronics",
    "price": 1199.99
}
```

### Update product price

**PATCH** `/api/products/1/price`

```json
{
    "price": 999.99
}
```

### Retrieve products with pagination

```http
GET /api/products?page=0&size=10
```

### Sort products by price

Ascending:

```http
GET /api/products?sort=price,asc
```

Descending:

```http
GET /api/products?sort=price,desc
```

You can combine pagination and sorting:

```http
GET /api/products?page=0&size=5&sort=name,asc
```

The API returns a custom paginated response containing:

- `content` – Products on the current page
- `currentPage` – Current page index
- `pageSize` – Number of products per page
- `totalElements` – Total number of products
- `totalPages` – Total number of available pages

## Error Handling

The application uses centralized exception handling through `@RestControllerAdvice`.

Examples of HTTP responses:

| Status Code | Meaning |
|---|---|
| 200 | OK |
| 201 | Created |
| 204 | No Content |
| 400 | Bad Request |
| 404 | Not Found |

Validation errors return information about the fields that failed validation.

## Testing

The API can be tested using Postman.

Make sure the Spring Boot application and PostgreSQL database are running before sending requests.

## Future Improvements

Planned enhancements include:

- Filtering products by category
- Advanced search functionality
- Automated integration tests
- Improved API documentation with Swagger/OpenAPI
- Authentication and authorization

## Author

**Adil**

GitHub: [@AdilInm2000](https://github.com/AdilInm2000)