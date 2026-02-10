# Question 5: Task Management API

## Project Information
- **Port**: 8085
- **Base URL**: `http://localhost:8085/api/tasks`
- **Package**: `auca.ac.rw.question5_task_api`

## API Endpoints

### 1. GET All Tasks
**Endpoint**: `GET /api/tasks`

**Description**: Retrieves all tasks.

**Response**: 200 OK
```json
[
  {
    "id": 1,
    "title": "Complete Project",
    "description": "Finish the Spring Boot project",
    "status": "IN_PROGRESS",
    "priority": "HIGH",
    "dueDate": "2026-02-15"
  }
]
```

**Screenshot**:
![GET All Tasks](screenshots/get-all-tasks.png)

---

### 2. GET Task by ID
**Endpoint**: `GET /api/tasks/{id}`

**Description**: Retrieves a specific task by its ID.

**Example**: `GET /api/tasks/1`

**Screenshot**:
![GET Task by ID](screenshots/get-task-by-id.png)

---

### 3. GET Tasks by Status
**Endpoint**: `GET /api/tasks/status/{status}`

**Description**: Retrieves tasks filtered by status.

**Example**: `GET /api/tasks/status/TODO`

**Statuses**: TODO, IN_PROGRESS, COMPLETED

**Screenshot**:
![GET Tasks by Status](screenshots/get-tasks-by-status.png)

---

### 4. GET Tasks by Priority
**Endpoint**: `GET /api/tasks/priority/{priority}`

**Description**: Retrieves tasks filtered by priority level.

**Example**: `GET /api/tasks/priority/HIGH`

**Priorities**: LOW, MEDIUM, HIGH

**Screenshot**:
![GET Tasks by Priority](screenshots/get-tasks-by-priority.png)

---

### 5. POST Create New Task
**Endpoint**: `POST /api/tasks`

**Description**: Creates a new task.

**Request Body**:
```json
{
  "title": "Deploy Application",
  "description": "Deploy to production server",
  "status": "TODO",
  "priority": "HIGH",
  "dueDate": "2026-02-25"
}
```

**Screenshot**:
![POST Create Task](screenshots/post-create-task.png)

---

### 6. PUT Update Task
**Endpoint**: `PUT /api/tasks/{id}`

**Description**: Updates an existing task.

**Example**: `PUT /api/tasks/1`

**Screenshot**:
![PUT Update Task](screenshots/put-update-task.png)

---

### 7. DELETE Task
**Endpoint**: `DELETE /api/tasks/{id}`

**Description**: Deletes a task.

**Example**: `DELETE /api/tasks/2`

**Response**: "Task deleted successfully"

**Screenshot**:
![DELETE Task](screenshots/delete-task.png)

---

## How to Run
```bash
cd question5-task-api/question5-task-api
.\mvnw.cmd spring-boot:run
```

Application will start on port 8085

## Technologies Used
- Java 25
- Spring Boot 4.0.2
- Spring Web
- Maven