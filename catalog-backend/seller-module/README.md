# Seller Module

## Overview

The Seller Module handles all seller-related operations including seller profile management, verification, and activation/deactivation. This module is part of the modular monolith architecture of the Product Catalogue SaaS Platform.

## Features

- **Seller Profile Management**
  - Create seller profile
  - Update seller information
  - Delete seller (admin only)
  - Get seller by ID or user ID

- **Seller Verification**
  - Verify seller accounts (admin only)
  - Track verification date

- **Seller Status Management**
  - Activate seller (admin only)
  - Deactivate seller (admin only)
  - Filter by active status

- **Search and Filtering**
  - Search sellers by business name
  - Get all sellers with pagination (admin only)
  - Get active sellers (public)
  - Filter by city, country

## Architecture

### Package Structure

```
com.catalog.seller/
├── controller/          # REST controllers
│   └── SellerController.java
├── service/            # Business logic
│   └── SellerService.java
├── repository/         # Data access
│   └── SellerRepository.java
├── entity/             # JPA entities
│   └── Seller.java
├── dto/                # Data transfer objects
│   ├── SellerRequest.java
│   ├── SellerResponse.java
│   └── SellerUpdateRequest.java
├── mapper/             # MapStruct mappers
│   └── SellerMapper.java
├── exception/          # Custom exceptions
│   ├── SellerException.java
│   ├── SellerAlreadyExistsException.java
│   └── SellerNotFoundException.java
├── validation/         # Business validation
│   └── SellerValidator.java
└── resources/
    └── db/migration/   # Flyway migrations
        └── V1__create_sellers_table.sql
```

## Database Schema

### Sellers Table

```sql
CREATE TABLE sellers (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL UNIQUE REFERENCES users(id) ON DELETE CASCADE,
    business_name VARCHAR(255) NOT NULL,
    contact_email VARCHAR(255) NOT NULL,
    contact_phone VARCHAR(50),
    address TEXT,
    city VARCHAR(100),
    state VARCHAR(100),
    country VARCHAR(100) DEFAULT 'USA',
    postal_code VARCHAR(20),
    tax_id VARCHAR(50),
    is_active BOOLEAN DEFAULT true,
    is_verified BOOLEAN DEFAULT false,
    verification_date TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
```

### Indexes

- `idx_sellers_user_id` - For faster user ID lookups
- `idx_sellers_business_name` - For business name search
- `idx_sellers_contact_email` - For contact email search
- `idx_sellers_is_active` - For active status filtering

## API Endpoints

### Public Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/seller/active` | Get all active sellers |
| GET | `/api/v1/seller/search` | Search sellers by business name |

### Seller Endpoints (Requires SELLER role)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/seller` | Create seller profile |
| GET | `/api/v1/seller/{id}` | Get seller by ID |
| GET | `/api/v1/seller/user/{userId}` | Get seller by user ID |
| GET | `/api/v1/seller/me` | Get current seller profile |
| PUT | `/api/v1/seller/{id}` | Update seller profile |

### Admin Endpoints (Requires ADMIN role)

| Method | Endpoint | Description |
|--------|----------|-------------|
| DELETE | `/api/v1/seller/{id}` | Delete seller |
| GET | `/api/v1/seller` | Get all sellers (paginated) |
| POST | `/api/v1/seller/{id}/verify` | Verify seller |
| POST | `/api/v1/seller/{id}/deactivate` | Deactivate seller |
| POST | `/api/v1/seller/{id}/activate` | Activate seller |

## DTOs

### SellerRequest

```java
public record SellerRequest(
    String businessName,
    String contactEmail,
    String contactPhone,
    String address,
    String city,
    String state,
    String country,
    String postalCode,
    String taxId
) {}
```

### SellerResponse

```java
public record SellerResponse(
    UUID id,
    UUID userId,
    String businessName,
    String contactEmail,
    String contactPhone,
    String address,
    String city,
    String state,
    String country,
    String postalCode,
    String taxId,
    Boolean isActive,
    Boolean isVerified,
    Instant verificationDate,
    Instant createdAt,
    Instant updatedAt
) {}
```

