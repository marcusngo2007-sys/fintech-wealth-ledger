Personal Wealth Management System

A small project of personal wealth ledger application system making use of SQL and SpringBoot

Project Features

**Ledger Calculation System**: Adds up assets and liabilities instantly once they are saved in the system to compute an accurate personal net worth
**Secured Systems**: Passwords and other personal credentials are read directly from the computer instead of saving or hardcoding them in the project
**Live Dashboard**: Utilizing JavaScript and Spring Boot, web page updates in real-time without reloading the webpage. 
**Automatic Setup**: Backend system automatically builds database tables if they are missing in order to ensure smooth operation of running the application

Backend: Java, Spring Boot, Hibernate, Spring Data JPA
Database: PostgreSQL
FrontEnd: HTML, CSS, JavaScript, Bootstrap 5

Instructions

**1. Setup the variable**
Set your local PostgreSQL password in the terminal before launching the application:
export DB_password="your_postgres_password"

**2. Launch the application**
Paste the launch command in the terminal: 
./mvnw spring-boot:run