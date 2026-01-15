# 🚗 UrbanRide – Ride Sharing Web Application

UrbanRide is a full-stack ride-sharing platform inspired by BlaBlaCar.  
It allows passengers to book rides, drivers to create rides, and admins to manage users.

---
User Roles & Features

👤 Passenger

View available rides
Search and book rides
Prevent duplicate bookings
View booking history

🚘 Driver

Create rides
View own rides
View passengers for a ride
Seat availability management

🛡 Admin

Create users
View all users
Delete users
Manage platform data
Update Users


Tech Stack

Frontend
React (Vite)
React Router
Axios
CSS (custom styling)
Role-based UI (Admin / Driver / Passenger)

Backend

Spring Boot
Spring Security
JWT Authentication
JPA / Hibernate
PostgreSQL

🔐 Authentication & Security

JWT-based authentication
Role-based route protection (Frontend & Backend)
Passwords encrypted using PasswordEncoder
Protected APIs using Spring Security

### Database
- **PostgreSQL**
Database Name: blablacar
Tables auto-generated via Hibernate
Relationships:
User ↔ DriverProfile
User ↔ Rides
User ↔ Bookings

---

## 🗄 Backend Configuration (PostgreSQL)

`application.properties`:

spring.application.name=BlaBlaCar
server.port=8084

# PostgreSQL
spring.datasource.url=jdbc:postgresql://localhost:5432/blablacar
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA / Hibernate
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.open-in-view=false

# JWT
jwt.secret=MySuperSecretKeyForJWTThatIsAtLeast32Chars
jwt.expiration=3600000

