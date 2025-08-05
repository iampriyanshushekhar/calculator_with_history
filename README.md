Calculator with History Log
This project is a simple web-based calculator that performs basic arithmetic operations. It features a persistent history log that saves every calculation, allowing users to review their previous entries.

The frontend is built with HTML, CSS, and JavaScript, providing a clean and responsive user interface. The backend is powered by a Java Servlet that handles API requests to save and retrieve calculation history from a MySQL database.

Features
Standard Calculator Functions: Addition, subtraction, multiplication, and division.

Real-time Display: See your expression as you type.

Persistent History: All calculations are saved to a database.

History Log: A dedicated panel displays a list of past calculations, loaded on startup.

Clear and Delete: Easily clear the entire expression or delete the last character.

RESTful Backend: A simple API to manage the history log.

How to Run This Project (Simplified Guide for Non-Technical Users)
This guide uses XAMPP, a free and easy-to-install package that includes the necessary web server (Apache) and database (MariaDB, a replacement for MySQL).

Step 1: Install XAMPP
Download XAMPP: Go to the official XAMPP website and download the installer for your operating system (Windows, macOS, or Linux).

Install It: Run the installer and follow the on-screen instructions. You only need to install Apache and MySQL. You can uncheck the other components like FileZilla, Mercury, and Tomcat if you don't need them.

Step 2: Set Up the Database
Start XAMPP: Open the XAMPP Control Panel.

Start Services: Click the Start button for both Apache and MySQL.

Open phpMyAdmin: In the MySQL row, click the Admin button. This will open a new tab in your web browser.

Create the Database:

Click on the Databases tab at the top.

In the "Create database" field, type calculator_db and click Create.

Create the Table:

Click on the calculator_db database you just created in the left sidebar.

Click on the SQL tab.

Copy and paste the following code into the text box:

CREATE TABLE `history` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `expression` VARCHAR(255) NOT NULL,
  `timestamp` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
);

Click the Go button to create the table.

Step 3: Place the Project Files
Find the htdocs folder: This is where you put your website files. It's located inside your XAMPP installation directory (e.g., C:/xampp/htdocs on Windows).

Create a Project Folder: Inside htdocs, create a new folder named calculator.

Copy Frontend Files: Place the index.html, style.css, and script.js files directly into the calculator folder.

Step 4: Run the Application
Make sure Apache and MySQL are running in the XAMPP Control Panel.

Open Your Browser: Go to the following address:
http://localhost/calculator/index.html

The calculator should now appear and be fully functional! Any calculations you make will be saved to the database you created.

Tech Stack & Setup (For Developers)
Frontend: HTML, CSS, JavaScript

Backend: Java (Servlets)

Database: MySQL

Build Tool: Apache Maven

JSON Library: Google GSON

Servlet Container: Apache Tomcat (or any other servlet container)

Prerequisites
Java Development Kit (JDK) 8 or higher

Apache Maven

MySQL Server

An IDE like Eclipse, IntelliJ IDEA, or VS Code

A servlet container like Apache Tomcat

Setup and Installation
Database Setup: Follow the database creation steps in the simplified guide above.

Backend Configuration:

Clone the repository or set up the project files.

Open src/main/java/com/example/CalculatorServlet.java.

Update the database connection details. For a default XAMPP setup, the user is root with no password.

private static final String DB_USER = "root"; // Default XAMPP user
private static final String DB_PASSWORD = ""; // Default XAMPP password

Build the project using Maven: mvn clean install

Deploy the generated .war file to your servlet container (e.g., Apache Tomcat).

Frontend Configuration:

Open the script.js file.

Update the API_URL to match your backend deployment path. Replace YourAppName with the name of your deployed .war file.

const API_URL = 'http://localhost:8080/YourAppName/api/history'; // <-- Change YourAppName

API Endpoints
GET /api/history: Retrieves a list of all saved calculations.

POST /api/history: Saves a new calculation to the database.

Parameter: expression (e.g., expression=5+5=10)
