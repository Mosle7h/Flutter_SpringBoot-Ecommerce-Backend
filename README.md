# E-commerce Project Backend & Frontend Overview

This project demonstrates a simple e-commerce application with a backend in **Spring Boot** and a frontend in **Flutter**. The project showcases authentication, user management, product orders, and database connections.

---

## Backend Overview

### 1. AuthController
- The backend first had an **`AuthController`** created.  
- Its main purpose was to show how the backend could connect and interact with the frontend.  
- It allowed registering and logging in users.

### 2. User Entity and Repository
- **`User.java`** was created to represent users in the system.  
- **`UserRepository.java`** was created to allow database operations for users.  
- These were used to demonstrate CRUD operations and database connections.

### 3. Security Configuration
- **`SecurityConfig.java`** was created to handle authentication and security.  
- Added a **PasswordEncoder bean** for password encryption using BCrypt.  
- Configured security to allow requests while still enabling safe password handling.

### 4. POM.xml Configuration
- The `pom.xml` was updated to adjust dependencies and initially downgrade security configurations.  
- This helped the backend connect with the frontend more easily while testing authentication.

### 5. Application Properties
- **`application.properties`** was updated to connect Spring Boot with a PostgreSQL database.  
- Configured Hibernate to handle entity tables automatically and show SQL logs:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce
spring.datasource.username=ecommerce_user
spring.datasource.password=secret
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
