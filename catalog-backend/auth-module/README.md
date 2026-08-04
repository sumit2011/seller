# Authentication Module

## Overview

The Authentication Module handles user registration, login, JWT token management, and authentication operations for the Product Catalogue SaaS Platform.

## Features

- User registration with email validation
- User login with JWT token generation
- JWT access token (15 minutes expiration)
- JWT refresh token (7 days expiration)
- Token refresh mechanism
- Logout with token invalidation
- BCrypt password hashing
- Redis-based token blacklist
- Role-based access control (SELLER, ADMIN)

## Architecture

### Layers

1. **Controller Layer** (`AuthController`)
   - REST API endpoints for authentication operations
   - Request validation
   - Response formatting

2. **Service Layer** (`AuthService`, `JwtService`)
   - Business logic for authentication
   - JWT token generation and validation
   - Token management with Redis
   - Password encoding

3. **Repository Layer** (`UserRepository`)
   - Data access for User entity
   - Custom queries for email lookup

4. **Entity Layer** (`User`)
   - JPA entity representing users
   - Extends BaseEntity for common fields

5. **DTO Layer** (Records)
   - `RegisterRequest` - User registration input
   - `LoginRequest` - Login credentials
   - `AuthResponse` - Authentication response with tokens
   - `RefreshTokenRequest` - Token refresh input
   - `UserResponse` - User information output

6. **Mapper Layer** (`UserMapper`)
   - MapStruct mapper for entity-DTO conversion

7. **Config Layer** (`AuthConfig`)
   - Spring Security configuration
   - JWT authentication filter setup
   - Authentication provider configuration

8. **Filter Layer** (`JwtAuthenticationFilter`)
   - JWT token validation on each request
   - Token blacklist checking
   - Security context population

9. **Exception Layer** (`AuthException`, `UserAlreadyExistsException`)
   - Custom exceptions for authentication errors

10. **Validation Layer** (`AuthValidator`)
    - Custom validation logic

## API Endpoints

### POST /api/v1/auth/register
Register a new user.

**Request Body:**
```json
{
  "email": "seller@example.com",
  "password": "securePassword123",
  "role": "SELLER"
}
```

**Response:**
```json
{
  "success": true,
  "data": {
    "id": "uuid",
    "email": "seller@example.com",
    "role": "SELLER",
    "createdAt": "2024-01-01T00:00:00Z",
    "updatedAt": "2024-01-01T00:00:00Z"
  },
  "message": "User registered successfully",
  "timestamp": "2024-01-01T00:00:00Z"
}
```

### POST /api/v1/auth/login
Login user and receive JWT tokens.

**Request Body:**
```json
{
  "email": "seller@example.com",
  "password": "securePassword123"
}
```

**Response:**
```json
{
  "success": true,
  "data": {
    "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "tokenType": "Bearer",
    "userId": "uuid",
    "email": "seller@example.com",
    "role": "SELLER"
  },
  "message": "Login successful",
  "timestamp": "2024-01-01T00:00:00Z"
}
```

### POST /api/v1/auth/refresh
Refresh access token using refresh token.

**Request Body:**
```json
{
  "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

**Response:**
```json
{
  "success": true,
  "data": {
    "accessToken": "newAccessToken",
    "refreshToken": "newRefreshToken",
    "tokenType": "Bearer",
    "userId": "uuid",
    "email": "seller@example.com",
    "role": "SELLER"
  },
  "message": "Token refreshed successfully",
  "timestamp": "2024-01-01T00:00:00Z"
}
```

### POST /api/v1/auth/logout
Logout user and invalidate refresh token.

**Headers:**
- `X-User-Id`: User UUID

**Response:**
```json
{
  "success": true,
  "data": null,
  "message": "Logout successful",
  "timestamp": "2024-01-01T00:00:00Z"
}
```

### GET /api/v1/auth/me
Get current user information.

**Headers:**
- `X-User-Id`: User UUID

**Response:**
```json
{
  "success": true,
  "data": {
    "id": "uuid",
    "email": "seller@example.com",
    "role": "SELLER",
    "createdAt": "2024-01-01T00:00:00Z",
    "updatedAt": "2024-01-01T00:00:00Z"
  },
  "timestamp": "2024-01-01T00:00:00Z"
}
```

## Security Features

### Password Security
- BCrypt hashing with default strength (10 rounds)
- Never store plain text passwords
- Password validation (minimum 8 characters)

### JWT Security
- HS256 algorithm for token signing
- Access token: 15 minutes expiration
- Refresh token: 7 days expiration
- Token rotation on refresh
- Token blacklist in Redis for logout

### Redis Integration
- Refresh token storage with TTL
- Token blacklist for logout
- Token validation against blacklist

### Spring Security Configuration
- Stateless session management
- CSRF disabled for API
- Public endpoints: register, login, refresh
- Protected endpoints: logout, me
- JWT authentication filter

## Database Schema

### users table

```sql
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_users_email ON users(email);
```

## Configuration

### Application Properties

```yaml
# JWT Configuration
jwt:
  secret: ${JWT_SECRET:your-secret-key-must-be-at-least-256-bits-long-for-hs256}
  expiration: 900000  # 15 minutes
  refresh-expiration: 604800000  # 7 days

# Redis Configuration
spring:
  data:
    redis:
      host: ${REDIS_HOST:localhost}
      port: ${REDIS_PORT:6379}
```

## Dependencies

- Spring Boot Starter Web
- Spring Boot Starter Security
- Spring Boot Starter Data JPA
- Spring Boot Starter Data Redis
- Spring Boot Starter Validation
- JWT (io.jsonwebtoken:jjwt-api)
- Lombok
- MapStruct

## Testing

### Unit Tests
- `AuthServiceTest` - Service layer tests
- `JwtServiceTest` - JWT service tests

### Integration Tests
- `AuthControllerTest` - Controller integration tests

### Running Tests
```bash
mvn test -pl auth-module
```

## Error Handling

### UserAlreadyExistsException
Thrown when attempting to register with an email that already exists.

**Status Code:** 409 Conflict

### AuthException
Thrown for authentication-related errors (invalid credentials, user not found, etc.).

**Status Code:** 401 Unauthorized

## Best Practices

1. **Password Security**
   - Always use BCrypt for password hashing
   - Never log or expose passwords
   - Enforce strong password policies

2. **Token Management**
   - Use short-lived access tokens
   - Implement token rotation on refresh
   - Blacklist tokens on logout

3. **Rate Limiting**
   - Implement rate limiting on login endpoint
   - Use Redis for rate limit counters

4. **Validation**
   - Validate email format
   - Enforce password complexity
   - Validate role values

5. **Logging**
   - Log authentication events
   - Never log sensitive data
   - Use appropriate log levels

## Future Enhancements

- Email verification on registration
- Password reset functionality
- Two-factor authentication (2FA)
- OAuth2 integration (Google, Facebook)
- Session management
- Device management
- Audit logging for security events
- Account lockout after failed attempts
