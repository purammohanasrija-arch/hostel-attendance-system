# Hostel Attendance Management System

A desktop Java application for managing hostel student records and daily attendance, built using **Java Swing** for the GUI and **JDBC (MySQL)** for persistent data storage.

## Features

- **Login Window** – secure entry point to the application
- **Mark Attendance** – record student check-in status (Present/Absent) with timestamps
- **Student List** – view all registered students with room details
- **Attendance Report** – view attendance records by date/status
- **Missing Check-In Report** – identify students who haven't checked in for a given day

## Tech Stack

- **Language:** Java
- **GUI:** Java Swing (AWT)
- **Database:** MySQL
- **Data Access:** JDBC (DAO design pattern)

## Project Structure

```
src/com/hostel/
├── model/          # Data models (Student, Attendance)
├── dao/            # Database access layer (StudentDAO, AttendanceDAO, etc.)
└── gui/            # Swing UI windows (LoginWindow, MainDashboard, etc.)
```

## Setup & Run

### Prerequisites
- JDK 8 or higher
- MySQL Server
- MySQL Connector/J (JDBC driver)

### Database Setup
1. Create a MySQL database named `hostels`.
2. Create the required tables for `students` and `attendance` (matching the fields used in `Student.java` and `Attendance.java`: id, name, room / studentId, time, status).

### Configure Database Connection
Update the credentials in `src/com/hostel/dao/DBConnection.java`:

```java
String url = "jdbc:mysql://127.0.0.1:3306/hostels";
String user = "your_username";
String pass = "your_password";
```

> ⚠️ Do not commit real database credentials to GitHub. Consider using environment variables or a local config file excluded via `.gitignore`.

### Build & Run
1. Open the project in Eclipse (or any IDE supporting Java projects).
2. Add the MySQL JDBC driver `.jar` to the build path.
3. Run `MainDashboard.java` as a Java application.

## Architecture

The project follows a layered architecture:
- **model** – plain Java objects representing entities (`Student`, `Attendance`)
- **dao** – handles all database operations (CRUD) via JDBC
- **gui** – Swing windows providing the user interface, calling DAO methods for data operations

## Author

Built as part of academic coursework / mini-project on database-driven desktop application development.
