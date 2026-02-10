# Question 2: Student Registration API

## Project Information
- **Port**: 8082
- **Base URL**: `http://localhost:8082/api/students`
- **Package**: `auca.ac.rw.question2_student_api`

## API Endpoints

### 1. GET All Students
**Endpoint**: `GET /api/students`

**Description**: Retrieves all registered students.

**Response**: 200 OK
```json
[
  {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@auca.ac.rw",
    "studentId": "STU001",
    "major": "Computer Science"
  }
]
```

**Screenshot**:
![GET All Students](screenshots/get-all-students.png)

---

### 2. GET Student by ID
**Endpoint**: `GET /api/students/{id}`

**Description**: Retrieves a specific student by their ID.

**Example**: `GET /api/students/1`

**Response**: 200 OK

**Screenshot**:
![GET Student by ID](screenshots/get-student-by-id.png)

---

### 3. GET Students by Major
**Endpoint**: `GET /api/students/major/{major}`

**Description**: Retrieves all students enrolled in a specific major.

**Example**: `GET /api/students/major/Computer Science`

**Response**: 200 OK

**Screenshot**:
![GET Students by Major](screenshots/get-students-by-major.png)

---

### 4. POST Register New Student
**Endpoint**: `POST /api/students`

**Description**: Registers a new student in the system.

**Request Body**:
```json
{
  "firstName": "Alice",
  "lastName": "Williams",
  "email": "alice.w@auca.ac.rw",
  "studentId": "STU004",
  "major": "Computer Science"
}
```

**Response**: 200 OK (returns created student with ID)

**Screenshot**:
![POST Register Student](screenshots/post-register-student.png)

---

### 5. PUT Update Student
**Endpoint**: `PUT /api/students/{id}`

**Description**: Updates an existing student's information.

**Example**: `PUT /api/students/1`

**Request Body**:
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe.updated@auca.ac.rw",
  "studentId": "STU001",
  "major": "Software Engineering"
}
```

**Screenshot**:
![PUT Update Student](screenshots/put-update-student.png)

---

### 6. DELETE Student
**Endpoint**: `DELETE /api/students/{id}`

**Description**: Removes a student from the system.

**Example**: `DELETE /api/students/3`

**Response**: "Student deleted successfully"

**Screenshot**:
![DELETE Student](screenshots/delete-student.png)

---

## How to Run

1. Navigate to project directory:
```bash
cd question2-student-api/question2-student-api
```

2. Run the application:
```bash
.\mvnw.cmd spring-boot:run
```

3. Application will start on port 8082

## Testing

Use Postman or any REST client to test the endpoints at:
`http://localhost:8082/api/students`

## Technologies Used
- Java 25
- Spring Boot 4.0.2
- Spring Web
- Maven