# 🎓 Student Management System — Spring Boot + JavaFX

**Course Assignment | Programming 3 (CSCI 2308) | Islamic University of Gaza**

---

## 📋 About This Project

This is a **Chapter 6 Homework Assignment** for the course *Programming 3 (CSCI 2308)*, taught by **Dr. Abdelkareem Alashqar** at the Islamic University of Gaza, 2nd Semester 2025/2026.

The project is a full **Student Management System** that combines:
- **Spring Boot** — for REST API and dependency management
- **JavaFX** — for the desktop GUI
- **JPA / Hibernate** — for database operations
- **MySQL** — as the database

---

## 👤 Student Info

| Field | Details |
|---|---|
| **Name** | Abd Al-Rhman Saleem Al Nawati |
| **ID** | 120230777 |
| **Course** | Programming 3 — CSCI 2308 |
| **Instructor** | Dr. Abdelkareem Alashqar |
| **Semester** | 2nd Semester 2025/2026 |

---

## 🚀 Features

- ✅ **Add** a new student
- ✅ **View** all students in a table
- ✅ **Update** existing student data
- ✅ **Delete** a student
- ✅ **Register** a student in a course
- ✅ **Run custom JPQL queries**
- ✅ **REST API** endpoint to show all students via browser (`/showall`)

---

## 🗂️ Project Structure

```
src/main/java/com/example/testspringboot/
│
├── Launcher.java                          # Entry point
├── TestSpringBootApplication.java         # Spring Boot + JavaFX integration
│
├── models/
│   ├── Student.java                       # Student entity
│   ├── Course.java                        # Course entity
│   └── Registration.java                  # Registration entity
│
├── repositories/
│   ├── StuddentRepository.java            # JPA Repository for Student
│   └── CourseRepository.java              # JPA Repository for Course
│
└── controller/
    ├── Controller.java                    # JavaFX Controller (GUI logic)
    └── StudentController.java             # REST Controller (API)
```

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 17+ | Main programming language |
| Spring Boot | Framework + REST API |
| JavaFX | Desktop GUI |
| Spring Data JPA | Database operations |
| Hibernate | ORM (Object-Relational Mapping) |
| MySQL | Database |
| Lombok | Reducing boilerplate code |
| Maven | Build system |

---

## ⚙️ How to Run

### 1. Requirements
- Java 17 or higher
- MySQL Server running
- IntelliJ IDEA (recommended)

### 2. Database Setup
Create a database in MySQL:
```sql
CREATE DATABASE studentdb;
```

### 3. Configure Connection
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=your_password
```

### 4. Run the Project
```
Run Launcher.java
```
The JavaFX window will open automatically.

### 5. REST API
Open your browser and go to:
```
http://localhost:9090/showall
```
To see all students listed.

---

## 📊 Database Tables

### `student`
| Column | Type |
|---|---|
| id | INT (Primary Key) |
| name | VARCHAR |
| major | VARCHAR |
| grade | DOUBLE |

### `course`
| Column | Type |
|---|---|
| id | INT (Primary Key) |
| name | VARCHAR |
| room | VARCHAR |

### `registration`
| Column | Type |
|---|---|
| id | INT (Auto Generated) |
| studentId | INT |
| courseId | INT |
| semester | VARCHAR |

---

## 📝 Assignment Questions Covered

1. What is a software framework and its advantages?
2. Why is Spring Boot popular?
3. Difference between Maven and Gradle?
4. Purpose of Spring Boot dependencies (Lombok, JPA, MySQL Driver, etc.)
5. Application structure diagram from Recorded Lecture 23

---

## 📄 License

This project was developed for educational purposes as part of the CSCI 2308 course at the Islamic University of Gaza.
