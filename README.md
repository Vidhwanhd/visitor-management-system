# Visitor Management System

## 📌 Overview

Visitor Management System is a RESTful microservice built using Spring Boot 3.x and Java 17+.

It allows offices or apartments to manage visitor records with full CRUD functionality.

The system supports:

- Create Visitor
- Retrieve All Visitors
- Retrieve Visitor by ID
- Update Visitor
- Delete Visitor
- Search Visitor by Last Name

The project follows a layered architecture with proper validation and global exception handling.

---

## 🚀 Tech Stack

- Java 17+
- Spring Boot 3.x
- Spring Data JPA
- H2 In-Memory Database
- Maven
- Lombok
- Swagger (SpringDoc OpenAPI)
- REST API

---

## 🏗 Architecture

The application follows a clean layered structure:

- Controller Layer → Handles HTTP requests
- Service Layer → Contains business logic
- Repository Layer → Database interaction using JPA
- Entity Layer → Maps Java objects to database tables
- Global Exception Handler → Centralized error handling

---

## 📂 Project Structure

```
com.assignment.visitormanagement
│
├── config
├── controller
├── service
├── repository
├── entity
├── exception
└── VisitorManagementApplication.java
```

---

## ▶ How to Run the Application

### 1️⃣ Clone the Repository

```
git clone https://github.com/Vidhwanhd/visitor-management-system.git
```

### 2️⃣ Navigate to Project Folder

```
cd visitormanagement
```

### 3️⃣ Run the Application

Using Maven:

```
mvn spring-boot:run
```

OR

Run `VisitorManagementApplication.java` directly from your IDE.

---

## 🌐 Application URLs

| Feature | URL |
|----------|------|
| Swagger UI | http://localhost:8080/swagger-ui/index.html |
| Get All Visitors | http://localhost:8080/api/visitors |
| H2 Console | http://localhost:8080/h2-console |

---

## 🗄 H2 Database Configuration

- JDBC URL: `jdbc:h2:mem:visitordb`
- Username: `sa`
- Password: (leave empty)

---

## 📬 API Endpoints

| Method | Endpoint | Description |
|--------|----------|------------|
| POST | /api/visitors | Create visitor |
| GET | /api/visitors | Get all visitors |
| GET | /api/visitors/{id} | Get visitor by ID |
| PUT | /api/visitors/{id} | Update visitor |
| DELETE | /api/visitors/{id} | Delete visitor |
| GET | /api/visitors/search?lastName= | Search by last name |

---

## 🧪 Sample Request JSON

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "phone": "9876543210",
  "company": "Acme Pvt Ltd",
  "idCardNumber": "AB123456",
  "vehicleNumber": "KA01AB1234"
}
```

---

## ✅ Features Implemented

- Full CRUD operations
- Search functionality
- Input validation using annotations
- Global exception handling
- Proper HTTP status codes
- Clean layered architecture
- Swagger API documentation

