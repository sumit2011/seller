





# Backend API Routes for Postman Testing

**Base URL:** `http://localhost:8080`

## Authentication Module (`/api/v1/auth`)

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/v1/auth/register` | Register a new user | No |
| POST | `/api/v1/auth/login` | Login user | No |
| POST | `/api/v1/auth/refresh` | Refresh access token | No |
| POST | `/api/v1/auth/logout` | Logout user | Yes (X-User-Id header) |
| GET | `/api/v1/auth/me` | Get current user info | Yes (X-User-Id header) |

**Register Request:**
```json
{
  "email": "test@example.com",
  "password": "Password123",
  "role": "SELLER"
}
```

**Login Request:**
```json
{
  "email": "test@example.com",
  "password": "Password123"
}
```

## Product Module (`/api/v1/product`)

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/v1/product` | Create a new product | SELLER/ADMIN (X-Store-Id header) |
| GET | `/api/v1/product/{id}` | Get product by ID | SELLER/ADMIN |
| GET | `/api/v1/product/store/{storeId}/slug/{slug}` | Get product by store and slug | No |
| GET | `/api/v1/product/store/{storeId}` | Get products by store ID | SELLER/ADMIN |
| GET | `/api/v1/product/store/{storeId}/category/{categoryId}` | Get products by store and category | No |
| GET | `/api/v1/product/store/{storeId}/active` | Get active products by store | No |
| GET | `/api/v1/product/store/{storeId}/featured` | Get featured products by store | No |
| PUT | `/api/v1/product/{id}` | Update product | SELLER/ADMIN |
| DELETE | `/api/v1/product/{id}` | Delete product | SELLER/ADMIN |
| GET | `/api/v1/product/store/{storeId}/search` | Search products | No |
| GET | `/api/v1/product/store/{storeId}/price-range` | Get products by price range | No |
| GET | `/api/v1/product/store/{storeId}/low-stock` | Get low stock products | SELLER/ADMIN |
| GET | `/api/v1/product/store/{storeId}/count` | Get product count | SELLER/ADMIN |
| PATCH | `/api/v1/product/{id}/status` | Update product status | SELLER/ADMIN |
| PATCH | `/api/v1/product/{id}/quantity` | Update product quantity | SELLER/ADMIN |

## Category Module (`/api/v1/category`)

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/v1/category` | Create a new category | SELLER/ADMIN (X-Store-Id header) |
| GET | `/api/v1/category/{id}` | Get category by ID | SELLER/ADMIN |
| GET | `/api/v1/category/store/{storeId}/slug/{slug}` | Get category by store and slug | No |
| GET | `/api/v1/category/store/{storeId}` | Get all categories by store | No |
| GET | `/api/v1/category/store/{storeId}/active` | Get active categories by store | No |
| GET | `/api/v1/category/store/{storeId}/paginated` | Get categories paginated | SELLER/ADMIN |
| GET | `/api/v1/category/store/{storeId}/root` | Get root categories by store | No |
| GET | `/api/v1/category/parent/{parentId}/subcategories` | Get subcategories by parent | No |
| PUT | `/api/v1/category/{id}` | Update category | SELLER/ADMIN |
| DELETE | `/api/v1/category/{id}` | Delete category | SELLER/ADMIN |
| GET | `/api/v1/category/store/{storeId}/search` | Search categories | No |
| GET | `/api/v1/category/store/{storeId}/count` | Get category count | SELLER/ADMIN |
| GET | `/api/v1/category/store/{storeId}/count/active` | Get active category count | SELLER/ADMIN |

## Order Module (`/api/v1/order`)

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/v1/order` | Create a new order | No (X-Store-Id header) |
| GET | `/api/v1/order/{id}` | Get order by ID | SELLER/ADMIN |
| GET | `/api/v1/order/store/{storeId}/number/{orderNumber}` | Get order by store and number | No |
| GET | `/api/v1/order/store/{storeId}` | Get orders by store ID | SELLER/ADMIN |
| GET | `/api/v1/order/store/{storeId}/status/{status}` | Get orders by store and status | SELLER/ADMIN |
| PUT | `/api/v1/order/{id}` | Update order | SELLER/ADMIN |
| PATCH | `/api/v1/order/{id}/status` | Update order status | SELLER/ADMIN |
| DELETE | `/api/v1/order/{id}` | Delete order | ADMIN |
| GET | `/api/v1/order/store/{storeId}/search` | Search orders by customer name | SELLER/ADMIN |
| GET | `/api/v1/order/store/{storeId}/count` | Get order count | SELLER/ADMIN |
| GET | `/api/v1/order/store/{storeId}/count/status/{status}` | Get order count by status | SELLER/ADMIN |
| GET | `/api/v1/order/store/{storeId}/revenue` | Get total revenue | SELLER/ADMIN |
| GET | `/api/v1/order/store/{storeId}/revenue/status/{status}` | Get revenue by status | SELLER/ADMIN |

