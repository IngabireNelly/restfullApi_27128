# Question 1: Library Book Management API

## Project Information
- **Port**: 8081
- **Base URL**: `http://localhost:8081/api/books`
- **Package**: `auca.ac.rw.library`

## API Endpoints

### 1. GET All Books
**Endpoint**: `GET /api/books`

**Description**: Retrieves all books from the library.

**Response**: 200 OK
```json
[
  {
    "id": 1,
    "title": "Clean Code",
    "author": "Robert Martin",
    "isbn": "978-0132350884",
    "available": true
  }
]
```

**Screenshot**:
![GET All Books](screenshots/get-all-books.png)

---

### 2. GET Book by ID
**Endpoint**: `GET /api/books/{id}`

**Description**: Retrieves a specific book by its ID.

**Example**: `GET /api/books/1`

**Response**: 200 OK

**Screenshot**:
![GET Book by ID](screenshots/get-book-by-id.png)

---

### 3. POST Create New Book
**Endpoint**: `POST /api/books`

**Description**: Creates a new book in the library.

**Request Body**:
```json
{
  "title": "Effective Java",
  "author": "Joshua Bloch",
  "isbn": "978-0134685991",
  "available": true
}
```

**Response**: 200 OK (returns created book with ID)

**Screenshot**:
![POST Create Book](screenshots/post-create-book.png)

---

### 4. PUT Update Book
**Endpoint**: `PUT /api/books/{id}`

**Description**: Updates an existing book.

**Example**: `PUT /api/books/1`

**Request Body**:
```json
{
  "title": "Clean Code - Updated",
  "author": "Robert Martin",
  "isbn": "978-0132350884",
  "available": false
}
```

**Screenshot**:
![PUT Update Book](screenshots/put-update-book.png)

---

### 5. DELETE Book
**Endpoint**: `DELETE /api/books/{id}`

**Description**: Deletes a book from the library.

**Example**: `DELETE /api/books/2`

**Response**: "Book deleted successfully"

**Screenshot**:
![DELETE Book](screenshots/delete-book.png)

---

## How to Run

1. Navigate to project directory:
```bash
cd question1-library-api/question1-library-api
```

2. Run the application:
```bash
.\mvnw.cmd spring-boot:run
```

3. Application will start on port 8081

## Testing

Use Postman or any REST client to test the endpoints at:
`http://localhost:8081/api/books`

## Technologies Used
- Java 25
- Spring Boot 4.0.2
- Spring Web
- Maven