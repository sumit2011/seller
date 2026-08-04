# High-Level System Architecture

## Overview

This document describes the high-level architecture of the Product Catalogue SaaS Platform, a modular monolith application designed to help sellers create and share digital product catalogues with customers.

## Architecture Pattern

**Modular Monolith Architecture**

The application follows a modular monolith pattern, where the system is deployed as a single unit but internally organized into independent, loosely coupled modules. This approach provides:

- **Simplicity**: Easier deployment and monitoring compared to microservices
- **Performance**: No network overhead for inter-module communication
- **Modularity**: Clear boundaries between business domains
- **Scalability**: Can be split into microservices if needed in the future
- **Development Speed**: Faster development cycle with shared infrastructure

## System Components

```
┌─────────────────────────────────────────────────────────────────┐
│                         Client Layer                             │
├─────────────────────────────────────────────────────────────────┤
│  ┌──────────────────┐  ┌──────────────────┐  ┌──────────────┐  │
│  │  Public Catalog  │  │  Seller Dashboard│  │  Admin Panel  │  │
│  │  (Next.js)       │  │  (Next.js)       │  │  (Next.js)    │  │
│  └──────────────────┘  └──────────────────┘  └──────────────┘  │
└─────────────────────────────────────────────────────────────────┘
                              │
                              │ HTTPS
                              │
┌─────────────────────────────────────────────────────────────────┐
│                      API Gateway / Nginx                         │
│                    (SSL Termination, Routing)                    │
└─────────────────────────────────────────────────────────────────┘
                              │
                              │ HTTP
                              │
┌─────────────────────────────────────────────────────────────────┐
│                    Backend Application                            │
│                   (Spring Boot 3.x, Java 21)                      │
├─────────────────────────────────────────────────────────────────┤
│  ┌──────────────────────────────────────────────────────────┐   │
│  │                    Presentation Layer                      │   │
│  │  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌──────────────┐  │   │
│  │  │ Auth API │ │ Store API│ │ Product │ │ Order API    │  │   │
│  │  └──────────┘ └──────────┘ └──────────┘ └──────────────┘  │   │
│  └──────────────────────────────────────────────────────────┘   │
│                              │                                    │
│  ┌──────────────────────────────────────────────────────────┐   │
│  │                    Application Layer                      │   │
│  │  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌──────────────┐  │   │
│  │  │ Auth Svc │ │ Store Svc│ │ Product │ │ Order Svc    │  │   │
│  │  └──────────┘ └──────────┘ └──────────┘ └──────────────┘  │   │
│  └──────────────────────────────────────────────────────────┘   │
│                              │                                    │
│  ┌──────────────────────────────────────────────────────────┐   │
│  │                    Domain Layer                           │   │
│  │  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌──────────────┐  │   │
│  │  │ Auth     │ │ Store    │ │ Product │ │ Order        │  │   │
│  │  │ Domain   │ │ Domain   │ │ Domain  │ │ Domain       │  │   │
│  │  └──────────┘ └──────────┘ └──────────┘ └──────────────┘  │   │
│  └──────────────────────────────────────────────────────────┘   │
│                              │                                    │
│  ┌──────────────────────────────────────────────────────────┐   │
│  │                    Infrastructure Layer                  │   │
│  │  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌──────────────┐  │   │
│  │  │ Repos    │ │ Security │ │ Storage  │ │ Events       │  │   │
│  │  └──────────┘ └──────────┘ └──────────┘ └──────────────┘  │   │
│  └──────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        │                     │                     │
┌───────▼──────┐    ┌────────▼────────┐    ┌────────▼────────┐
│  PostgreSQL  │    │     Redis       │    │     MinIO       │
│  (Primary)   │    │   (Cache)       │    │   (Object Store)│
└──────────────┘    └─────────────────┘    └─────────────────┘
```

## Module Structure

### Core Modules

1. **Application Module**
   - Application configuration
   - Global exception handling
   - Response wrappers
   - Security configuration
   - CORS configuration

2. **Common Module**
   - Shared utilities
   - Common DTOs
   - Base entities
   - Custom annotations
   - Constants

3. **Shared Module**
   - Domain events
   - Event handlers
   - Common services
   - Integration interfaces

### Business Modules

4. **Auth Module**
   - User registration
   - Login/logout
   - JWT token management
   - Password management
   - Role-based access control

5. **Seller Module**
   - Seller profile management
   - Seller onboarding
   - Seller analytics

6. **Store Module**
   - Store creation/management
   - Store branding (logo, banner)
   - Store settings
   - Slug generation

7. **Category Module**
   - Category CRUD
   - Category hierarchy
   - Category organization

8. **Product Module**
   - Product CRUD
   - Product images
   - Inventory management
   - Product search
   - Product filtering

9. **Order Module**
   - Order creation
   - Order management
   - Order status updates
   - Cart management

10. **Analytics Module**
    - Store visits tracking
    - Product views tracking
    - Revenue analytics
    - Conversion metrics

11. **Notification Module**
    - Email notifications
    - Order notifications
    - Alert management

12. **Storage Module**
    - File upload handling
    - MinIO/S3 integration
    - Image optimization
    - URL generation

## Technology Stack

### Frontend
- **Framework**: Next.js 15 (App Router)
- **Language**: TypeScript
- **Styling**: Tailwind CSS
- **Components**: shadcn/ui
- **State Management**: Zustand
- **Data Fetching**: TanStack Query
- **Forms**: React Hook Form + Zod
- **HTTP Client**: Axios

