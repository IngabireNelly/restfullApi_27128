# Question 6: User Profile API (BONUS)

## Project Information
- **Port**: 8086
- **Base URL**: `http://localhost:8086/api/users`
- **Package**: `auca.ac.rw.question6_userprofile_api`

## Special Feature: Wrapped API Responses

This API uses **ApiResponse wrapper** for all responses:
```json
{
  "success": true/false,
  "message": "Description of the result",
  "data": { ... actual data ... }
}
```

## API Endpoints

### 1. GET All Users
**Endpoint**: `GET /api/users`

**Description**: Retrieves all user profiles with wrapped response.

**Response**: 200 OK
```json
{
  "success": true,
  "message": "Users retrieved successfully",
  "data": [...]
}
```

**Screenshot**:
![GET All Users](screenshots/get-all-users.png)

---

### 2. GET User by ID
**Endpoint**: `GET /api/users/{id}`

**Description**: Retrieves a specific user profile.

**Example**: `GET /api/users/1`

**Screenshot**:
![GET User by ID](screenshots/get-user-by-id.png)

---

### 3. GET Active Users
**Endpoint**: `GET /api/users/active`

**Description**: Retrieves only active user profiles.

**Screenshot**:
![GET Active Users](screenshots/get-active-users.png)

---

### 4. GET User by Username
**Endpoint**: `GET /api/users/username/{username}`

**Description**: Finds a user by their username.

**Example**: `GET /api/users/username/johndoe`

**Screenshot**:
![GET User by Username](screenshots/get-user-by-username.png)

---

### 5. POST Create New User
**Endpoint**: `POST /api/users`

**Description**: Creates a new user profile.

**Request Body**:
```json
{
  "username": "emmawatson",
  "email": "emma@example.com",
  "fullName": "Emma Watson",
  "bio": "Full-stack Developer",
  "profilePicture": "https://example.com/pic4.jpg",
  "active": true
}
```

**Response**:
```json
{
  "success": true,
  "message": "User created successfully",
  "data": { ... }
}
```

**Screenshot**:
![POST Create User](screenshots/post-create-user.png)

---

### 6. PUT Update User
**Endpoint**: `PUT /api/users/{id}`

**Description**: Updates an existing user profile.

**Example**: `PUT /api/users/1`

**Screenshot**:
![PUT Update User](screenshots/put-update-user.png)

---

### 7. DELETE User
**Endpoint**: `DELETE /api/users/{id}`

**Description**: Deletes a user profile.

**Example**: `DELETE /api/users/3`

**Response**:
```json
{
  "success": true,
  "message": "User deleted successfully",
  "data": null
}
```

**Screenshot**:
![DELETE User](screenshots/delete-user.png)

---

## How to Run
```bash
cd question6-userprofile-api/question6-userprofile-api
.\mvnw.cmd spring-boot:run
```

Application will start on port 8086

## Technologies Used
- Java 25
- Spring Boot 4.0.2
- Spring Web
- Maven

## Bonus Features
- ✅ Wrapped API responses with ApiResponse model
- ✅ Success/failure indicators
- ✅ Descriptive messages
- ✅ Clean error handling