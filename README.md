# Spring Boot Postgres CRUD API

This project is a Spring Boot REST API for performing CRUD (Create, Read, Update, Delete) operations on a PostgreSQL database. It manages `Person` entities and demonstrates integration between Spring Boot and PostgreSQL.

## Features
- Create a new person
- Read person(s) by ID or fetch all
- Update person details
- Delete a person

## Technologies Used
- Java 21
- Spring Boot 3.5.5
- Spring Data JPA
- PostgreSQL
- Gradle

## Prerequisites
- Java 21 installed
- PostgreSQL running locally (default port 5432)
- Gradle installed (or use the included wrapper)

## Database Setup
1. Create a database named `demo` in PostgreSQL:
   ```sql
   CREATE DATABASE demo;
   ```
2. Update your PostgreSQL username and password in `src/main/resources/application.properties` if needed.

## Configuration
The main configuration is in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/demo
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
server.port=8082
```

## How to Start the Server
1. Make sure PostgreSQL is running and the database is created.
2. Open a terminal in the project root directory.
3. Run the following command:
   ```sh
   ./gradlew bootRun
   ```
   Or on Windows:
   ```sh
   gradlew.bat bootRun
   ```
4. The server will start on the port specified in `application.properties` (default: 8082).

## API Endpoints
| Method | Endpoint              | Description                |
|--------|----------------------|----------------------------|
| GET    | /fetchAll            | Fetch all persons          |
| GET    | /fetchById/{id}      | Fetch person by ID         |
| POST   | /addPerson           | Add a new person           |
| PUT    | /updatePerson/{id}   | Update person by ID        |
| DELETE | /deletePerson/{id}   | Delete person by ID        |

## Example Request (Add Person)
```http
POST /addPerson
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com"
}
```

## Notes
- Make sure the configured port is not in use by another process.
- All CRUD operations are mapped in `PersonController.java`.

## License
MIT

