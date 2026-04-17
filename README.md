# 👨‍💼 Employee Management System

A Spring Boot based **Employee Management System** that performs CRUD operations using **Spring Boot, Spring Data JPA, and PostgreSQL**.

---

# 🚀 Features

- Add Employee  
- View Employee  
- Update Employee  
- Delete Employee  
- Exception Handling  
- Custom Response Structure  
- REST API Architecture  

---

# 🛠 Technologies Used

- Java ☕  
- Spring Boot 🌱  
- Spring Data JPA 📦  
- PostgreSQL 🐘  
- Maven ⚙️  
- REST API 🌐  

---

# 🏗 Project Architecture

This project follows **Layered Architecture**:

```
Client
  ↓
Controller
  ↓
Service
  ↓
DAO
  ↓
Repository
  ↓
Database (PostgreSQL)
```

---

# 📁 Project Structure

```
EmployeeManagement
│
├── controller
├── service
├── dao
├── repository
├── entity
├── dto
├── exception
└── application.properties
```

---

# ⚙️ Setup Instructions

## 1. Clone Repository

```
git clone https://github.com/your-username/EmployeeManagement.git
```

---

## 2. Open in Eclipse

- Open Eclipse  
- File → Import  
- Existing Maven Project  
- Select Project Folder  
- Click Finish  

---

## 3. Configure Database

Create Database in PostgreSQL:

```sql
CREATE DATABASE employeemanagement;
```

Update **application.properties**

```
spring.datasource.url=jdbc:postgresql://localhost:5432/employeemanagement
spring.datasource.username=postgres
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
server.port=8081
```

---

## 4. Run Project

Run Main Class:

```
EmployeeManagementApplication.java
```

Right Click → **Run As → Spring Boot App**

---

# 📌 API Endpoints

## ➕ Save Employee

```
POST /employee
```

Request Body:

```json
{
  "name": "Rahul",
  "email": "rahul@gmail.com",
  "salary": 50000
}
```

---

## 📖 Get Employee

```
GET /employee/{id}
```

---

## ✏️ Update Employee

```
PUT /employee
```

---

## ❌ Delete Employee

```
DELETE /employee/{id}
```

---

# 📦 Response Structure

Example Response:

```json
{
  "statuscode": 200,
  "message": "Success",
  "data": {}
}
```

---

# ⚠️ Exception Handling

Custom Exception:

- IdDoesNotPresentException  

Global Exception Handler:

- ApplicationExceptionHandler  

---

# 🔁 Project Flow

```
Client Request
     ↓
Controller
     ↓
Service
     ↓
DAO
     ↓
Repository
     ↓
Database
```

---

# 👨‍💻 Author

**Rahul Kumar**

---

# ⭐ Support

If you like this project, give it a ⭐ on GitHub
