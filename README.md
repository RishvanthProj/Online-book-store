# 📚 Laya's Book Haven

> A beautiful, robust, and feature-rich Java Web Application for browsing, purchasing, and managing books online.

Laya's Book Haven is a user-friendly online bookstore project built using Java, J2EE Servlets, JDBC, and a MySQL database. It supports full user registration, catalog exploration, shopping cart management, payment simulation, and a comprehensive administration dashboard to manage book stocks, prices, and sales history.

---

## ✨ Key Features

### 👤 Customer Experience
* **Account Management:** Easy customer registration and secure login.
* **Catalog Browsing:** View list of available books with covers, names, authors, and prices.
* **Interactive Shopping Cart:** Select quantities, add books, and dynamically update cart items.
* **Simulated Checkout:** Smooth payment processing with an automatically generated billing receipt.

### 👑 Administrator Dashboard
* **Inventory Control:** Add new books with detailed descriptions (ISBN/Barcode, title, author, price, and stock quantity).
* **Stock Management:** Dynamically increase or decrease stock levels and remove out-of-print books.
* **Price Adjustment:** Update book pricing in real-time.
* **Sales Tracking:** Maintain and view historical logs of bookstore sales.

---

## 🛠️ Technology Stack

* **Front-End:** HTML5, CSS3, JavaScript, Bootstrap 4
* **Back-End:** Java JDK 8+, JDBC, J2EE Http Servlets
* **Database:** MySQL 8+
* **Build System:** Apache Maven
* **Application Server:** Apache Tomcat 8.0+

---

## 💾 Database Setup

Follow these commands to initialize your local database:

1. Open your MySQL Command Line Interface or MySQL Workbench.
2. Run the following commands to create the database schema and populate it with dummy data:

```sql
-- Create database
CREATE DATABASE IF NOT EXISTS layasbookhaven;
USE layasbookhaven;

-- Create books table
CREATE TABLE IF NOT EXISTS books (
    barcode VARCHAR(100) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    price INT NOT NULL,
    quantity INT NOT NULL
);

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(100) PRIMARY KEY,
    password VARCHAR(100) NOT NULL,
    firstname VARCHAR(100) NOT NULL,
    lastname VARCHAR(100) NOT NULL,
    address TEXT NOT NULL,
    phone VARCHAR(100) NOT NULL,
    mailid VARCHAR(100) NOT NULL,
    usertype INT NOT NULL -- 1: Admin, 2: Customer
);

-- Insert dummy books
INSERT INTO books VALUES('9780134190500', 'Data Structures Through C', 'G.S. Baluja', 525, 20);
INSERT INTO books VALUES('9780134190563', 'The Go Programming Language', 'Alan A. A. Donovan and Brian W. Kernighan', 400, 8);
INSERT INTO books VALUES('9780133053036', 'C++ Primer', 'Stanley Lippman and Josée Lajoie and Barbara Moo', 976, 13);
INSERT INTO books VALUES('9781718500457', 'The Rust Programming Language', 'Steve Klabnik and Carol Nichols', 560, 12);
INSERT INTO books VALUES('9781491910740', 'Head First Java', 'Kathy Sierra and Bert Bates and Trisha Gee', 754, 23);
INSERT INTO books VALUES('9781492056300', 'Fluent Python', 'Luciano Ramalho', 1014, 5);
INSERT INTO books VALUES('9780132350884', 'Clean Code', 'Robert C. Martin', 288, 3);

-- Insert default user accounts (Passwords match Usernames)
INSERT INTO users VALUES('demo', 'demo', 'Demo', 'User', 'Demo Avenue', '4250221622', 'demo@gmail.com', 2);
INSERT INTO users VALUES('Admin', 'Admin', 'Laya', 'Admin', 'Admin Suite', '9584552224', 'admin@layasbookhaven.com', 1);
INSERT INTO users VALUES('laya', 'laya', 'Laya', 'Customer', 'Haven Way', '1236547089', 'laya@layasbookhaven.com', 2);

COMMIT;
```

---

## 🚀 Quick Start & Installation

### Step 1: Clone and Configure
1. Clone this repository to your local workspace.
2. Navigate to `src/main/resources/application.properties` and update the connection details to match your local MySQL configuration:
   ```properties
   db.driver=com.mysql.cj.jdbc.Driver
   db.host=jdbc:mysql://localhost
   db.port=3306
   db.name=layasbookhaven
   db.username=your_mysql_username
   db.password=your_mysql_password
   ```

### Step 2: Build the Application
Ensure you have Apache Maven installed. Run the following command in the project root:
```bash
mvn clean install
```
This generates a deployable WAR package under the `target/` directory named `layasbookhaven.war`.

### Step 3: Run on Apache Tomcat Server
1. Copy the generated `layasbookhaven.war` file to the `webapps/` folder of your Apache Tomcat server installation.
2. Start the Tomcat server.
3. Open your browser and navigate to:
   [http://localhost:8083/layasbookhaven/](http://localhost:8083/layasbookhaven/)

---

## 🔑 Default Login Credentials

| Role | Username | Password |
| :--- | :--- | :--- |
| **Administrator** | `Admin` | `Admin` |
| **Customer (Demo)** | `demo` | `demo` |
| **Customer (Laya)** | `laya` | `laya` |

---

## ⚖️ Credits & Licenses
This project has been rebranded, customized, and enhanced to form **Laya's Book Haven**. 
The base logic of this application is inspired by the open-source Java J2EE project originally created by [shashirajraja](https://github.com/shashirajraja/onlinebookstore). 
All copyrights of the base open-source template remain with their respective owners, and this customized version is distributed under the MIT License for educational and portfolio demonstration purposes.
