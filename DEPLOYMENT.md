# Deployment Guide

## Overview

This document provides instructions for deploying the Product Catalogue SaaS Platform using Docker and Docker Compose.

## Prerequisites

- Docker 20.10+
- Docker Compose 2.0+
- At least 4GB RAM available
- At least 10GB disk space available

## Quick Start

### Development Environment

1. Clone the repository:
```bash
git clone <repository-url>
cd seller
```

2. Start development services (PostgreSQL, Redis, MinIO):
```bash
docker-compose -f docker-compose.dev.yml up -d
```

3. Run backend application:
```bash
cd catalog-backend
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

4. Run frontend application:
```bash
cd apps/web
npm install
npm run dev
```

### Production Environment

1. Build and start all services:
```bash
docker-compose up -d
```

2. Access the application:
- Frontend: http://localhost
- Backend API: http://localhost/api
- MinIO Console: http://localhost:9001

## Docker Compose Services

### PostgreSQL
- **Port**: 5432
- **Database**: product_catalog
- **User**: catalog_user
- **Password**: catalog_password
- **Volume**: postgres_data

### Redis
- **Port**: 6379
- **Volume**: redis_data

### MinIO
- **API Port**: 9000
- **Console Port**: 9001
- **Access Key**: minioadmin
- **Secret Key**: minioadmin
- **Volume**: minio_data

### Backend
- **Port**: 8080
- **Health Check**: http://localhost:8080/actuator/health
- **Profile**: docker

### Frontend
- **Port**: 3000
- **Environment**: production

### Nginx
- **HTTP Port**: 80
- **HTTPS Port**: 443
- **Configuration**: nginx/nginx.conf

## Environment Variables

### Backend Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| SPRING_DATASOURCE_URL | PostgreSQL JDBC URL | jdbc:postgresql://postgres:5432/product_catalog |
| SPRING_DATASOURCE_USERNAME | Database username | catalog_user |
| SPRING_DATASOURCE_PASSWORD | Database password | catalog_password |
| SPRING_REDIS_HOST | Redis host | redis |
| SPRING_REDIS_PORT | Redis port | 6379 |
| MINIO_ENDPOINT_URL | MinIO endpoint | http://minio:9000 |
| MINIO_ACCESS_KEY | MinIO access key | minioadmin |
| MINIO_SECRET_KEY | MinIO secret key | minioadmin |
| MINIO_BUCKET_NAME | MinIO bucket name | product-catalog |
| JWT_SECRET | JWT secret key | (must be set in production) |
| JWT_EXPIRATION | JWT expiration (ms) | 900000 |
| JWT_REFRESH_EXPIRATION | JWT refresh expiration (ms) | 604800000 |

### Frontend Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| NEXT_PUBLIC_API_URL | Backend API URL | http://localhost:8080 |

## Useful Commands

### Docker Compose

```bash
# Start all services
docker-compose up -d

# Stop all services
docker-compose down

# Stop and remove volumes
docker-compose down -v

# View logs
docker-compose logs -f

# View logs for specific service
docker-compose logs -f backend

# Restart a service
docker-compose restart backend

# Rebuild and start
docker-compose up -d --build
```

### Docker

```bash
# Build backend image
docker build -t product-catalog-backend ./catalog-backend

# Build frontend image
docker build -t product-catalog-frontend ./apps/web

# Run backend container
docker run -p 8080:8080 product-catalog-backend

# Run frontend container
docker run -p 3000:3000 product-catalog-frontend
```

## Production Deployment

### Security Considerations

1. **Change Default Passwords**
   - PostgreSQL password
   - Redis password (if configured)
   - MinIO access keys
   - JWT secret key

2. **Enable SSL/TLS**
   - Configure HTTPS in nginx
   - Use SSL for database connections
   - Use SSL for Redis connections

3. **Network Security**
   - Use private networks
   - Configure firewall rules
   - Limit exposed ports

4. **Secrets Management**
   - Use Docker secrets or environment files
   - Never commit secrets to version control
   - Use vault services for production

### Scaling

#### Horizontal Scaling

```bash
# Scale backend to 3 instances
docker-compose up -d --scale backend=3
```

#### Load Balancing

Nginx is configured to load balance across multiple backend instances. Update the nginx configuration to add more upstream servers.

### Monitoring

Enable monitoring by:
1. Exposing metrics endpoints
2. Integrating with Prometheus
3. Setting up Grafana dashboards
4. Configuring log aggregation (ELK stack)

### Backup Strategies

1. **Database Backups**
   - Regular PostgreSQL dumps
   - Volume snapshots
   - Point-in-time recovery

2. **File Storage Backups**
   - MinIO bucket replication
   - S3 versioning
   - Cross-region replication

## Troubleshooting

### Common Issues

1. **Container won't start**
   - Check logs: `docker-compose logs <service>`
   - Verify port availability
   - Check resource limits

2. **Database connection failed**
   - Verify PostgreSQL is healthy
   - Check connection string
   - Ensure network connectivity

3. **Redis connection failed**
   - Verify Redis is running
   - Check Redis configuration
   - Ensure network connectivity

4. **MinIO connection failed**
   - Verify MinIO is running
   - Check access keys
   - Ensure bucket exists

### Health Checks

Check service health:
```bash
# Backend health
curl http://localhost:8080/actuator/health

# PostgreSQL health
docker exec product-catalog-postgres pg_isready -U catalog_user

# Redis health
docker exec product-catalog-redis redis-cli ping

# MinIO health
curl http://localhost:9000/minio/health/live
```

## CI/CD Integration

See `.github/workflows/` for GitHub Actions workflows for automated deployment.

## Maintenance

### Updates

1. Update images:
```bash
docker-compose pull
docker-compose up -d
```

2. Rebuild custom images:
```bash
docker-compose build
docker-compose up -d
```

### Cleanup

Remove unused resources:
```bash
docker system prune -a
```

## Support

For deployment issues, refer to:
- Docker documentation: https://docs.docker.com
- Docker Compose documentation: https://docs.docker.com/compose
- Application README files in each module
