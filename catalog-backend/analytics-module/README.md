# Analytics Module

## Overview

The Analytics Module provides reporting and analytics capabilities for sellers to track their store performance, including dashboard statistics, revenue tracking, top products, visitor metrics, and conversion rates.

## Features

- **Dashboard Statistics**
  - Total orders count
  - Total products count
  - Total revenue
  - Active products count
  - Pending orders count
  - Shipped orders count
  - Average order value

- **Revenue Analytics**
  - Revenue by date range
  - Order count by date range
  - Average order value by date range

- **Product Analytics**
  - Top products by revenue
  - Top products by quantity sold

- **Visitor Analytics** (Future)
  - Visitor count by date range
  - Page views
  - Unique visitors

- **Conversion Analytics** (Future)
  - Conversion rate calculation
  - Funnel analysis

## Architecture

### Package Structure

```
com.catalog.analytics/
├── controller/          # REST controllers
│   └── AnalyticsController.java
├── service/            # Business logic
│   └── AnalyticsService.java
├── dto/                # Data transfer objects
│   ├── DashboardStatsResponse.java
│   ├── RevenueStatsResponse.java
│   └── TopProductResponse.java
└── README.md
```

## API Endpoints

### Dashboard Endpoints (Requires SELLER or ADMIN role)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/analytics/dashboard/store/{storeId}` | Get dashboard statistics |

### Revenue Endpoints (Requires SELLER or ADMIN role)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/analytics/revenue/store/{storeId}` | Get revenue statistics for date range |

### Product Endpoints (Requires SELLER or ADMIN role)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/analytics/top-products/store/{storeId}` | Get top products by revenue |

### Visitor Endpoints (Requires SELLER or ADMIN role)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/analytics/visitors/store/{storeId}` | Get visitor count |

### Conversion Endpoints (Requires SELLER or ADMIN role)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/analytics/conversion-rate/store/{storeId}` | Get conversion rate |

## DTOs

### DashboardStatsResponse

```java
public record DashboardStatsResponse(
    UUID storeId,
    Long totalOrders,
    Long totalProducts,
    BigDecimal totalRevenue,
    Long activeProducts,
    Long pendingOrders,
    Long shippedOrders,
    BigDecimal averageOrderValue
) {}
```

### RevenueStatsResponse

```java
public record RevenueStatsResponse(
    UUID storeId,
    LocalDate date,
    BigDecimal revenue,
    Long orderCount,
    BigDecimal averageOrderValue
) {}
```

### TopProductResponse

```java
public record TopProductResponse(
    UUID productId,
    String productName,
    String productSku,
    Long totalSold,
    BigDecimal totalRevenue
) {}
```

## Dependencies

### Module Dependencies

- `common` - Base entities, DTOs, exceptions, constants
- `order-module` - Order and OrderItem repositories
- `product-module` - Product repository

### External Dependencies

- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Lombok
- SpringDoc OpenAPI

## Future Enhancements

1. **Advanced Analytics**
   - Cohort analysis
   - Customer lifetime value
   - Churn rate
   - Repeat purchase rate

2. **Real-time Analytics**
   - WebSocket-based live updates
   - Real-time dashboard
   - Live order tracking

3. **Custom Reports**
   - Custom date ranges
   - Export to CSV/PDF
   - Scheduled reports

4. **Integration**
   - Google Analytics integration
   - Facebook Pixel integration
   - Third-party analytics tools

5. **Predictive Analytics**
   - Sales forecasting
   - Inventory prediction
   - Demand planning

## Best Practices

1. **Caching** - Cache expensive analytics queries
2. **Aggregation** - Use database aggregation functions for performance
3. **Indexes** - Ensure proper indexes on date fields
4. **Pagination** - Always paginate large result sets
5. **Time Zones** - Handle time zones correctly for date-based queries
6. **Data Privacy** - Ensure customer data is anonymized in analytics

## Troubleshooting

### Common Issues

1. **Slow dashboard queries**
   - Check if indexes exist on date fields
   - Consider materialized views for complex aggregations
   - Implement caching

2. **Incorrect revenue calculations**
   - Verify order status filtering
   - Check for cancelled orders
   - Validate tax and discount calculations

3. **Missing visitor data**
   - Ensure visitor tracking is implemented
   - Check if tracking code is installed
   - Verify data collection pipeline
