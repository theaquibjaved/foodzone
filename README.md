# Food Zone

**A Food Waste Management System built using Java and Spring Boot.**

Food Zone is a RESTful backend application that helps manage food donations and coordinate their collection. It connects food donors with collection centers, allowing administrators to manage donors, donations, and collection center operations while helping reduce food wastage.

## Features

### 1. User Authentication & Security
- User registration and login.
- JWT-based authentication.
- Stateless authentication using Spring Security.
- Password encryption using BCrypt.
- Role-based access control with three roles:
    - `ADMIN`
    - `DONOR`
    - `COLLECTION_CENTER`
- Method-level authorization using `@PreAuthorize`.
- Donors can create donations using their authenticated account.
- Admins can create donations on behalf of existing donors.

### 2. Donor Management
- Create, retrieve, update, and delete donor records.
- Full and partial donor updates using PUT and PATCH.
- Retrieve donors using pagination.
- Filter donors by name and city.
- Combine name and city filters.

### 3. Donation Management
- Create food donation batches.
- Associate donations with donors.
- Record food type, weight, expiry date, and creation timestamp.
- Automatically assign the initial donation status as `AVAILABLE`.
- Validate expiry dates to prevent creating donations with past expiry dates.
- Assign available donation batches to collection centers.
- Prevent assignment of expired or already-assigned donations.

### 4. Collection Center Management
- Create, retrieve, update, and delete collection centers.
- Maintain total and occupied storage capacity.
- Calculate available capacity.
- Validate collection center capacity.
- Check available capacity before assigning a donation batch.

### 5. Transaction Management
- Use transactional processing when assigning donation batches.
- Update donation status and collection center capacity as part of the assignment operation.

### 6. API Validation & Exception Handling
- Validate incoming request payloads using Jakarta Bean Validation.
- Custom exceptions for application-specific errors.
- Centralized exception handling using `@ControllerAdvice`.
- Structured error responses.

### 7. Logging & Monitoring
- Application logging using SLF4J and Logback.
- Configurable logging levels.
- Rolling log files with retention settings.
- Spring Boot Actuator health endpoint.

### 8. API Documentation & Testing
- Interactive API documentation using Swagger UI.
- OpenAPI 3 documentation.
- JWT bearer authentication support in Swagger.
- Postman collection for API testing.
- JUnit 5 and Mockito-based tests.
- Spring Boot integration testing.

## Tech Stack

| Category | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4.2.0 |
| REST API | Spring Web MVC |
| Security | Spring Security |
| Authentication | JWT (JJWT 0.12.6) |
| Password Encryption | BCrypt |
| Database | MySQL |
| ORM | Spring Data JPA, Hibernate |
| Validation | Jakarta Bean Validation |
| Build Tool | Maven |
| API Documentation | Springdoc OpenAPI 3.3.0, Swagger UI |
| Testing | JUnit 5, Mockito |
| Logging | SLF4J, Logback |
| Monitoring | Spring Boot Actuator |
| Version Control | Git, GitHub |

## Architecture

Food Zone follows a layered architecture that separates API handling, business logic, database operations, and security.

```mermaid
flowchart TD
    A[Client / Postman / Swagger UI] --> B[REST Controllers]
    B --> C[Service Layer]
    C --> D[Repository Layer]
    D --> E[(MySQL Database)]

    F[JWT Authentication Filter] --> B
    G[Spring Security] --> F

    B --> H[DTOs]
    C --> I[Entities]
    C --> J[Exception Handling]
```

## Project Structure

