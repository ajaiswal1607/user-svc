# User Service (user-svc)

A reactive, high-performance user management microservice built with Spring Boot WebFlux and AWS DynamoDB. This service provides REST APIs for creating, retrieving, updating, and deleting user records with non-blocking, asynchronous operations.

## Overview

**user-svc** is a Spring Boot application that demonstrates modern reactive programming practices using Spring WebFlux. It leverages AWS DynamoDB for persistent data storage and exposes RESTful endpoints through functional routing for optimal performance and resource efficiency.

### Key Features

- **Reactive Programming**: Built with Project Reactor and Spring WebFlux for non-blocking I/O
- **Functional Routing**: Uses Spring WebFlux router functions instead of traditional @RestController annotations
- **AWS DynamoDB Integration**: Leverages AWS SDK for high-performance, scalable NoSQL database operations
- **Comprehensive Error Handling**: Global error handling with meaningful HTTP status codes
- **Structured Logging**: Uses SLF4J with Lombok for clean logging across all layers
- **API Documentation**: OpenAPI/Swagger integration with springdoc-openapi for automatic API documentation
- **Java 17**: Built with modern Java 17 language features
- **Validation**: Input validation using Spring Validation framework

## Technology Stack

- **Framework**: Spring Boot 4.0.7
- **Reactive Runtime**: Spring WebFlux with Project Reactor
- **Database**: AWS DynamoDB with AWS SDK v2.49.2
- **Java Version**: 17
- **Build Tool**: Gradle
- **Logging**: SLF4J + Lombok
- **API Documentation**: Springdoc OpenAPI 3.0.3
- **Testing**: Spring WebFlux Test framework with JUnit

## Project Structure

```
user-svc/
├── src/main/java/com/anand/user/
│   ├── UserSvcApplication.java          # Spring Boot application entry point
│   ├── config/
│   │   ├── DynamoDbClientConfig.java    # AWS DynamoDB client configuration
│   │   └── UserRouter.java              # WebFlux functional routing configuration
│   ├── constant/
│   │   └── UserConstant.java            # Application constants
│   ├── controller/
│   │   └── UserRESTController.java      # Deprecated - replaced by UserRouter
│   ├── entity/
│   │   └── Users.java                   # DynamoDB entity model
│   ├── exception/
│   │   └── UserException.java           # Custom exception handling
│   ├── mapper/
│   │   └── UserMapper.java              # Entity to/from DTO mapping
│   ├── model/
│   │   ├── UserRequest.java             # API request DTO
│   │   └── UserResponse.java            # API response DTO
│   ├── Property/
│   │   └── DynamoDB.java                # Configuration properties
│   ├── repository/
│   │   └── UserRepository.java          # DynamoDB repository
│   ├── service/
│   │   ├── IUserService.java            # Service interface
│   │   └── UserService.java             # Service implementation
│   └── util/
│       └── UserUtil.java                # Utility functions
├── src/main/resources/
│   └── application.yaml                 # Spring configuration
├── build.gradle                         # Gradle build configuration
└── README.md                            # This file
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Gradle 7.0+
- AWS credentials configured (for DynamoDB access)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd user-svc
   ```

2. **Configure AWS DynamoDB**
   Update `src/main/resources/application.yaml` with your DynamoDB configuration:
   ```yaml
   spring:
     application:
       name: user-svc
   aws:
     dynamodb:
       endpoint: http://localhost:8000  # Local DynamoDB or AWS endpoint
       region: us-east-1
   ```

3. **Build the project**
   ```bash
   ./gradlew build
   ```

4. **Run the application**
   ```bash
   ./gradlew bootRun
   ```

The service will start on `http://localhost:8080` by default.

## API Endpoints

All endpoints use the base path `/users` and support JSON payloads.

### 1. Create User (POST)
**Endpoint**: `POST /users`

Create a new user record.

