# Online Bookstore Application using Full Stack Java

## Project Overview
This is a Full Stack Java based Online Bookstore Application developed using Spring Boot, Thymeleaf, H2 Database, and Spring Security.

The application supports both **Admin** and **User** roles.

- Admin can manage books, categories, and orders.
- Users can register, login, browse books, add books to cart, and place orders.

## Features

### Admin Features
- Secure admin login
- Manage books (Add, Edit, Delete)
- Manage categories
- View all orders
- Dashboard with summary cards

### User Features
- User registration and login
- Browse available books
- Search books by title
- Add books to cart
- Place orders
- View order history

## Tech Stack
- Java 22
- Spring Boot
- Spring Security
- Spring Data JPA
- Thymeleaf
- H2 Database
- Bootstrap
- Maven

## Project Structure

```text
Online-Bookstore-FullStack-Java/
│
├── backend/
│   └── student-management/
│
├── frontend/
│   ├── screenshots/
│   └── README.md
│
├── .gitignore
└── README.md


Backend

The backend folder contains the complete Spring Boot project source code.

Frontend

The frontend folder contains UI screenshots and frontend reference files.
The actual frontend is rendered using Thymeleaf templates from the backend.

How to Run the Project -- 
1. Go to backend project - cd backend/student-management
2. Run the application - .\mvnw.cmd spring-boot:run
3. Open in browser

Note - In this project I have used :

Spring Boot + Thymeleaf
H2 in-memory database
made through local development config 

User:
Register:
http://localhost:8080/register - If not registered yet
Login:
http://localhost:8080/user/login - Direct Login page if already registered
Shop:
http://localhost:8080/shop

Admin Login:

http://localhost:8080/admin/login

Admin Credentials
Email: admin@bookstore.com
Password: admin123

Screenshots
Screenshots are available in the frontend/screenshots folder.

Future Scope
Payment integration
PDF/Excel export
MySQL database integration
REST API support
Profile management

Author
Pawan Pandey