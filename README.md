# 🚀 Job Application Tracker

A Spring Boot REST API that helps users manage and track job applications from different companies. The application provides complete CRUD operations, pagination, searching, filtering, dashboard statistics, custom JPQL/Native SQL queries, Swagger documentation, and cloud deployment using Render with Neon PostgreSQL.

---

## ✨ Features

- Add, update, delete and view job applications
- Search applications by company name
- Filter by application status
- Filter by location
- Search by company name and status
- Search by package offered
- Search by application date range
- Pagination and sorting
- Dashboard statistics
    - Total Applications
    - Average Package
    - Highest Package
    - Lowest Package
- JPQL Queries
- Native SQL Queries
- Global Exception Handling
- Request Validation
- API Documentation using Swagger UI
- Logging using SLF4J
- PostgreSQL (Neon Cloud Database)
- Cloud Deployment using Render

---

## 🛠 Tech Stack

Backend

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate

Database

- PostgreSQL
- Neon Cloud Database

Documentation

- Swagger / OpenAPI

Build Tool

- Maven

Deployment

- Render

---

## 📂 Project Structure

```
src
 ├── controller
 ├── dto
 ├── entity
 ├── exception
 ├── repository
 ├── service
 └── config
```

---

## 📖 API Documentation

After running the application locally

```
http://localhost:8087/JobApplicationTracker/swagger-ui/index.html
```

Live Swagger

```
https://job-application-tracker-8z9j.onrender.com/JobApplicationTracker/swagger-ui/index.html
```

---

## 🌐 Live Demo

Application

```
https://job-application-tracker-8z9j.onrender.com/JobApplicationTracker/swagger-ui/index.html
```

---

## ⚙️ Running Locally

Clone the repository

```bash
git clone https://github.com/arujain15/job-application-tracker.git
```

Move into the project

```bash
cd job-application-tracker
```

Configure the following environment variables

```
SPRING_DATASOURCE_URL

SPRING_DATASOURCE_USERNAME

SPRING_DATASOURCE_PASSWORD
```

Run

```bash
./mvnw spring-boot:run
```

Windows

```bash
mvnw.cmd spring-boot:run
```

---

## 📊 Database

This project uses Neon PostgreSQL as the cloud database.

Hibernate automatically manages schema updates using

```
spring.jpa.hibernate.ddl-auto=update
```

---

## 📌 Logging

SLF4J logging has been added for important operations such as

- Creating applications
- Updating applications
- Deleting applications
- Dashboard statistics
- Search operations

---

## 🚀 Future Improvements

- Thymeleaf Frontend
- User Authentication
- Dashboard Charts
- File Upload (Resume)
- Email Notifications
- Docker Compose
- Unit Testing
- CI/CD Pipeline

---

## 👨‍💻 Author

Arushi Jain

GitHub

GitHub: [arujain15](https://github.com/arujain15)
