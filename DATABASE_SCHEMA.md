# PostgreSQL Database Schema

## Entity Relationship Diagram

```
┌─────────────┐         ┌─────────────┐
│    users    │         │   stores    │
├─────────────┤         ├─────────────┤
│ id (PK)     │◄────────│ id (PK)     │
│ email       │         │ owner_id(FK)│
│ password    │         │ name        │
│ role        │         │ slug        │
│ created_at  │         │ logo        │
│ updated_at  │         │ banner      │
└─────────────┘         │ description │
                        │ phone       │
                        │ address     │
                        │ created_at  │
                        └─────────────┘
                               │
                               │ 1
                               │
                               │ N
                               │
┌─────────────┐         ┌─────────────┐         ┌─────────────┐
│ categories  │         │  products   │         │product_imgs │
├─────────────┤         ├─────────────┤         ├─────────────┤
│ id (PK)     │◄────────│ id (PK)     │◄────────│ id (PK)     │
│ store_id(FK)│         │ store_id(FK)│         │ product_id  │
│ name        │         │ category_id │         │ image_url   │
│ created_at  │         │ name        │         │ display_ord │
└─────────────┘         │ description │         └─────────────┘
                        │ price       │
                        │ discount_pr │
                        │ stock       │
                        │ sku         │
                        │ status      │
                        │ created_at  │
                        │ updated_at  │
                        └─────────────┘
                               │
                               │ 1
                               │
                               │ N
                               │
                    ┌──────────▼──────────┐
                    │      orders        │
                    ├────────────────────┤
                    │ id (PK)            │
                    │ store_id(FK)       │
                    │ customer_id(FK)    │
                    │ status             │
                    │ total_amount       │
                    │ created_at         │
                    └────────────────────┘
                               │
                               │ 1
                               │
                               │ N
                               │
                    ┌──────────▼──────────┐
                    │    order_items      │
                    ├────────────────────┤
                    │ id (PK)            │
                    │ order_id(FK)       │
                    │ product_id(FK)     │
                    │ quantity           │
                    │ price              │
                    └────────────────────┘

┌─────────────┐         ┌─────────────┐
│  customers  │         │store_visits │
├─────────────┤         ├─────────────┤
│ id (PK)     │         │ id (PK)     │
│ name        │         │ store_id(FK)│
│ phone       │         │ visitor_ip  │
│ address     │         │ created_at  │
└─────────────┘         └─────────────┘

┌─────────────┐
│product_views│
├─────────────┤
│ id (PK)     │
│ product_id  │
│ created_at  │
└─────────────┘
```

## Table Definitions

### users

Stores authentication and user information.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | UUID | PRIMARY KEY | User identifier |
| email | VARCHAR(255) | UNIQUE, NOT NULL, INDEX | User email address |
| password | VARCHAR(255) | NOT NULL | BCrypt hashed password |
| role | VARCHAR(50) | NOT NULL | User role (SELLER, ADMIN) |
| created_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Account creation timestamp |
| updated_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Last update timestamp |

**Indexes:**
- `idx_users_email` on `email`

### stores

Stores seller store information.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | UUID | PRIMARY KEY | Store identifier |
| owner_id | UUID | NOT NULL, FOREIGN KEY → users.id | Store owner |
| name | VARCHAR(255) | NOT NULL | Store name |
| slug | VARCHAR(255) | UNIQUE, NOT NULL, INDEX | URL-friendly slug |
| logo | VARCHAR(500) | | Store logo URL |
| banner | VARCHAR(500) | | Store banner URL |
| description | TEXT | | Store description |
| phone | VARCHAR(20) | | Contact phone |
| address | TEXT | | Store address |
| created_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Creation timestamp |
| updated_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Last update timestamp |

**Indexes:**
- `idx_stores_slug` on `slug`
- `idx_stores_owner_id` on `owner_id`

**Foreign Keys:**
- `fk_stores_owner_id` → `users(id)`

### categories

