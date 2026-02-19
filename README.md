# 🏬 Store Management System

A full-stack Store Management System built using **Spring Boot**, **React**, and **PostgreSQL**.  
The application enables secure user authentication, role-based authorization, and efficient store operations management.

---

## 🚀 Tech Stack

**Backend**
- Spring Boot
- Spring Data JPA
- JWT Authentication
- AOP Logging

**Frontend**
- React
- Protected Routes
- Axios (API Integration)

**Database**
- PostgreSQL

**Tools**
- Git
- Maven

---

## 📌 Features

✔ User Authentication (JWT-based)  
✔ Role-Based Access Control (RBAC)  
✔ RESTful API Design  
✔ CRUD Operations  
✔ Secure Token Handling  
✔ Layered Backend Architecture  
✔ Protected Frontend Routes  

---

## 🏗️ Architecture

The backend follows a **layered architecture**:

Controller → Service → Repository

- **Controller Layer**  
  Handles HTTP requests & responses via REST APIs

- **Service Layer**  
  Contains business logic and validations

- **Repository Layer**  
  Abstracts database access using Spring Data JPA

---

## ⚙️ Setup Instructions

### 🔹 Backend

```bash
mvn spring-boot:run
