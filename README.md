# Student Management System

Spring Boot · Hibernate/JPA · H2 · Thymeleaf

## Prerequisites

| Tool | Minimum version |
|------|-----------------|
| Java JDK | 17 |
| Maven  | 3.8+ (or use `./mvnw`) |

### Install on Arch/Garuda Linux
```bash
sudo pacman -S jdk17-openjdk maven
```

## Run the application

```bash
mvn spring-boot:run

```

Then open: **http://localhost:8080/**

## H2 Database Console

Available at **http://localhost:8080/h2-console**

| Field | Value |
|-------|-------|
| JDBC URL | `jdbc:h2:mem:studentdb` |
| User | `sa` |
| Password | *(empty)* |

## REST API

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET`  | `/api/students` | All students |
| `POST` | `/api/students` | Create student (JSON body) |
| `GET`  | `/api/students/{id}` | Get by ID |
| `GET`  | `/api/students?course=X` | Filter by course |


## Project Structure

```
src/main/java/com/lab/studentmanagement/
├── StudentManagementApplication.java   ← Entry point
├── model/
│   └── Student.java                    ← JPA entity
├── repository/
│   └── StudentRepository.java          ← Spring Data JPA
├── service/
│   └── StudentService.java             ← Business logic
└── controller/
    ├── HomeController.java             ← MVC (Thymeleaf pages)
    └── StudentController.java          ← REST API (/api/students)

src/main/resources/
├── application.properties
└── templates/
    └── index.html                      ← Home page (form + table)
```