Stores product categories per store.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | UUID | PRIMARY KEY | Category identifier |
| store_id | UUID | NOT NULL, FOREIGN KEY → stores.id, INDEX | Store identifier |
| name | VARCHAR(255) | NOT NULL | Category name |
| created_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Creation timestamp |
| updated_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Last update timestamp |

**Indexes:**
- `idx_categories_store_id` on `store_id`

**Foreign Keys:**
- `fk_categories_store_id` → `stores(id)`

### products

Stores product information.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | UUID | PRIMARY KEY | Product identifier |
| store_id | UUID | NOT NULL, FOREIGN KEY → stores.id, INDEX | Store identifier |
| category_id | UUID | FOREIGN KEY → categories.id, INDEX | Category identifier |
| name | VARCHAR(255) | NOT NULL | Product name |
| description | TEXT | | Product description |
| price | DECIMAL(10,2) | NOT NULL | Product price |
| discount_price | DECIMAL(10,2) | | Discounted price |
| stock | INTEGER | NOT NULL, DEFAULT 0 | Available stock |
| sku | VARCHAR(100) | UNIQUE, NOT NULL, INDEX | Stock keeping unit |
| status | VARCHAR(50) | NOT NULL, DEFAULT 'ACTIVE' | Product status |
| created_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Creation timestamp |
| updated_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Last update timestamp |
| version | INTEGER | NOT NULL, DEFAULT 0 | Optimistic locking version |

**Indexes:**
- `idx_products_store_id` on `store_id`
- `idx_products_category_id` on `category_id`
- `idx_products_sku` on `sku`
- `idx_products_status` on `status`

**Foreign Keys:**
- `fk_products_store_id` → `stores(id)`
- `fk_products_category_id` → `categories(id)`

### product_images

Stores product image URLs.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | UUID | PRIMARY KEY | Image identifier |
| product_id | UUID | NOT NULL, FOREIGN KEY → products.id, INDEX | Product identifier |
| image_url | VARCHAR(500) | NOT NULL | Image URL |
| display_order | INTEGER | NOT NULL, DEFAULT 0 | Display order |
| created_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Creation timestamp |

**Indexes:**
- `idx_product_images_product_id` on `product_id`

**Foreign Keys:**
- `fk_product_images_product_id` → `products(id)`

### customers

Stores customer information for orders.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | UUID | PRIMARY KEY | Customer identifier |
| name | VARCHAR(255) | NOT NULL | Customer name |
| phone | VARCHAR(20) | NOT NULL | Customer phone |
| address | TEXT | | Customer address |
| created_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Creation timestamp |

### orders

Stores order information.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | UUID | PRIMARY KEY | Order identifier |
| store_id | UUID | NOT NULL, FOREIGN KEY → stores.id, INDEX | Store identifier |
| customer_id | UUID | NOT NULL, FOREIGN KEY → customers.id, INDEX | Customer identifier |
| status | VARCHAR(50) | NOT NULL, DEFAULT 'NEW' | Order status |
| total_amount | DECIMAL(10,2) | NOT NULL | Order total |
| notes | TEXT | | Customer notes |
| created_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Creation timestamp |
| updated_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Last update timestamp |

**Indexes:**
- `idx_orders_store_id` on `store_id`
- `idx_orders_customer_id` on `customer_id`
- `idx_orders_status` on `status`
- `idx_orders_created_at` on `created_at`

**Foreign Keys:**
- `fk_orders_store_id` → `stores(id)`
- `fk_orders_customer_id` → `customers(id)`

### order_items

Stores items in an order.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | UUID | PRIMARY KEY | Order item identifier |
| order_id | UUID | NOT NULL, FOREIGN KEY → orders.id, INDEX | Order identifier |
| product_id | UUID | NOT NULL, FOREIGN KEY → products.id, INDEX | Product identifier |
| quantity | INTEGER | NOT NULL | Item quantity |
| price | DECIMAL(10,2) | NOT NULL | Price at time of order |

**Indexes:**
- `idx_order_items_order_id` on `order_id`
- `idx_order_items_product_id` on `product_id`

