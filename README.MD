# Employee Management System

A Spring Boot REST API application for managing employee data with MySQL database, built using Java 24 and Liquibase for database migrations.

## Tech Stack

- **Java**: 24
- **Framework**: Spring Boot with Spring Data JPA
- **Database**: MySQL
- **Migration Tool**: Liquibase
- **Build Tool**: Maven/Gradle
- **API Style**: REST

## Features

- Complete CRUD operations for employee management
- Database schema versioning with Liquibase
- Automatic database initialization with seed data
- RESTful API endpoints
- MySQL database integration

## Prerequisites

- Java 24 or higher
- MySQL 8.0 or higher
- Maven 3.6+ or Gradle 7+
- Git

## Database Setup

1. **Install MySQL** and create a database:
```sql
CREATE DATABASE employees;
```

2. **Create a MySQL user** (optional):
```sql
CREATE USER 'employee_user'@'localhost' IDENTIFIED BY 'password';
GRANT ALL PRIVILEGES ON employees.* TO 'employee_user'@'localhost';
FLUSH PRIVILEGES;
```

## Configuration

Update `application.yml` with your database credentials:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/employees
    username: root
    password: root@123
    driver-class-name: com.mysql.cj.jdbc.Driver

  jpa:
    hibernate:
      ddl-auto: none   # Liquibase manages schema
    show-sql: true

  liquibase:
    change-log: classpath:db/changelog/db.changelog-master.yaml
```

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/liquibase_mysql/
│   │       ├── controller/
│   │       │   └── EmployeeController.java
│   │       ├── entity/
│   │       │   └── Employee.java
│   │       ├── service/
│   │       │   └── EmployeeService.java
│   │       └── repository/
│   │           └── EmployeeRepository.java
│   └── resources/
│       ├── db/
│       │   ├── changelog/
│       │   │   ├── db.changelog-master.yaml
│       │   │   └── changelog-employee.yaml
│       │   └── data/
│       │       └── employee.csv
│       └── application.yml
```

## Database Schema

The application uses Liquibase to manage database schema changes:

### Employee Table Structure
- `id`: BIGINT (Primary Key, Auto Increment)
- `name`: VARCHAR(100) (Not Null)
- `role`: VARCHAR(100)
- `salary`: DECIMAL(10,2)

### Liquibase Changesets
1. **create-employee-table**: Creates the employee table with proper constraints
2. **seed-employee-data**: Loads initial data from CSV file

## Installation & Running

1. **Clone the repository**:
```bash
git clone <repository-url>
cd employee-management-system
```

2. **Install dependencies**:
```bash
# For Maven
mvn clean install

# For Gradle
./gradlew build
```

3. **Run the application**:
```bash
# For Maven
mvn spring-boot:run

# For Gradle
./gradlew bootRun
```

The application will start on `http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get employee by ID |
| POST | `/employees` | Create new employee |
| PUT | `/employees/{id}` | Update existing employee |
| DELETE | `/employees/{id}` | Delete employee |

## API Usage Examples

### Get All Employees
```bash
curl -X GET http://localhost:8080/employees
```

### Get Employee by ID
```bash
curl -X GET http://localhost:8080/employees/1
```

### Create New Employee
```bash
curl -X POST http://localhost:8080/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Johnson",
    "role": "Senior Developer",
    "salary": 85000.00
  }'
```

### Update Employee
```bash
curl -X PUT http://localhost:8080/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "role": "Senior Developer",
    "salary": 80000.00
  }'
```

### Delete Employee
```bash
curl -X DELETE http://localhost:8080/employees/1
```

## Sample Data

The application comes with pre-seeded data:
- John Doe (Developer, $75,000)
- Jane Smith (Manager, $95,000)

## Liquibase Commands

You can run Liquibase commands manually if needed:

```bash
# Update database to latest version
mvn liquibase:update

# Rollback last changeset
mvn liquibase:rollback -Dliquibase.rollbackCount=1

# Generate SQL for review
mvn liquibase:updateSQL
```

## Development Notes

- **DDL Management**: Hibernate's `ddl-auto` is set to `none` as Liquibase handles all schema changes
- **SQL Logging**: `show-sql: true` enables SQL query logging for debugging
- **Database Constraints**: Primary keys and not-null constraints are properly defined
- **Rollback Support**: Liquibase changesets include rollback strategies (commented out)

## Troubleshooting

### Common Issues

1. **Connection refused**: Ensure MySQL is running and accessible
2. **Authentication failed**: Verify database credentials in `application.yml`
3. **Table doesn't exist**: Run `mvn liquibase:update` to apply migrations
4. **Port conflict**: Change server port in `application.yml` if 8080 is occupied

### Liquibase Issues
- If migrations fail, check the `DATABASECHANGELOG` table in your database
- Use `mvn liquibase:status` to see pending changesets
- Clear changelog lock: `mvn liquibase:releaseLocks`

## Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature-name`
3. Make your changes and test thoroughly
4. Create database migrations for schema changes using Liquibase
5. Commit your changes: `git commit -am 'Add feature'`
6. Push to the branch: `git push origin feature-name`
7. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.