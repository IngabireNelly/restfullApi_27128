# Question 3: Restaurant Menu API

## Project Information
- **Port**: 8083
- **Base URL**: `http://localhost:8083/api/menu`
- **Package**: `auca.ac.rw.question3_restaurant_api`

## API Endpoints

### 1. GET All Menu Items
**Endpoint**: `GET /api/menu`

**Description**: Retrieves all items from the restaurant menu.

**Response**: 200 OK
```json
[
  {
    "id": 1,
    "name": "Margherita Pizza",
    "category": "Main Course",
    "price": 12.99,
    "available": true
  }
]
```

**Screenshot**:
![GET All Menu Items](screenshots/get-all-menu-items.png)

---

### 2. GET Menu Item by ID
**Endpoint**: `GET /api/menu/{id}`

**Description**: Retrieves a specific menu item by its ID.

**Example**: `GET /api/menu/1`

**Response**: 200 OK

**Screenshot**:
![GET Menu Item by ID](screenshots/get-menu-item-by-id.png)

---

### 3. GET Menu Items by Category
**Endpoint**: `GET /api/menu/category/{category}`

**Description**: Retrieves all menu items in a specific category.

**Example**: `GET /api/menu/category/Main Course`

**Categories**: Main Course, Appetizer, Dessert

**Response**: 200 OK

**Screenshot**:
![GET Menu Items by Category](screenshots/get-menu-by-category.png)

---

### 4. POST Create New Menu Item
**Endpoint**: `POST /api/menu`

**Description**: Adds a new item to the restaurant menu.

**Request Body**:
```json
{
  "name": "Grilled Salmon",
  "category": "Main Course",
  "price": 18.99,
  "available": true
}
```

**Response**: 200 OK (returns created menu item with ID)

**Screenshot**:
![POST Create Menu Item](screenshots/post-create-menu-item.png)

---

### 5. PUT Update Menu Item
**Endpoint**: `PUT /api/menu/{id}`

**Description**: Updates an existing menu item.

**Example**: `PUT /api/menu/1`

**Request Body**:
```json
{
  "name": "Margherita Pizza - Special",
  "category": "Main Course",
  "price": 14.99,
  "available": true
}
```

**Screenshot**:
![PUT Update Menu Item](screenshots/put-update-menu-item.png)

---

### 6. DELETE Menu Item
**Endpoint**: `DELETE /api/menu/{id}`

**Description**: Removes a menu item from the restaurant menu.

**Example**: `DELETE /api/menu/2`

**Response**: "Menu item deleted successfully"

**Screenshot**:
![DELETE Menu Item](screenshots/delete-menu-item.png)

---

## How to Run

1. Navigate to project directory:
```bash
cd question3-restaurant-api/question3-restaurant-api
```

2. Run the application:
```bash
.\mvnw.cmd spring-boot:run
```

3. Application will start on port 8083

## Testing

Use Postman or any REST client to test the endpoints at:
`http://localhost:8083/api/menu`

## Technologies Used
- Java 25
- Spring Boot 4.0.2
- Spring Web
- Maven

## Sample Menu Categories
- **Main Course**: Pizzas, Pastas, Grilled dishes
- **Appetizer**: Salads, Soups, Starters
- **Dessert**: Cakes, Ice cream, Tiramisu