# Kids Book Explorer — Backend

REST API backend for the **Kids Book Explorer** full-stack application. Built with Spring Boot, it manages a catalog of children's books and serves data to the Angular frontend.

## Tech Stack

| Technology | Version |
|------------|---------|
| Java | 21 |
| Spring Boot | 3.5.15 |
| Spring Data JPA | — |
| MySQL | 8.x |
| Lombok | — |
| Maven | — |

## Prerequisites

- **JDK 21**
- **MySQL 8** running locally
- **Maven** (optional — the project includes the Maven Wrapper)

## Database Setup

1. Start MySQL and create the database:

```sql
CREATE DATABASE kids_book_explorer;
```

2. Update credentials in `src/main/resources/application.properties` if needed:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/kids_book_explorer?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=your_password
```

Hibernate creates/updates tables automatically (`spring.jpa.hibernate.ddl-auto=update`). Sample books are loaded from `src/main/resources/data.sql` on startup.

## Running the Application

**Windows:**

```bash
.\mvnw.cmd spring-boot:run
```

**macOS / Linux:**

```bash
./mvnw spring-boot:run
```

The API starts at **http://localhost:8080**.

### Build & run tests

```bash
./mvnw clean test
./mvnw clean package
java -jar target/explorer-0.0.1-SNAPSHOT.jar
```

## API Endpoints

Base path: `/api/books`

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/books` | List all books |
| `GET` | `/api/books/{id}` | Get a book by ID |
| `GET` | `/api/books/category/{category}` | Filter by category |
| `GET` | `/api/books/search?keyword={text}` | Search by title |
| `POST` | `/api/books` | Create a new book |
| `PUT` | `/api/books/{id}` | Update an existing book |
| `DELETE` | `/api/books/{id}` | Delete a book |

CORS is enabled for all origins so the Angular app can call the API from a different port.

### Book JSON shape

```json
{
  "id": 1,
  "title": "The Brave Little Star",
  "description": "A tiny star goes on an adventure...",
  "category": "Adventure",
  "imageUrl": "https://example.com/cover.jpg",
  "content": "Once upon a time..."
}
```

`title` and `category` are required. Omit `id` when creating a book.

### Example requests

```bash
# List all books
curl http://localhost:8080/api/books

# Search by title
curl "http://localhost:8080/api/books/search?keyword=dragon"

# Create a book
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"New Story","description":"A fun tale","category":"Adventure","imageUrl":"https://example.com/img.jpg","content":"Story text..."}'
```

## Project Structure

```
src/main/java/com/kidsbook/explorer/
├── ExplorerApplication.java    # Entry point
├── controller/
│   └── BookController.java     # REST endpoints
├── service/
│   └── BookService.java        # Business logic
├── repository/
│   └── BookRepository.java     # JPA data access
└── entity/
    └── Book.java               # JPA entity

src/main/resources/
├── application.properties      # App & DB configuration
└── data.sql                    # Seed data
```

## Configuration

| Property | Default | Description |
|----------|---------|-------------|
| `server.port` | `8080` | HTTP port |
| `spring.jpa.hibernate.ddl-auto` | `update` | Auto-create/update schema |
| `spring.jpa.show-sql` | `true` | Log SQL statements |
| `spring.jpa.open-in-view` | `false` | Disable OSIV (recommended for REST) |

## License

This project is part of the Kids Book Explorer full-stack learning application.