```text
food-zone/
├── .mvn/
│   └── wrapper/
├── postman/
│   └── Food Zone API.postman_collection.json
├── src/
│   ├── main/
│   │   ├── java/com/aquib/food_zone/
│   │   │   ├── config/
│   │   │   │   ├── OpenApiConfig.java
│   │   │   │   └── SecurityConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── CollectionCenterController.java
│   │   │   │   ├── DonationBatchController.java
│   │   │   │   ├── DonorController.java
│   │   │   │   └── UserController.java
│   │   │   ├── dto/
│   │   │   │   ├── request/
│   │   │   │   │   ├── AssignCollectionCenterRequest.java
│   │   │   │   │   ├── DonationBatchRequest.java
│   │   │   │   │   ├── DonorPatchRequest.java
│   │   │   │   │   ├── DonorRequest.java
│   │   │   │   │   ├── LoginRequest.java
│   │   │   │   │   └── UserRequest.java
│   │   │   │   └── response/
│   │   │   │       ├── ApiResponse.java
│   │   │   │       ├── DonationBatchResponse.java
│   │   │   │       ├── DonorResponse.java
│   │   │   │       ├── ErrorResponse.java
│   │   │   │       ├── LoginResponse.java
│   │   │   │       └── UserResponse.java
│   │   │   ├── entity/
│   │   │   ├── enums/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── security/
│   │   │   ├── service/
│   │   │   └── FoodZoneApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-dev.properties
│   │       └── application-prod.properties
│   └── test/
│       └── java/com/aquib/food_zone/
│           ├── controller/
│           │   └── DonationBatchControllerTest.java
│           ├── service/
│           │   └── DonationBatchServiceTest.java
│           └── FoodZoneApplicationTests.java
├── .env.example
├── .gitattributes
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

### Package Responsibilities

| Package | Responsibility |
|---|---|
| `config` | Security and OpenAPI configuration |
| `controller` | REST API endpoints |
| `dto` | Request and response objects |
| `entity` | JPA entities and database models |
| `enums` | Donation status and user roles |
| `exception` | Custom exceptions and global exception handling |
| `repository` | Database access using Spring Data JPA |
| `security` | JWT authentication and user details |
| `service` | Business logic and application workflows |

## API Endpoints

All endpoints use the base URL:

```text
http://localhost:8080
```

### Authentication

Base path: `/api/auth`

| HTTP Method | Endpoint | Description | Success Status |
|---|---|---|---|
| POST | `/api/auth/register` | Register a new user and create an associated donor profile | 201 Created |
| POST | `/api/auth/login` | Authenticate user and generate JWT access token | 200 OK |

### Donors

| HTTP Method | Endpoint | Description | Success Status |
|---|---|---|---|
| GET | `/api/donors` | Retrieve donors with pagination and optional filters | 200 OK |
| GET | `/api/donors/{id}` | Retrieve donor by ID | 200 OK |
| POST | `/api/donors` | Create a donor | 201 Created |
| PUT | `/api/donors/{id}` | Update donor details | 200 OK |
| PATCH | `/api/donors/{id}` | Partially update donor details | 200 OK |
| DELETE | `/api/donors/{id}` | Delete a donor | 204 No Content |

**Supported query parameters:**

| Parameter | Description |
|---|---|
| `page` | Page number |
| `size` | Number of records per page |
| `sort` | Sorting criteria |
| `name` | Filter donors by name |
| `city` | Filter donors by city |

Example:

```http
GET /api/donors?name=John&city=Lucknow&page=0&size=10
```

All donor management endpoints require the `ADMIN` role.

### Donation Batches

Base path: `/api/donation-batches`

| HTTP Method | Endpoint | Description | Success Status |
|---|---|---|---|
| POST | `/api/donation-batches` | Create a food donation batch | 201 Created |
| POST | `/api/donation-batches/{batchId}/assign` | Assign a collection center to a donation batch | 200 OK |

**Access control:**
- Creating a donation batch: `ADMIN`, `DONOR`.
- Assigning a collection center: `ADMIN`.

### Collection Centers

Base path: `/api/collection-centers`

| HTTP Method | Endpoint | Description | Success Status |
|---|---|---|---|
| POST | `/api/collection-centers` | Create a collection center | 201 Created |
| GET | `/api/collection-centers` | Retrieve all collection centers | 200 OK |
| GET | `/api/collection-centers/{id}` | Retrieve collection center by ID | 200 OK |
| PUT | `/api/collection-centers/{id}` | Update collection center details | 200 OK |
| DELETE | `/api/collection-centers/{id}` | Delete a collection center | 204 No Content |

**Access control:**
- Create, list, and delete: `ADMIN`.
- Retrieve and update by ID: `ADMIN`, `COLLECTION_CENTER`.

## Authentication

Food Zone uses JWT-based authentication with Spring Security.

### Registration

1. Register through `/api/auth/register`.
2. A new user account and associated donor profile are created.
3. Newly registered users receive the `DONOR` role.

Admin and collection center accounts are managed separately.

### Login

1. Send user credentials to `/api/auth/login`.
2. Receive a JWT access token.
3. Include the token in the Authorization header when accessing protected endpoints.

```http
Authorization: Bearer <your_access_token>
```

JWT expiration is configured to 15 minutes.

## Configuration

The application supports separate development and production profiles.

- `application.properties` – Common application configuration.
- `application-dev.properties` – Development database configuration.
- `application-prod.properties` – Production database configuration.

Sensitive configuration values are externalized using environment variables.

## Getting Started

### Prerequisites

- Java 21
- MySQL
- Git
- Postman (optional)
- IntelliJ IDEA or another Java IDE

### 1. Clone the Repository

```bash
git clone https://github.com/theaquibjaved/foodzone.git
cd foodzone
```

### 2. Create the Database

Create a MySQL database:

```sql
CREATE DATABASE food_zone;
```

### 3. Configure Environment Variables

Create a `.env` file in the project root, alongside `pom.xml`.

Use `.env.example` as a reference:

```properties
spring.profiles.active=dev

DB_URL=jdbc:mysql://localhost:3306/food_zone
DB_USERNAME=your_username
DB_PASSWORD=your_password

JWT_SECRET=your_base64_encoded_secret
```

Replace the placeholder values with your local configuration.

**Important:** Never commit your actual `.env` file or expose database credentials and JWT secrets.

### 4. Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Or, using the Maven Wrapper:

```bash
./mvnw spring-boot:run
```

On Windows:

```cmd
mvnw.cmd spring-boot:run
```

The application starts at:

```text
http://localhost:8080
```

## Swagger API Documentation

Food Zone uses Swagger UI for interactive API documentation.

Once the application is running, access:

**Swagger UI:**

http://localhost:8080/swagger-ui/index.html

**OpenAPI JSON:**

http://localhost:8080/v3/api-docs

You can explore endpoints, view request and response schemas, and authorize protected endpoints using a JWT access token.


## Production Deployment

Food Zone is deployed on Railway.

**Production Swagger UI:**
https://foodzone-production.up.railway.app/swagger-ui/index.html

**OpenAPI Documentation:**
https://foodzone-production.up.railway.app/v3/api-docs

The backend uses Railway MySQL for its production database.
Production credentials and JWT secrets are managed through environment variables.

## Postman Collection

A Postman collection is included in the repository.

**Collection location:**

```text
postman/Food Zone API.postman_collection.json
```

Import the JSON file into Postman to explore and test the API requests.

Configure the `baseUrl` and JWT token variables before testing protected endpoints.

## Testing

The project uses JUnit 5 and Mockito for automated testing.

Current test coverage includes:
- Donation batch service unit tests.
- Database integration testing.
- Application context loading.

Run tests using:

```bash
mvn test
```

## Future Improvements

- Collection center ownership enforcement.
- Expanded automated controller and security tests.
- Additional API documentation refinements.

## Author

**[Aquib Javed](https://github.com/theaquibjaved)**

