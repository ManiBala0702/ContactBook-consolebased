# Contact Book (Console Based Java Project)

## Description
A simple console-based Contact Book application built using Java and MySQL.
Users can add, search, edit, delete, and list contacts stored in a MySQL database.

---

## Technologies Used
- Java
- MySQL
- JDBC (MySQL Connector/J)

---

## Database Setup

1. Open MySQL Command Line Client
2. Run the following commands:

```sql
CREATE DATABASE contactbook;

USE contactbook;

CREATE TABLE contacts (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) UNIQUE NOT NULL,
    email VARCHAR(100)
);
