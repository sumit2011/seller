# Store Module (Catalog Module)

## Overview

The Store Module handles all store-related operations including store creation, management, customization, and visibility control. This module is part of the modular monolith architecture of the Product Catalogue SaaS Platform.

## Features

- **Store Management**
  - Create store profile (one per seller)
  - Update store information
  - Delete store (admin only)
  - Get store by ID, seller ID, or slug

- **Store Customization**
  - Custom store name and slug
  - Store description
  - Logo and banner images
  - Theme color customization
  - Custom domain support

- **Store Visibility**
  - Public/Private store toggle
  - Active/Inactive status
  - Public store directory

- **Search and Discovery**
  - Search stores by name
  - Get all stores (admin only)
  - Get active stores
  - Get public stores
  - Access store by slug (public URL)

## Architecture

### Package Structure

```
com.catalog.catalog/
├── controller/          # REST controllers
│   └── StoreController.java
├── service/            # Business logic
│   └── StoreService.java
├── repository/         # Data access
│   └── StoreRepository.java
├── entity/             # JPA entities
│   └── Store.java
├── dto/                # Data transfer objects
│   ├── StoreRequest.java
│   ├── StoreResponse.java
│   └── StoreUpdateRequest.java
├── mapper/             # MapStruct mappers
│   └── StoreMapper.java
├── exception/          # Custom exceptions
│   ├── StoreException.java
│   ├── StoreAlreadyExistsException.java
│   └── StoreNotFoundException.java
├── validation/         # Business validation
│   └── StoreValidator.java
└── resources/
    └── db/migration/   # Flyway migrations
        └── V1__create_stores_table.sql
```

## Database Schema

### Stores Table

```sql
CREATE TABLE stores (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    seller_id UUID NOT NULL REFERENCES sellers(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    slug VARCHAR(255) NOT NULL UNIQUE,
    description TEXT,
    logo_url VARCHAR(500),
    banner_url VARCHAR(500),
    theme_color VARCHAR(7) DEFAULT '#3B82F6',
    custom_domain VARCHAR(255),
    is_active BOOLEAN DEFAULT true,
    is_public BOOLEAN DEFAULT true,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
```

### Indexes

- `idx_stores_seller_id` - For seller ID lookups
- `idx_stores_slug` - For slug-based public URLs
- `idx_stores_name` - For name search
- `idx_stores_is_active` - For active status filtering
- `idx_stores_is_public` - For public status filtering
- `idx_stores_seller_id_unique` - Ensures one store per seller

### Constraints

- Unique constraint on `slug` - Ensures unique public URLs
- Unique constraint on `seller_id` - One store per seller
- Foreign key to `sellers` table with CASCADE delete

## API Endpoints

### Public Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/store/slug/{slug}` | Get store by slug (public URL) |
| GET | `/api/v1/store/active` | Get all active stores |
| GET | `/api/v1/store/public` | Get all public stores |
| GET | `/api/v1/store/search` | Search stores by name |

### Seller Endpoints (Requires SELLER role)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/store` | Create store |
| GET | `/api/v1/store/{id}` | Get store by ID |
| GET | `/api/v1/store/seller/{sellerId}` | Get store by seller ID |
| GET | `/api/v1/store/me` | Get current seller's store |
| PUT | `/api/v1/store/{id}` | Update store |
| POST | `/api/v1/store/{id}/public` | Make store public |
| POST | `/api/v1/store/{id}/private` | Make store private |

### Admin Endpoints (Requires ADMIN role)

| Method | Endpoint | Description |
|--------|----------|-------------|
| DELETE | `/api/v1/store/{id}` | Delete store |
| GET | `/api/v1/store` | Get all stores (paginated) |
| POST | `/api/v1/store/{id}/deactivate` | Deactivate store |
| POST | `/api/v1/store/{id}/activate` | Activate store |

## DTOs

### StoreRequest

```java
public record StoreRequest(
    String name,
    String slug,
    String description,
    String logoUrl,
    String bannerUrl,
    String themeColor,
    String customDomain
) {}
```

### StoreResponse

```java
public record StoreResponse(
    UUID id,
    UUID sellerId,
    String name,
    String slug,
    String description,
    String logoUrl,
    String bannerUrl,
    String themeColor,
    String customDomain,
    Boolean isActive,
    Boolean isPublic,
    Instant createdAt,
    Instant updatedAt
) {}
```