**Request Body**:
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "555-1234"
}
```

**Response**: `201 Created`
```json
{
  "userId": "usr-123456",
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "555-1234",
  "createdAt": "2026-08-05T10:30:00Z"
}
```

### 2. Get User by ID (GET)
**Endpoint**: `GET /users/{userId}`

Retrieve a specific user by their ID.

**Response**: `200 OK`
```json
{
  "userId": "usr-123456",
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "555-1234",
  "createdAt": "2026-08-05T10:30:00Z"
}
```

**Error Response**: `404 Not Found`

### 3. Get All Users (GET)
**Endpoint**: `GET /users`

Retrieve all users as a stream of records.

**Response**: `200 OK`
```json
[
  {
    "userId": "usr-123456",
    "name": "John Doe",
    "email": "john.doe@example.com",
    "phone": "555-1234"
  },
  {
    "userId": "usr-123457",
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "phone": "555-5678"
  }
]
```

### 4. Update User (PUT)
**Endpoint**: `PUT /users/{userId}`

Update an existing user's information.

**Request Body**:
```json
{
  "name": "John Doe Updated",
  "email": "john.new@example.com",
  "phone": "555-9999"
}
```

**Response**: `200 OK`
```json
{
  "userId": "usr-123456",
  "name": "John Doe Updated",
  "email": "john.new@example.com",
  "phone": "555-9999",
  "updatedAt": "2026-08-05T11:45:00Z"
}
```

**Error Response**: `404 Not Found`

### 5. Delete User (DELETE)
**Endpoint**: `DELETE /users/{userId}`

Delete a user record.

**Response**: `204 No Content`

**Error Response**: `404 Not Found`

## Architecture

### Reactive Architecture

This application follows a reactive, functional programming model:

```
HTTP Request
    ↓
UserRouter (Functional Routing)
    ↓
Handler Methods (ServerRequest → Mono<ServerResponse>)
    ↓
IUserService (Reactive Service Layer)
    ↓
UserRepository (DynamoDB Access)
    ↓
DynamoDB Database
```

### Key Components

1. **UserRouter**: Defines all HTTP routes using `RouterFunction<ServerResponse>`. Each route is mapped to a handler method that processes the request reactively.

2. **UserService**: Implements business logic with reactive streams. Uses `Mono` for single-value operations and `Flux` for multi-value streams.

3. **UserRepository**: Provides data access layer for DynamoDB operations using the AWS SDK.

4. **DynamoDbClientConfig**: Configures and initializes the AWS DynamoDB client with proper credentials and settings.

## Error Handling

The application implements comprehensive error handling:

- **400 Bad Request**: Invalid input or malformed request body
- **404 Not Found**: User not found or resource doesn't exist
- **500 Internal Server Error**: Unexpected server errors

All errors are logged with appropriate context for debugging.

## Logging

Logging is configured using SLF4J with Lombok's `@Slf4j` annotation. Key log points:

- User creation/fetch/update/delete requests
- Error conditions with full exception details
- Performance metrics (optional)

## Testing

Run tests with:
```bash
./gradlew test
```

Tests cover:
- User CRUD operations
- Error scenarios
- Reactive stream behavior

## Performance Characteristics

- **Non-blocking I/O**: All operations are asynchronous and non-blocking
- **Reactive Streams**: Efficient handling of multiple concurrent requests
- **Resource Efficient**: Spring WebFlux uses fewer threads than traditional servlet models
- **Scalability**: Designed for high-concurrency scenarios

## Migration Notes

This project was migrated from traditional `@RestController`-based routing to functional Spring WebFlux router functions:

**Before**: Annotation-based routing with `@RestController`, `@PostMapping`, `@GetMapping`, etc.

**After**: Functional routing using `RouterFunction<ServerResponse>` for:
- Better functional composition
- Improved performance
- More explicit and type-safe routing
- Better support for middleware and filters

The old controller class is marked as deprecated but preserved for reference.

## Configuration Properties

Key application properties in `application.yaml`:

```yaml
spring:
  application:
    name: user-svc
  webflux:
    base-path: /

aws:
  dynamodb:
    endpoint: http://localhost:8000
    region: us-east-1

logging:
  level:
    root: INFO
    com.anand.user: DEBUG
```

## Troubleshooting

### DynamoDB Connection Issues
- Verify AWS credentials are properly configured
- Check DynamoDB endpoint URL in application properties
- Ensure IAM permissions allow DynamoDB operations

### Port Already in Use
- Default port is 8080. Change with: `server.port=8081`

### Build Failures
- Ensure Java 17+ is installed: `java -version`
- Clear Gradle cache: `./gradlew clean build`

## Future Enhancements

- [ ] Add request/response validation annotations
- [ ] Implement caching layer
- [ ] Add metrics collection (Micrometer)
- [ ] Implement database transactions
- [ ] Add authentication/authorization (OAuth2)
- [ ] Implement rate limiting
- [ ] Add circuit breaker pattern for resilience

## License

This project is part of the user service microservice portfolio.

## Contact

For questions or issues, please contact the development team.

---

**Last Updated**: August 5, 2026
