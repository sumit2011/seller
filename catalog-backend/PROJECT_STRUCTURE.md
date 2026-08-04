# Backend Project Structure

## Directory Layout

```
catalog-backend/
├── pom.xml                                    # Root POM
├── README.md
│
├── application/                               # Main application module
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/catalog/application/
│       │   │   ├── Application.java          # Spring Boot main class
│       │   │   ├── config/                   # Application configuration
│       │   │   │   ├── SecurityConfig.java
│       │   │   │   ├── RedisConfig.java
│       │   │   │   ├── JpaConfig.java
│       │   │   │   ├── FlywayConfig.java
│       │   │   │   └── WebConfig.java
│       │   │   ├── exception/                # Global exception handling
│       │   │   │   ├── GlobalExceptionHandler.java
│       │   │   │   └── ErrorResponse.java
│       │   │   └── filter/                   # Filters
│       │   │       ├── JwtAuthenticationFilter.java
│       │   │       └── RateLimitFilter.java
│       │   └── resources/
│       │       ├── application.yml
│       │       ├── application-dev.yml
│       │       └── application-prod.yml
│       └── test/
│           └── java/com/catalog/application/
│
├── common/                                    # Common utilities and DTOs
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/com/catalog/common/
│           │   ├── dto/                      # Common DTOs
│           │   │   ├── ApiResponse.java
│           │   │   ├── PageResponse.java
│           │   │   ├── ErrorResponse.java
│           │   │   └── ValidationError.java
│           │   ├── entity/                   # Base entities
│           │   │   ├── BaseEntity.java
│           │   │   └── AuditableEntity.java
│           │   ├── exception/                # Common exceptions
│           │   │   ├── ResourceNotFoundException.java
│           │   │   ├── BusinessException.java
│           │   │   ├── ValidationException.java
│           │   │   └── AuthenticationException.java
│           │   ├── util/                     # Utilities
│           │   │   ├── SlugUtil.java
│           │   │   ├── ValidationUtil.java
│           │   │   └── DateUtil.java
│           │   ├── constant/                 # Constants
│           │   │   ├── Role.java
│           │   │   ├── OrderStatus.java
│           │   │   ├── ProductStatus.java
│           │   │   └── CacheConstants.java
│           │   └── annotation/               # Custom annotations
│           │       ├── UniqueEmail.java
│           │       ├── UniqueSlug.java
│           │       └── ValidImage.java
│           └── resources/
│
├── shared/                                    # Domain events and integration
│   ├── pom.xml
│   └── src/
│       └── main/
│           └── java/com/catalog/shared/
│               ├── event/                    # Domain events
│               │   ├── DomainEvent.java
│               │   ├── OrderCreatedEvent.java
│               │   ├── OrderStatusChangedEvent.java
│               │   ├── ProductCreatedEvent.java
│               │   └── StoreCreatedEvent.java
│               ├── handler/                   # Event handlers
│               │   └── EventHandler.java
│               └── integration/              # Integration interfaces
│                   └── NotificationService.java
│
├── auth-module/                               # Authentication module
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/com/catalog/auth/
│           │   ├── controller/
│           │   │   └── AuthController.java
│           │   ├── service/
│           │   │   ├── AuthService.java
│           │   │   └── JwtService.java
│           │   ├── repository/
│           │   │   └── UserRepository.java
│           │   ├── entity/
│           │   │   └── User.java
│           │   ├── dto/
│           │   │   ├── RegisterRequest.java
│           │   │   ├── LoginRequest.java
│           │   │   ├── AuthResponse.java
│           │   │   └── RefreshTokenRequest.java
│           │   ├── mapper/
│           │   │   └── UserMapper.java
│           │   ├── config/
│           │   │   └── AuthConfig.java
│           │   ├── exception/
│           │   │   └── AuthException.java
│           │   └── validation/
│           │       └── AuthValidator.java
│           └── resources/
│               └── db/migration/             # Flyway migrations
│                   └── V1__create_users_table.sql
│       └── test/
│
├── seller-module/                             # Seller management
│   └── src/
│       └── main/
│           └── java/com/catalog/seller/
│               ├── controller/
│               ├── service/
│               ├── repository/
│               ├── entity/
│               ├── dto/
│               ├── mapper/
│               ├── config/
│               ├── exception/
│               └── validation/
│
├── catalog-module/                             # Store and public catalogue
│   └── src/
│       └── main/
│           └── java/com/catalog/catalog/
│               ├── controller/
│               │   ├── StoreController.java
│               │   └── PublicCatalogController.java
│               ├── service/
│               ├── repository/
│               ├── entity/
│               │   └── Store.java
│               ├── dto/
│               ├── mapper/
│               ├── config/
│               ├── exception/
│               └── validation/
│
├── category-module/                            # Category management
│   └── src/
│       └── main/
│           └── java/com/catalog/category/
│               ├── controller/
│               ├── service/
│               ├── repository/
│               ├── entity/
│               ├── dto/
│               ├── mapper/
│               ├── config/
│               ├── exception/
│               └── validation/
│
├── product-module/                             # Product management
│   └── src/
│       └── main/
│           └── java/com/catalog/product/
│               ├── controller/
│               ├── service/
│               ├── repository/
│               ├── entity/
│               │   ├── Product.java
│               │   └── ProductImage.java
│               ├── dto/
│               ├── mapper/
│               ├── config/
│               ├── exception/
│               └── validation/
│
├── order-module/                               # Order management
│   └── src/
│       └── main/
│           └── java/com/catalog/order/
│               ├── controller/
│               ├── service/
│               ├── repository/
│               ├── entity/
│               │   ├── Order.java
│               │   ├── OrderItem.java
│               │   └── Customer.java
│               ├── dto/
│               ├── mapper/
│               ├── config/
│               ├── exception/
│               └── validation/
│
├── analytics-module/                           # Analytics and reporting
│   └── src/
│       └── main/
│           └── java/com/catalog/analytics/
│               ├── controller/
│               ├── service/
│               ├── repository/
│               ├── entity/
│               │   ├── StoreVisit.java
│               │   └── ProductView.java
│               ├── dto/
│               ├── mapper/
│               ├── config/
│               ├── exception/
│               └── validation/
│
├── notification-module/                        # Notification service
│   └── src/
│       └── main/
│           └── java/com/catalog/notification/
│               ├── controller/
│               ├── service/
│               ├── repository/
│               ├── entity/
│               ├── dto/
│               ├── mapper/
│               ├── config/
│               ├── exception/
│               └── validation/
│
└── storage-module/                             # File storage
    └── src/
        └── main/
            └── java/com/catalog/storage/
                ├── controller/
                ├── service/
                ├── repository/
                ├── entity/
                ├── dto/
                ├── mapper/
                ├── config/
                │   ├── MinioConfig.java
                │   └── S3Config.java
                ├── exception/
                └── validation/
```

## Module Dependencies

```
application
├── auth-module
├── seller-module
├── catalog-module
├── category-module
├── product-module
│   └── storage-module
├── order-module
├── analytics-module
├── notification-module
└── storage-module

All business modules depend on:
├── common
└── shared
```

## Package Naming Conventions

- **controller**: REST API controllers
- **service**: Business logic services
- **repository**: JPA repositories
- **entity**: JPA entities
- **dto**: Data Transfer Objects (Java Records)
- **mapper**: MapStruct mappers
- **config**: Spring configuration classes
- **exception**: Custom exceptions
- **validation**: Custom validators
- **util**: Utility classes
- **constant**: Constants and enums

## Key Principles

1. **No Circular Dependencies**: Modules only depend on common and shared
2. **Constructor Injection**: Use constructor injection for all dependencies
3. **DTOs Everywhere**: Never expose entities to controllers
4. **Business Logic in Services**: Controllers only orchestrate
5. **Repository Pattern**: Use Spring(Data JPA repositories
6. **SOLID Principles**: Single responsibility, open/closed, etc.
7. **Clean Architecture**: Clear separation of concerns
8. **Domain Driven Design**: Domain-first approach where appropriate