**Foreign Keys:**
- `fk_order_items_order_id` → `orders(id)`
- `fk_order_items_product_id` → `products(id)`

### store_visits

Tracks store visits for analytics.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | UUID | PRIMARY KEY | Visit identifier |
| store_id | UUID | NOT NULL, FOREIGN KEY → stores.id, INDEX | Store identifier |
| visitor_ip | VARCHAR(45) | NOT NULL | Visitor IP address |
| created_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | Visit timestamp |

**Indexes:**
- `idx_store_visits_store_id` on `store_id`
- `idx_store_visits_created_at` on `created_at`

**Foreign Keys:**
- `fk_store_visits_store_id` → `stores(id)`

### product_views

Tracks product views for analytics.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | UUID | PRIMARY KEY | View identifier |
| product_id | UUID | NOT NULL, FOREIGN KEY → products.id, INDEX | Product identifier |
| created_at | TIMESTAMP | NOT NULL, DEFAULT NOW() | View timestamp |

**Indexes:**
- `idx_product_views_product_id` on `product_id`
- `idx_product_views_created_at` on `created_at`

**Foreign Keys:**
- `fk_product_views_product_id` → `products(id)`

## Relationships Summary

| Table | References | Relationship |
|-------|-----------|-------------|
| stores | users | Many-to-One (one user can have multiple stores) |
| categories | stores | Many-to-One (one store has many categories) |
| products | stores | Many-to-One (one store has many products) |
| products | categories | Many-to-One (one category has many products) |
| product_images | products | Many-to-One (one product has many images) |
| orders | stores | Many-to-One (one store has many orders) |
| orders | customers | Many-to-One (one customer can have multiple orders) |
| order_items | orders | Many-to-One (one order has many items) |
| order_items | products | Many-to-One (one product can be in many orders) |
| store_visits | stores | Many-to-One (one store has many visits) |
| product_views | products | Many-to-One (one product has many views) |

## Database Constraints

### Primary Keys
- All tables use UUID as primary keys for distributed system compatibility

### Foreign Keys
- All foreign keys are indexed for performance
- ON DELETE RESTRICT to prevent accidental data loss
- ON UPDATE CASCADE for UUID updates (rare but safe)

### Unique Constraints
- `users.email` - Each email can only be registered once
- `stores.slug` - Each slug must be unique across all stores
- `products.sku` - Each SKU must be unique within a store

### Not Null Constraints
- All critical fields have NOT NULL constraints
- Timestamps default to NOW() for automatic tracking

### Check Constraints (Future)
- `products.price` must be >= 0
- `products.stock` must be >= 0
- `orders.total_amount` must be >= 0

## Performance Considerations

### Indexing Strategy
- Index all foreign keys for JOIN performance
- Index frequently queried fields (email, slug, sku)
- Index timestamp fields for analytics queries
- Composite indexes for common query patterns

### Partitioning (Future)
- Consider partitioning `store_visits` and `product_views` by date for analytics queries
- Consider partitioning `orders` by date for historical data management

### Caching Strategy
- Cache frequently accessed products in Redis
- Cache category trees in Redis
- Cache store information in Redis
- Use cache-aside pattern with TTL

## Data Integrity

### Optimistic Locking
- `products.version` for concurrent updates
- Prevents lost updates in inventory management

### Audit Fields
- `created_at` and `updated_at` on all tables
- Track when records are created and modified

### Cascade Rules
- RESTRICT on delete for most relationships
- Prevents accidental deletion of referenced data
- Application-level soft delete where appropriate

## Migration Strategy

Use Flyway for version-controlled database migrations:
- Versioned SQL scripts in `src/main/resources/db/migration`
- Naming convention: `V{version}__{description}.sql`
- Repeatable migrations for reference data: `R__{description}.sql`

## Security Considerations

### Password Storage
- BCrypt hashing with appropriate work factor
- Never store plain text passwords

### Sensitive Data
- Consider encryption for customer phone/address
- Use TLS for database connections in production

### Row-Level Security (Future)
- Implement RLS policies for multi-tenant isolation
- Ensure sellers can only access their own data
