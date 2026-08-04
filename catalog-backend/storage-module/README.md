# Storage Module

## Overview

The Storage Module provides file storage capabilities using MinIO (S3-compatible object storage). This module handles file uploads, downloads, deletions, and URL generation for product images, logos, banners, and other assets.

## Features

- **File Upload**
  - Upload files to MinIO/S3
  - Support for multiple content types
  - Folder-based organization
  - Automatic URL generation

- **File Management**
  - Delete files
  - Get file URLs
  - Download files

- **Storage Configuration**
  - MinIO client configuration
  - Bucket management
  - Access control

## Architecture

### Package Structure

```
com.catalog.storage/
├── controller/          # REST controllers
│   └── StorageController.java
├── service/            # Business logic
│   └── StorageService.java
├── config/             # Configuration
│   └── MinioConfig.java
├── dto/                # Data transfer objects
│   ├── UploadRequest.java
│   └── UploadResponse.java
├── exception/          # Custom exceptions
│   └── StorageException.java
└── README.md
```

## Configuration

### Application Properties

```properties
# MinIO Configuration
minio.endpoint.url=http://localhost:9000
minio.access.key=minioadmin
minio.secret.key=minioadmin
minio.bucket.name=product-catalog
```

### Production Configuration (AWS S3)

```properties
# AWS S3 Configuration
minio.endpoint.url=https://s3.amazonaws.com
minio.access.key=${AWS_ACCESS_KEY_ID}
minio.secret.key=${AWS_SECRET_ACCESS_KEY}
minio.bucket.name=${S3_BUCKET_NAME}
```

## API Endpoints

### Storage Endpoints (Requires SELLER or ADMIN role)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/storage/upload` | Upload a file |
| DELETE | `/api/v1/storage/{fileId}` | Delete a file |
| GET | `/api/v1/storage/{fileId}/url` | Get file URL |

## DTOs

### UploadRequest

```java
public record UploadRequest(
    String fileName,
    String contentType,
    byte[] content,
    String folder
) {}
```

### UploadResponse

```java
public record UploadResponse(
    String fileId,
    String fileName,
    String url,
    Long fileSize,
    String contentType,
    Instant uploadedAt
) {}
```

## Dependencies

### Module Dependencies

- `common` - Base exceptions

### External Dependencies

- Spring Boot Starter Web
- MinIO Java SDK
- AWS S3 SDK (for production)
- Lombok
- SpringDoc OpenAPI

## File Organization

Files are organized in the following structure:
```
bucket/
  ├── folder/          # Optional folder path
  │   └── fileId/
  │       └── fileName
```

Example:
```
product-catalog/
  ├── products/
  │   └── 123e4567-e89b-12d3-a456-426614174000/
  │       └── product-image.jpg
  ├── logos/
  │   └── 789e0123-e456-78d9-a012-345678901234/
  │       └── store-logo.png
```

## Security

### Access Control

- **SELLER**: Upload, delete, and get URLs for own files
- **ADMIN**: Full access to all storage operations

### Best Practices

1. **File Size Limits**: Configure maximum file size limits
2. **Content Type Validation**: Validate file types before upload
3. **Access Control**: Implement bucket policies for security
4. **Encryption**: Enable server-side encryption for sensitive files
5. **Backup**: Implement backup strategies for important files

## Future Enhancements

1. **Advanced Features**
   - Image resizing and optimization
   - Thumbnail generation
   - CDN integration
   - File versioning

2. **Security**
   - Presigned URLs for temporary access
   - File encryption at rest
   - Virus scanning

3. **Monitoring**
   - Storage usage tracking
   - Upload/download metrics
   - Error logging and alerting

4. **Multi-cloud Support**
   - Azure Blob Storage
   - Google Cloud Storage
   - Hybrid cloud storage

## Troubleshooting

### Common Issues

1. **Connection refused**
   - Check MinIO is running
   - Verify endpoint URL
   - Check network connectivity

2. **Access denied**
   - Verify access key and secret key
   - Check bucket permissions
   - Ensure bucket exists

3. **Upload fails**
   - Check file size limits
   - Verify content type
   - Check available storage space

4. **URL not accessible**
   - Verify bucket policy
   - Check public access settings
   - Ensure proper CORS configuration
