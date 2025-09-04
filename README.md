# 🏥 Hospital Management System (Java + JDBC)

This is a simple **Hospital Management System** built using **Java** and **JDBC** (Java Database Connectivity).  
It connects directly to a **MySQL database** to perform basic operations like adding patients, doctors, and retrieving records.  
No frameworks are used — only **Core Java + JDBC**.

---

## 📌 Features
- Add new **Patients** with details like `Pid`, `Name`, `Age`, `Gender`
- Add new **Doctors** with details like `Did`, `Name`, `Degree`
- Search patient by **ID**
- View list of **patients** and **doctors**
- Store and retrieve data directly from **MySQL database**

---

## 🛠️ Technologies Used
- **Java (JDK 8+)**
- **JDBC (Java Database Connectivity)**
- **MySQL** (as the database)
- **Eclipse IDE** (for development)

---

## 🗄️ Database Schema

### Patient Table
``sql
CREATE TABLE patient (
  Pid INT PRIMARY KEY,
  Name VARCHAR(50),
  Age INT,
  Gender VARCHAR(10)
);
CREATE TABLE doctor (
  Did INT PRIMARY KEY,
  Name VARCHAR(50),
  Degree VARCHAR(50)
);
How to Run

Install MySQL and create a database (e.g., hospital).

Run the above SQL queries to create the tables.

Clone this repository or import the project into Eclipse.

Update your DB credentials in the Java code:

String url = "jdbc:mysql://localhost:3306/hospital";
String user = "root";
String password = "your_password";
Project Structure
HospitalManagementSystem/
│
├── src/Hms/
│   ├── HospitalDriver.java   # Main driver class
│   ├── Patient.java          # Patient operations (CRUD)
│   ├── Doctor.java           # Doctor operations (CRUD)
│
├── README.md                 # Project documentation

Project Structure
