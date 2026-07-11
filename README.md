# 🚀 CodeQuest

<p align="center">

<img src="https://img.shields.io/badge/Java-22-orange?style=for-the-badge&logo=openjdk">
<img src="https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql">
<img src="https://img.shields.io/badge/JDBC-Database-green?style=for-the-badge">
<img src="https://img.shields.io/badge/VS_Code-IDE-007ACC?style=for-the-badge&logo=visualstudiocode">

</p>

<p align="center">
A Console-Based Coding Practice Management System developed using Java, JDBC and MySQL.
</p>

---

# 📖 Overview

CodeQuest is a console-based coding practice management system inspired by platforms like LeetCode and HackerRank.

It provides separate portals for **Administrators** and **Students**, allowing administrators to manage coding problems while students can browse problems, submit solutions, and track their coding progress.

The project follows a layered architecture using:

- Model Layer
- DAO Layer
- Service Layer
- UI Layer

which keeps the application modular, scalable and easy to maintain.

---

# ✨ Features

## 👨‍💼 Admin

- Secure Login
- Add Topics
- View Topics
- Update Topics
- Delete Topics
- Add Coding Problems
- View Problems
- Search Problems
- Update Problems
- Delete Problems

---

## 👨‍🎓 Student

- Register
- Login
- View Coding Problems
- Submit Solutions
- View Submitted Solutions
- Track Coding Progress

---

## 🗄 Database

- MySQL Database
- JDBC Connectivity
- Foreign Key Relationships
- Prepared Statements
- CRUD Operations

---

# 🛠 Tech Stack

| Technology      | Used               |
| --------------- | ------------------ |
| Java            | Core Java (JDK 22) |
| Database        | MySQL              |
| Connectivity    | JDBC               |
| IDE             | VS Code            |
| Version Control | Git & GitHub       |

---

# 📂 Project Structure

```text
CodeQuest
│
├── src
│   ├── dao
│   ├── database
│   ├── enums
│   ├── model
│   ├── service
│   ├── ui
│   └── Main.java
│
├── lib
│      mysql-connector-j-9.7.0.jar
│
├── database
│      codequest.sql
│
├── README.md
│
├── .gitignore
│
└── LICENSE
```

---

# 🧱 Architecture

```
                +------------------+
                |      Main        |
                +---------+--------+
                          |
                          v
                +------------------+
                |        UI        |
                +---------+--------+
                          |
                          v
                +------------------+
                |     Service      |
                +---------+--------+
                          |
                          v
                +------------------+
                |       DAO        |
                +---------+--------+
                          |
                          v
                +------------------+
                |      MySQL       |
                +------------------+
```

---

# 📊 Database Schema

The application consists of the following tables:

- Users
- Topics
- Problems
- Submissions
- Progress

These tables are connected using foreign key relationships to ensure data consistency.

---

# 🗃 Database Tables

### Users

Stores information about Admins and Students.

| Column     |
| ---------- |
| user_id    |
| name       |
| email      |
| password   |
| role       |
| created_at |

---

### Topics

Stores all coding topics.

| Column     |
| ---------- |
| topic_id   |
| topic_name |

---

### Problems

Stores coding problems.

| Column      |
| ----------- |
| problem_id  |
| title       |
| description |
| difficulty  |
| topic_id    |

---

### Submissions

Stores every solution submitted by students.

| Column        |
| ------------- |
| submission_id |
| user_id       |
| problem_id    |
| solution      |
| status        |
| submitted_at  |

---

### Progress

Stores solved problems for each student.

| Column       |
| ------------ |
| progress_id  |
| user_id      |
| problem_id   |
| completed    |
| completed_at |

---

# ⚙️ Installation

## Prerequisites

Before running the project, make sure the following software is installed on your system:

- Java JDK 22 or later
- MySQL Server 8.0+
- Visual Studio Code (or any Java IDE)
- MySQL Connector/J (`mysql-connector-j-9.7.0.jar`)
- Git (optional, for cloning)

---

# 📥 Clone the Repository

```bash
git clone https://github.com/<your-github-username>/CodeQuest.git
```

Open the project in VS Code.

---

# 🗄️ Database Setup

### Step 1

Create a new database.

```sql
CREATE DATABASE codequest;
USE codequest;
```

### Step 2

Import the provided SQL file.

```
database/codequest.sql
```

or execute the SQL queries manually.

---

# 🔌 Configure Database Connection

Open

```
src/database/DBConnection.java
```

Update the credentials according to your local MySQL installation.

```java
private static final String URL = "jdbc:mysql://localhost:3306/codequest";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_password";
```

---

# ▶️ Run the Project

Run

```
Main.java
```

The application starts with the main menu.

```
========== CODEQUEST ==========

1. Register
2. Login
3. Exit
```

---

