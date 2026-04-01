# Finance Dashboard Backend

## Overview

This project implements a backend system for a finance dashboard where users can manage financial records and view summary analytics. The system supports role-based behavior for different users and provides APIs for managing financial transactions and generating dashboard insights.

The backend is built using Spring Boot and follows a layered architecture to maintain clean separation of concerns between controllers, services, repositories, and models.

---

## Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven

---

## Project Architecture

The project follows a typical Spring Boot layered architecture.

```
src/main/java/com/example/finance_dashboard_backend

Controller
    DashboardController
    FinancialRecordController
    UserController

Service
    DashboardService
    FinancialRecordService
    UserService

Repository
    FinancialRecordRepo
    UserRepo

Model
    FinancialRecord
    User
    Role
```

Each layer has a clear responsibility:

* Controllers handle HTTP requests and responses
* Services contain business logic
* Repositories interact with the database
* Models represent database entities

---

## Features Implemented

### User and Role Management

* Create users
* Assign roles (Viewer, Analyst, Admin)
* Manage user status

### Financial Records Management

* Create financial records
* Retrieve records
* Update records
* Delete records

Each financial record contains:

* Amount
* Type (Income / Expense)
* Category
* Date
* Notes

### Record Filtering

Financial records can be filtered by type.

Example:

```
GET /records/type/income
```

### Dashboard Summary APIs

The backend provides aggregated financial insights:

* Total Income
* Total Expenses
* Net Balance

Example APIs:

```
GET /dashboard/income
GET /dashboard/expense
GET /dashboard/balance
```

### Input Validation

Validation is implemented using Jakarta Validation annotations to ensure valid input data.

### Data Persistence

Data is stored using a MySQL relational database and managed through Spring Data JPA.

---

## API Endpoints

### User APIs

Create User

```
POST /users
```

Get All Users

```
GET /users
```

---

### Financial Record APIs

Create Record

```
POST /records
```

Get All Records

```
GET /records
```

Update Record

```
PUT /records/{id}
```

Delete Record

```
DELETE /records/{id}
```

Filter Records by Type

```
GET /records/type/{type}
```

---

### Dashboard APIs

Total Income

```
GET /dashboard/income
```

Total Expenses

```
GET /dashboard/expense
```

Net Balance

```
GET /dashboard/balance
```

---

## Database Configuration

Update the database configuration inside:

```
src/main/resources/application.properties
```

Example configuration:

```
spring.datasource.url=jdbc:mysql://localhost:3306/finance_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Make sure the database exists before running the application.

```
CREATE DATABASE finance_db;
```

---

## Running the Project

1. Clone the repository

```
git clone https://github.com/your-username/finance-dashboard-backend.git
```

2. Open the project in an IDE such as IntelliJ IDEA or VS Code.

3. Configure the database connection in `application.properties`.

4. Run the Spring Boot application:

```
FinanceDashboardBackendApplication
```

The server will start at:

```
http://localhost:8080
```

---

## Testing APIs

The APIs can be tested using tools such as:

* Postman
* curl
* REST clients

Example request:

```
POST /records
```

Body:

```
{
  "amount": 5000,
  "type": "income",
  "category": "salary",
  "date": "2026-04-01",
  "notes": "Monthly salary"
}
```

---

## Possible Improvements

Future enhancements could include:

* Authentication using JWT
* Role-based security using Spring Security
* Pagination and advanced filtering
* Swagger API documentation
* Unit and integration tests

---

## Author

Abhishek Paul Valeti
Backend Developer Intern Assignment
