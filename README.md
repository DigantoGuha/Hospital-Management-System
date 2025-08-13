# Hospital Management System

A Spring Boot REST API application for managing hospital data — including users (admin, doctors, patients), patients, and appointments — with JWT-based authentication and role-based authorization.

---

## Tech Stack

- Java 17  
- Spring Boot 3.5.4  
- Spring Data JPA (Hibernate)  
- Spring Security + JWT  
- MySQL 8  
- Lombok  
- Swagger / Springdoc OpenAPI  

---

## Getting Started

### Prerequisites

- Java 17+ installed  
- Maven installed  
- MySQL server running with a database named `hospital_db`

### Setup & Run

1. Clone the repo  
2. Update `src/main/resources/application.properties` with your MySQL username & password  
3. Build and run the application:

```bash
mvn clean install
mvn spring-boot:run
The API will be available at:
http://localhost:8080/
Swagger UI for API docs and testing:
http://localhost:8080/swagger-ui.html
API Endpoints
Authentication
POST /auth/register — Register a new user
Request body:
{
  "username": "admin",
  "password": "admin123",
  "role": "ADMIN"
}
Response:
{
  "message": "User registered successfully",
  "userId": 1
}
POST /auth/login — Login and get JWT token
Request body:
{
  "username": "admin",
  "password": "admin123"
}
Response:
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5..."
}

Patients
Protected endpoints — require valid JWT token
GET /patients — Get all patients
GET /patients/{id} — Get patient by ID
POST /patients — Add new patient
PUT /patients/{id} — Update patient
DELETE /patients/{id} — Delete patient

Appointments
Protected endpoints — require valid JWT token
GET /appointments — Get all appointments
GET /appointments/{id} — Get appointment by ID
POST /appointments — Create new appointment
PUT /appointments/{id} — Update appointment
DELETE /appointments/{id} — Delete appointment
GET /appointments/doctor?name={doctorName} — Filter by doctor name
GET /appointments/date?date={yyyy-MM-dd} — Filter by date
GET /appointments/filter?doctorName={name}&date={yyyy-MM-dd} — Filter by doctor & date

Authentication & Roles
JWT token required for protected routes
Roles: ADMIN, DOCTOR, PATIENT
Role-based access control enforced via Spring Security

Testing
Use Swagger UI or Postman to test APIs
Register a user, login to get JWT token
Use token in Authorization: Bearer <token> header for protected endpoints

Future Improvements
Add detailed validation & error handling
Implement refresh tokens for JWT
Enhance Swagger UI with custom theming
Add frontend UI for hospital management

Author
Diganto Guha
Email: digantoguha80@gmail.com
GitHub: https://github.com/DigantoGuha
LinkedIn: https://www.linkedin.com/in/diganto-guha-352958264