# 🚀 Application Workflow

```
                 Start
                    │
                    ▼
             Register/Login
                    │
          ┌─────────┴─────────┐
          │                   │
          ▼                   ▼
      Admin Login       Student Login
          │                   │
          ▼                   ▼
     Manage Topics      View Problems
          │                   │
          ▼                   ▼
    Manage Problems    Submit Solutions
          │                   │
          └─────────┬─────────┘
                    ▼
             Progress Tracking
                    │
                    ▼
                  Logout
```

---

# 📸 Project Screenshots

---

## 🔐 Login Menu

```md
![Login Menu](/screenshots/image.png)
```

---

## 👨‍💼 Admin Dashboard

```md
![Admin Dashboard](/screenshots/image-1.png)
```

---

## ➕ Add Problem

```md
![Add Problem Image 1](/screenshots/image-2.png)
![Add Problem Image 2](/screenshots/image-3.png)
```

---

## 📋 View Problems

```md
![View Problems](/screenshots/image-4.png)
```

---

## 👨‍🎓 Student Dashboard

```md
![Student Dashboard](/screenshots/image-5.png)
```

---

## 💻 Submit Solution

```md
![Submit Solution](/screenshots/image-6.png)
```

---

## 📑 My Submissions

```md
![My Submissions](/screenshots/image-7.png)
```

---

## 📈 Progress

```md
![Progress](/screenshots/image-8.png)
```

---

## 🗃️ Users Table

```md
![Users Table](/screenshots/image-9.png)
```

---

## 📚 Topics Table

```md
![Topics Table](/screenshots/image-10.png)
```

---

## 📝 Problems Table

```md
![Problems Table](/screenshots/image-11.png)
```

---

## 📬 Submissions Table

```md
![Submissions Table](/screenshots/image-12.png)
```

---

## 📊 Progress Table

```md
![Progress Table](/screenshots/image-13.png)
```

---

# ⭐ Key Features

✔ User Authentication (Admin & Student)

✔ Role-Based Access Control

✔ Topic Management (CRUD)

✔ Problem Management (CRUD)

✔ Coding Problem Search

✔ Solution Submission

✔ Progress Tracking

✔ JDBC Connectivity

✔ MySQL Database Integration

✔ Layered Architecture (Model → DAO → Service → UI)

✔ Object-Oriented Programming Principles

✔ Exception Handling

✔ Clean Console-Based User Interface

---

# 📚 Concepts Used

This project demonstrates the following Java concepts:

- Object-Oriented Programming (OOP)
- Classes & Objects
- Encapsulation
- Packages
- Constructors
- Method Overloading
- Enums
- Collections (ArrayList)
- Exception Handling
- JDBC
- SQL
- MySQL
- DAO Design Pattern
- Layered Architecture
- CRUD Operations
- Foreign Keys & Relational Database Design

---

# 🎯 Learning Outcomes

During the development of CodeQuest, the following concepts were learned and implemented:

- Designing a relational database using MySQL
- Connecting Java applications with MySQL using JDBC
- Implementing CRUD operations
- Building a modular application using layered architecture
- Managing users with role-based authentication
- Working with multiple database tables using foreign keys
- Organizing Java projects using packages
- Applying Object-Oriented Programming principles

---

# 🔮 Future Enhancements

The following features can be added in future versions:

- Online Code Execution
- Coding Contest Module
- Leaderboard & Rankings
- Problem Difficulty Filters
- Student Performance Analytics
- Password Encryption (BCrypt)
- Email Verification
- Forgot Password
- Export Reports (PDF)
- Graphical User Interface (JavaFX)

---

# 🤝 Contributing

Contributions are welcome.

If you'd like to improve the project:

1. Fork the repository.
2. Create a new branch.
3. Commit your changes.
4. Push your branch.
5. Create a Pull Request.

---

# 📄 License

This project is licensed under the **MIT License**.

See the `LICENSE` file for more details.

---

# 👩‍💻 Author

## Amanpreet Kaur Garcha

**MCA Student**  
Department of Computer Science & Applications  
Panjab University

### Connect with Me

- GitHub: https://github.com/<your-username>
- LinkedIn: https://linkedin.com/in/<your-linkedin>

---

# 🙏 Acknowledgements

Special thanks to:

- Panjab University
- MySQL Documentation
- Oracle Java Documentation
- Open Source Java Community

---

# ⭐ Support

If you found this project useful, consider giving it a ⭐ on GitHub.

It helps others discover the project and motivates future improvements.

---

# 📌 Repository Status

> ✅ Project Completed

Current Version: **v1.0**

Project Type: **Console-Based Java Application**

Database: **MySQL**

Architecture: **Layered (Model → DAO → Service → UI)**

---

<p align="center">

Made with ❤️ using Java, JDBC and MySQL

</p>
