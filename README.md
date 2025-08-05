# Employee Management System with Spring Security

A comprehensive CRUD (Create, Read, Update, Delete) application built with Spring Boot, Spring Security, and MySQL for managing employee data with role-based authentication and authorization.

## 🚀 Features

- **Complete CRUD Operations** - Create, read, update, and delete employee records
- **Spring Security Integration** - Secure endpoints with authentication and authorization
- **REST API** - RESTful web services for employee management
- **Database Integration** - MySQL database with JPA/Hibernate
- **Exception Handling** - Global exception handling for better error management
- **API Documentation** - Swagger/OpenAPI documentation
- **Data Validation** - Input validation and error handling

## 🛠️ Technologies Used

- **Java 17**
- **Spring Boot 3.5.4**
- **Spring Security** - Authentication and authorization
- **Spring Data JPA** - Data persistence layer
- **MySQL** - Database
- **Maven** - Dependency management
- **Swagger/OpenAPI** - API documentation
- **Spring Boot DevTools** - Development tools

## 📋 Prerequisites

Before running this application, make sure you have the following installed:

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## 🔧 Setup Instructions

### 1. Clone the Repository
```bash
git clone <your-repository-url>
cd Crud_security
```

### 2. Database Setup
1. Create a MySQL database named `employee_directory`
2. Update the database configuration in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_directory
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Create Employee Table
Run the following SQL script to create the employee table:
```sql
CREATE TABLE employee (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL
);
```

### 4. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 🔐 Security Configuration

The application uses Spring Security with basic authentication:
- **Default Username**: `user`
- **Default Password**: `1234`

You can modify these credentials in `application.properties` or implement custom user management.

## 📡 API Endpoints

### Authentication
All endpoints require basic authentication with the configured username and password.

### Employee Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get employee by ID |
| POST | `/employees` | Create new employee |
| PUT | `/employees` | Update existing employee |
| DELETE | `/employees/{id}` | Delete employee by ID |

### Example Request Body (POST/PUT)
```json
{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com"
}
```

## 📚 API Documentation

Once the application is running, you can access the Swagger UI documentation at:
- **Swagger UI**: `http://localhost:8080/api-docs`
- **API Docs**: `http://localhost:8080/v3/api-docs`

## 🏗️ Project Structure

```
src/
├── main/
│   ├── java/org/example/cruddemo/
│   │   ├── Controllers/          # REST controllers
│   │   ├── Entities/             # JPA entities
│   │   ├── ExceptionHandling/    # Global exception handlers
│   │   ├── Repo/                 # Repository interfaces
│   │   ├── SecurityConfig/       # Security configuration
│   │   └── Service/              # Business logic layer
│   └── resources/
│       └── application.properties # Configuration file
└── test/                         # Test classes
```

## 🧪 Testing

Run the tests using Maven:
```bash
mvn test
```

## 🔍 Exception Handling

The application includes comprehensive exception handling:
- **Global Exception Handler** - Centralized error handling
- **Custom Exceptions** - Employee-specific exceptions
- **Validation Errors** - Input validation with meaningful error messages

## 📝 Configuration

### Application Properties
Key configurations in `application.properties`:
- Server port: `8080`
- Database connection settings
- JPA/Hibernate settings
- Security credentials
- Swagger documentation paths

## 🚀 Deployment

### Local Development
1. Ensure MySQL is running
2. Update database credentials
3. Run with Maven: `mvn spring-boot:run`



---

**Note**: This is a learning project demonstrating Spring Boot, Spring Security, and JPA integration for CRUD operations with MySQL database.