### Backend
- **Language**: Java 21
- **Framework**: Spring Boot 3.x
- **Build Tool**: Maven
- **Architecture**: Modular Monolith
- **Security**: Spring Security + JWT
- **ORM**: Spring Data JPA + Hibernate
- **Validation**: Bean Validation
- **Mapping**: MapStruct
- **Migrations**: Flyway
- **Caching**: Redis
- **Object Storage**: MinIO (dev) / AWS S3 (prod)

### Infrastructure
- **Database**: PostgreSQL 16
- **Containerization**: Docker + Docker Compose
- **Reverse Proxy**: Nginx
- **CI/CD**: GitHub Actions
- **Monitoring**: (Future) Prometheus + Grafana

## Data Flow

### Authentication Flow
```
Client → Nginx → Auth Controller → Auth Service → 
User Repository → PostgreSQL
                ↓
           JWT Token
                ↓
           Redis (Token Cache)
```

### Product Catalog Flow
```
Public Client → Nginx → Product Controller → Product Service → 
Product Repository → PostgreSQL
                ↓
           Redis (Cache)
```

### Order Creation Flow
```
Client → Nginx → Order Controller → Order Service → 
Order Repository → PostgreSQL
                ↓
           Notification Service → Email Service
                ↓
           Analytics Service → Event Store
```

### Image Upload Flow
```
Client → Nginx → Storage Controller → Storage Service → 
MinIO/S3 → Image URL → PostgreSQL (Metadata)
```

## Security Architecture

### Authentication
- JWT-based stateless authentication
- Access tokens (short-lived: 15 minutes)
- Refresh tokens (long-lived: 7 days)
- Token rotation on refresh
- BCrypt password hashing

### Authorization
- Role-based access control (RBAC)
- Method-level security with @PreAuthorize
- Resource-level ownership checks
- API endpoint protection

### Security Measures
- Rate limiting (Redis-based)
- Input validation (Bean Validation)
- SQL injection prevention (JPA/Hibernate)
- XSS prevention (input sanitization)
- CSRF protection (stateless JWT)
- Secure file upload validation
- CORS configuration
- Security headers (HSTS, X-Frame-Options, etc.)

## API Design Principles

### RESTful Conventions
- Resource-based URLs
- HTTP methods for operations (GET, POST, PUT, DELETE, PATCH)
- Consistent response format
- Proper HTTP status codes
- Pagination for list endpoints
- Filtering and sorting support

### Response Format
```json
{
  "success": true,
  "data": { ... },
  "message": "Operation successful",
  "timestamp": "2024-01-01T00:00:00Z"
}
```

### Error Response Format
```json
{
  "success": false,
  "error": {
    "code": "VALIDATION_ERROR",
    "message": "Invalid input data",
    "details": [ ... ]
  },
  "timestamp": "2024-01-01T00:00:00Z"
}
```

## Database Design Principles

### Primary Keys
- UUID for all entities (distributed system friendly)
- No auto-increment integers

### Indexing Strategy
- Index on foreign keys
- Index on frequently queried fields (email, slug, sku)
- Composite indexes for common query patterns
- Index on timestamp fields for analytics

### Optimistic Locking
- Version field for entities requiring concurrency control
- @Version annotation in JPA

### Audit Fields
- created_at, updated_at on all entities
- created_by, updated_by where applicable

## Caching Strategy

### Redis Usage
- JWT token blacklist
- Session data
- Frequently accessed products
- Category trees
- Rate limiting counters
- Analytics aggregation (temporary)

### Cache Invalidation
- Time-based expiration (TTL)
- Event-based invalidation on updates
- Cache-aside pattern

## Deployment Architecture

### Development
```
Docker Compose
├── PostgreSQL
├── Redis
├── MinIO
├── Spring Boot App
└── Next.js App
```

### Production
```
Docker Swarm / Kubernetes
├── PostgreSQL (Replicated)
├── Redis Cluster
├── MinIO / AWS S3
├── Spring Boot App (Multiple instances)
├── Next.js App (Multiple instances)
└── Nginx (Load Balancer)
```

## Scalability Considerations

### Horizontal Scaling
- Stateless backend services
- Load balancer support
- Database connection pooling
- Redis clustering

### Vertical Scaling
- JVM tuning
- Database query optimization
- Index optimization
- Caching strategies

### Future Microservices Migration
- Module boundaries designed for easy extraction
- Event-driven communication ready
- API versioning from start
- Database per service ready (if needed)

## Monitoring & Observability

### Logging
- Structured logging with SLF4J
- Log levels: ERROR, WARN, INFO, DEBUG
- Request/response logging
- Error tracking

### Metrics (Future)
- Application metrics (Micrometer)
- Business metrics (orders, revenue)
- Performance metrics (response times)
- Database metrics

### Tracing (Future)
- Distributed tracing (OpenTelemetry)
- Request correlation IDs
- Performance profiling

## Development Workflow

### Code Organization
- Feature-first approach in frontend
- Module-first approach in backend
- Clear separation of concerns
- Dependency injection throughout

### Quality Assurance
- Unit tests for business logic
- Integration tests for API endpoints
- E2E tests for critical flows
- Code review process
- CI/CD pipeline

### Documentation
- API documentation (OpenAPI/Swagger)
- Architecture decision records (ADRs)
- Code comments for complex logic
- README for each module

## Next Steps

1. Set up backend multi-module Maven project structure
2. Design PostgreSQL database schema with ER diagram
3. Implement authentication module
4. Set up frontend Next.js project structure
5. Implement core business modules incrementally