### StoreUpdateRequest

```java
public record StoreUpdateRequest(
    String name,
    String description,
    String logoUrl,
    String bannerUrl,
    String themeColor,
    String customDomain,
    Boolean isActive,
    Boolean isPublic
) {}
```

## Validation Rules

### StoreRequest

- `name`: Required, max 255 characters
- `slug`: Required, max 255 characters, only lowercase letters, numbers, and hyphens
- `description`: Optional, text
- `logoUrl`: Optional, valid URL
- `bannerUrl`: Optional, valid URL
- `themeColor`: Optional, valid hex color (#RRGGBB)
- `customDomain`: Optional, valid domain format

### Business Rules

- One store per seller (enforced by unique constraint)
- Slug must be unique across all stores
- Store is active and public by default

## Security

### Authorization

- **Public**: Access store by slug, view active/public stores, search
- **SELLER**: Create/update own store, manage visibility
- **ADMIN**: All operations including delete, activate/deactivate

### Authentication

All endpoints (except public ones) require JWT authentication. The seller ID is extracted from the JWT token and passed via the `X-Seller-Id` header.

## Store URL Structure

### Public Store Access

Stores can be accessed via their slug:
```
https://platform.com/store/{slug}
```

### Custom Domain

If a custom domain is configured:
```
https://custom-domain.com
```

## Error Handling

### Custom Exceptions

- `StoreNotFoundException` - Store not found
- `StoreAlreadyExistsException` - Store already exists for seller or slug
- `StoreException` - General store errors

### Error Response Format

```json
{
  "success": false,
  "error": {
    "code": "STORE_NOT_FOUND",
    "message": "Store not found with slug: {slug}",
    "details": []
  },
  "timestamp": "2024-01-01T00:00:00Z"
}
```

## Dependencies

### Module Dependencies

- `common` - Base entities, DTOs, exceptions, utilities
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

- `StoreServiceTest` - Service layer tests
  - Create store (success, already exists by seller/slug)
  - Get store by ID/seller ID/slug (success, not found)
  - Update store (success, not found)
  - Delete store (success, not found)
  - Activate/Deactivate store
  - Make store public/private

### Integration Tests

- `StoreControllerTest` - Controller layer tests
  - All endpoints with proper authentication/authorization
  - Request/response validation
  - Error scenarios

## Configuration

### Application Properties

```properties
# Store module specific properties
store.slug.min.length=3
store.slug.max.length=255
store.theme.default=#3B82F6
store.custom.domain.enabled=true
```

## Future Enhancements

1. **Multi-language Support**
   - Store name and description in multiple languages
   - Language-specific content

2. **Advanced Customization**
   - Custom CSS
   - Custom fonts
   - Layout templates

3. **Store Analytics**
   - Visitor tracking
   - Page views
   - Conversion rates

4. **Store Settings**
   - SEO settings
   - Social media integration
   - Payment gateway configuration

5. **Store Cloning**
   - Template stores
   - Quick setup from templates

## Best Practices

1. **Slug Generation** - Use `SlugUtil` to generate SEO-friendly slugs
2. **URL Validation** - Always validate custom domains before assignment
3. **Image Handling** - Use storage module for logo/banner uploads
4. **Caching** - Cache public store data for performance
5. **Soft Delete** - Consider soft delete instead of hard delete
6. **Audit Trail** - Track store configuration changes
7. **Rate Limiting** - Implement rate limiting on public endpoints

## Troubleshooting

### Common Issues

1. **Store creation fails with "Store already exists"**
   - Check if seller already has a store
   - Check if slug is already taken

2. **Slug validation fails**
   - Ensure slug contains only lowercase letters, numbers, and hyphens
   - Slug must be at least 3 characters

3. **Custom domain not working**
   - Verify DNS configuration
   - Check if custom domain is unique
   - Ensure SSL certificate is configured

4. **Store not appearing in public directory**
   - Check if store is marked as public
   - Check if store is active
   - Verify seller is active and verified

## Support

For issues or questions related to the Store Module, please refer to:
- Main architecture documentation: `/ARCHITECTURE.md`
- Database schema: `/DATABASE_SCHEMA.md`
- Project structure: `/catalog-backend/PROJECT_STRUCTURE.md`
- Seller module: `/catalog-backend/seller-module/README.md`