## Analytics Module (`/api/v1/analytics`)

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/api/v1/analytics/dashboard/store/{storeId}` | Get dashboard statistics | SELLER/ADMIN |
| GET | `/api/v1/analytics/revenue/store/{storeId}` | Get revenue statistics | SELLER/ADMIN |
| GET | `/api/v1/analytics/top-products/store/{storeId}` | Get top products by revenue | SELLER/ADMIN |
| GET | `/api/v1/analytics/visitors/store/{storeId}` | Get visitor count | SELLER/ADMIN |
| GET | `/api/v1/analytics/conversion-rate/store/{storeId}` | Get conversion rate | SELLER/ADMIN |

**Analytics Query Params:**
- `startDate`: ISO date format (e.g., 2024-01-01)
- `endDate`: ISO date format (e.g., 2024-12-31)
- `limit`: Number of results (default: 10)

## Store Module (`/api/v1/store`)

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/v1/store` | Create a new store | SELLER/ADMIN (X-Seller-Id header) |
| GET | `/api/v1/store/{id}` | Get store by ID | SELLER/ADMIN |
| GET | `/api/v1/store/seller/{sellerId}` | Get store by seller ID | SELLER/ADMIN |
| GET | `/api/v1/store/slug/{slug}` | Get store by slug (public) | No |
| GET | `/api/v1/store/me` | Get current seller's store | SELLER (X-Seller-Id header) |
| PUT | `/api/v1/store/{id}` | Update store | SELLER/ADMIN |
| DELETE | `/api/v1/store/{id}` | Delete store | ADMIN |
| GET | `/api/v1/store` | Get all stores (admin) | ADMIN |
| GET | `/api/v1/store/active` | Get active stores | No |
| GET | `/api/v1/store/public` | Get public stores | No |
| GET | `/api/v1/store/search` | Search stores by name | No |
| POST | `/api/v1/store/{id}/deactivate` | Deactivate store | ADMIN |
| POST | `/api/v1/store/{id}/activate` | Activate store | ADMIN |
| POST | `/api/v1/store/{id}/public` | Make store public | SELLER/ADMIN |
| POST | `/api/v1/store/{id}/private` | Make store private | SELLER/ADMIN |

## Seller Module (`/api/v1/seller`)

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/v1/seller` | Create a new seller | SELLER/ADMIN (X-User-Id header) |
| GET | `/api/v1/seller/{id}` | Get seller by ID | SELLER/ADMIN |
| GET | `/api/v1/seller/user/{userId}` | Get seller by user ID | SELLER/ADMIN |
| GET | `/api/v1/seller/me` | Get current seller profile | SELLER (X-User-Id header) |
| PUT | `/api/v1/seller/{id}` | Update seller | SELLER/ADMIN |
| DELETE | `/api/v1/seller/{id}` | Delete seller | ADMIN |
| GET | `/api/v1/seller` | Get all sellers (admin) | ADMIN |
| GET | `/api/v1/seller/active` | Get active sellers | No |
| GET | `/api/v1/seller/search` | Search sellers by business name | No |
| POST | `/api/v1/seller/{id}/verify` | Verify seller | ADMIN |
| POST | `/api/v1/seller/{id}/deactivate` | Deactivate seller | ADMIN |
| POST | `/api/v1/seller/{id}/activate` | Activate seller | ADMIN |

## Storage Module (`/api/v1/storage`)

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/v1/storage/upload` | Upload a file | SELLER/ADMIN (multipart/form-data) |
| DELETE | `/api/v1/storage/{fileId}` | Delete a file | SELLER/ADMIN |
| GET | `/api/v1/storage/{fileId}/url` | Get file URL | SELLER/ADMIN |

**Upload Request:** `multipart/form-data`
- `file`: The file to upload
- `folder`: Optional folder path

## Notification Module (`/api/v1/notification`)

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/v1/notification/send` | Send a notification | ADMIN |
| POST | `/api/v1/notification/queue` | Queue a notification | ADMIN |
| POST | `/api/v1/notification/order-confirmation` | Send order confirmation | SELLER/ADMIN |
| POST | `/api/v1/notification/order-status` | Send order status update | SELLER/ADMIN |
| POST | `/api/v1/notification/seller-verification` | Send seller verification | ADMIN |
| POST | `/api/v1/notification/password-reset` | Send password reset | No |
| POST | `/api/v1/notification/welcome` | Send welcome email | No |

## Common Headers

**For authenticated requests:**
- `Authorization`: `Bearer {access_token}` (from login response)
- `X-User-Id`: User UUID (for user-specific operations)
- `X-Store-Id`: Store UUID (for store-specific operations)
- `X-Seller-Id`: Seller UUID (for seller-specific operations)

**Common Query Parameters:**
- `page`: Page number (default: 0)
- `size`: Page size (default: 20)
- `sortBy`: Sort field (default: createdAt)
- `sortDirection`: Sort direction (default: DESC)

## Testing Flow

1. **Register user:** POST `/api/v1/auth/register`
2. **Login:** POST `/api/v1/auth/login` → Get access token and user ID
3. **Create seller:** POST `/api/v1/seller` (use X-User-Id header)
4. **Create store:** POST `/api/v1/store` (use X-Seller-Id header)
5. **Create category:** POST `/api/v1/category` (use X-Store-Id header)
6. **Create product:** POST `/api/v1/product` (use X-Store-Id header)
7. **Create order:** POST `/api/v1/order` (use X-Store-Id header)
8. **View analytics:** GET `/api/v1/analytics/dashboard/store/{storeId}`

The Swagger UI is also available at `http://localhost:8080/swagger-ui.html` for interactive API testing.