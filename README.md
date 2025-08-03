# Online Examination System – Desktop Application

A **Java-based desktop application** that allows users to take online exams, manage exam schedules, and track their results efficiently.

This project is built using **JDK 21**, **AWT** and **Swing** for the GUI, and **MySQL** for database management.

---

## Features
- User-friendly interface for students to take exams
- Admin panel to create, update, and manage exams
- Real-time result tracking and score management
- Secure storage of data using MySQL
- Built as a standalone desktop application

---

## Technologies Used
- **Java (JDK 21)** – Core programming language
- **AWT & Swing** – For building the graphical user interface
- **MySQL** – For database management
- **Notepad++** – Code editor used for development

---

## Database Schema

The application uses a MySQL database named **`online`** with the following tables:

- `admin` – Stores administrator credentials
- `course` – Contains course details
- `java`, `math`, `multithreading`, `python`, `reasioning` – Store questions for different subjects
- `regis` – Maintains student registration details
- `result` – Stores exam results

### Create the database:
```sql

CREATE DATABASE online;
USE online;


(You can create the tables using the provided SQL schema or export them from MySQL Workbench/command line.)

Project Setup
1. Prerequisites
Install JDK 21 and configure environment variables

Install MySQL and create a database (online)

Download and add MySQL Connector/J to your classpath

2. Steps to Run
Clone this repository:

bash
Copy
Edit
git clone https://github.com/amitrajput96/Online-Examination-System-.git
Navigate to the project folder and compile the main class:

bash
Copy
Edit
javac onlineExam.java
Run the application:

bash
Copy
Edit
java onlineExam
Future Enhancements

Add user authentication and role-based access

Generate performance analytics and reports

Convert to a web-based or Spring Boot application


