# JDBC Authentication System

A simple **Java console-based authentication system** built using **JDBC and MySQL**.  
This project demonstrates basic user authentication features such as registration, login, username update, and password reset.

---

# Features

The application provides the following functionalities:

1. **User Registration**
   - Register with username and password
   - Register with name, username, and password

2. **User Login**
   - Authenticate users using their username and password.

3. **Change Username**
   - Update the username for an existing user.

4. **Forgot Password**
   - Reset the password after verifying the username.

---

# Project Structure

```
com.exp
│
├── authentication
│   ├── model
│   │   └── User.java
│   │
│   └── service
│       ├── Account.java
│       └── MainClass.java
│
└── dao
    └── UserDAO.java
```

### Description

| Package | Description |
|--------|-------------|
| model | Contains the `User` POJO class |
| service | Contains business logic for authentication |
| dao | Handles database operations using JDBC |

---

# Technologies Used

- Java
- JDBC
- MySQL
- PreparedStatement
- Console-based UI

---

# Database Setup

Create a database named:

```
authentication
```

Create the `users` table:

```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    username VARCHAR(100) UNIQUE,
    password VARCHAR(100)
);
```

---

# Database Configuration

Update the database connection inside `UserDAO.java`

```java
DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/authentication",
    "root",
    "your_password"
);
```

---

# How to Run the Project

### 1. Clone the repository

```bash
git clone https://github.com/yourusername/jdbc-authentication-system.git
```

### 2. Open in IDE

Open the project in:

- Eclipse
- IntelliJ
- VS Code

### 3. Run the Application

Run the following file:

```
MainClass.java
```

---

# Application Menu

When the program runs, the following options appear:

```
Select Any One

1. register with username and password
2. register with name, username and password
3. Login
4. Change Username
5. Forgot password
```

---

# Example Flow

### Registration

```
Enter name
Hariom

Enter username
paul@123

Enter password
12345
```

User gets registered in the database.

---

### Login

```
Enter Username
paul@123

Enter password
12345
```

Output:

```
Login Successfully
```

---

# Learning Objectives

This project demonstrates:

- JDBC database connectivity
- Using PreparedStatement
- Basic authentication logic
- DAO design pattern
- Exception handling
- Simple console interaction with Scanner

---

# Future Improvements

Possible improvements:

- Password hashing (BCrypt)
- Email verification
- OTP based password reset
- Logging framework
- Spring Boot integration
- REST API version of authentication

---