### SellerUpdateRequest

```java
public record SellerUpdateRequest(
    String businessName,
    String contactEmail,
    String contactPhone,
    String address,
    String city,
    String state,
    String country,
    String postalCode,
    String taxId,
    Boolean isActive
) {}
```

## Validation Rules

### SellerRequest

- `businessName`: Required, max 255 characters
- `contactEmail`: Required, valid email format, max 255 characters
- `contactPhone`: Optional, valid phone format (10-15 digits, optional + prefix)
- `city`: Optional, max 100 characters
- `state`: Optional, max 100 characters
- `country`: Optional, max 100 characters
- `postalCode`: Optional, 5-20 alphanumeric characters
- `taxId`: Optional, 5-50 alphanumeric characters

## Security

### Authorization

- **Public**: Active sellers list, search
- **SELLER**: Create/update own profile, view profiles
- **ADMIN**: All operations including delete, verify, activate/deactivate

### Authentication

All endpoints (except public ones) require JWT authentication. The user ID is extracted from the JWT token and passed via the `X-User-Id` header.

## Error Handling

### Custom Exceptions

- `SellerNotFoundException` - Seller not found
- `SellerAlreadyExistsException` - Seller already exists for user
- `SellerException` - General seller errors

### Error Response Format

```json
{
  "success": false,
  "error": {
    "code": "SELLER_NOT_FOUND",
    "message": "Seller not found with id: {id}",
    "details": []
  },
  "timestamp": "2024-01-01T00:00:00Z"
}
```

## Dependencies

### Module Dependencies

- `common` - Base entities, DTOs, exceptions
- `shared` - Shared utilities

### External Dependencies

- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Boot Starter Validation
- Lombok
- MapStruct
- SpringDoc OpenAPI

## Testing

### Unit Tests

- `SellerServiceTest` - Service layer tests
  - Create seller (success, already exists)
  - Get seller by ID/user ID (success, not found)
  - Update seller (success, not found)
  - Delete seller (success, not found)
  - Verify seller
  - Activate/Deactivate seller

### Integration Tests

- `SellerControllerTest` - Controller layer tests
  - All endpoints with proper authentication/authorization
  - Request/response validation
  - Error scenarios

## Configuration

### Application Properties

```properties
# Seller module specific properties can be added here
seller.verification.required=true
seller.default.country=USA
```

## Future Enhancements

1. **Seller Dashboard**
   - Analytics integration
   - Performance metrics

2. **Multi-location Support**
   - Multiple addresses per seller
   - Location-based inventory

3. **Seller Tiers**
   - Basic, Premium, Enterprise
   - Tier-based features

4. **Seller Onboarding**
   - Step-by-step wizard
   - Document upload (tax ID, business license)

5. **Seller Settings**
   - Notification preferences
   - Theme customization
   - Branding options

## Best Practices

1. **Always validate input** - Use Bean Validation annotations
2. **Use DTOs** - Never expose entities directly
3. **Handle exceptions** - Use custom exceptions with proper error codes
4. **Log operations** - Use SLF4J for logging
5. **Use transactions** - Annotate service methods with @Transactional
6. **Test thoroughly** - Unit and integration tests for all operations
7. **Document APIs** - Use OpenAPI annotations
8. **Follow naming conventions** - Consistent naming across the codebase

## Troubleshooting

### Common Issues

1. **Seller creation fails with "Seller already exists"**
   - Check if seller profile already exists for the user
   - Use update endpoint instead

2. **Verification fails**
   - Ensure user has ADMIN role
   - Check seller ID is valid

3. **Search returns no results**
   - Check business name spelling
   - Verify seller is active

## Support

For issues or questions related to the Seller Module, please refer to:
- Main architecture documentation: `/ARCHITECTURE.md`
- Database schema: `/DATABASE_SCHEMA.md`
- Project structure: `/catalog-backend/PROJECT_STRUCTURE.md`
