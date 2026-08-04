package com.catalog.storage.service;

import com.catalog.storage.dto.UploadRequest;
import com.catalog.storage.dto.UploadResponse;
import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import io.minio.errors.MinioException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.time.Instant;
import java.util.UUID;

/**
 * Service for file storage operations using MinIO/S3
 */
@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnBean(MinioClient.class)
public class StorageService {

    private final MinioClient minioClient;

    @Value("${minio.bucket.name:product-catalog}")
    private String bucketName;

    @Value("${minio.endpoint.url}")
    private String minioEndpoint;

    /**
     * Upload a file
     */
    public UploadResponse uploadFile(UploadRequest request) {
        log.info("Uploading file: {}", request.fileName());

        try {
            String fileId = UUID.randomUUID().toString();
            String objectName = buildObjectName(request.folder(), fileId, request.fileName());

            PutObjectArgs putObjectArgs = PutObjectArgs.builder()
                    .bucket(bucketName)
                    .object(objectName)
                    .contentType(request.contentType())
                    .stream(new ByteArrayInputStream(request.content()), request.content().length, -1)
                    .build();

            minioClient.putObject(putObjectArgs);

            String fileUrl = buildFileUrl(objectName);

            log.info("File uploaded successfully: {}", fileUrl);

            return new UploadResponse(
                    fileId,
                    request.fileName(),
                    fileUrl,
                    (long) request.content().length,
                    request.contentType(),
                    Instant.now()
            );
        } catch (MinioException e) {
            log.error("MinIO error while uploading file: {}", request.fileName(), e);
            throw new com.catalog.storage.exception.StorageException("Failed to upload file: " + e.getMessage());
        } catch (Exception e) {
            log.error("Error while uploading file: {}", request.fileName(), e);
            throw new com.catalog.storage.exception.StorageException("Failed to upload file: " + e.getMessage());
        }
    }

    /**
     * Delete a file
     */
    public void deleteFile(String fileId, String fileName, String folder) {
        log.info("Deleting file: {}", fileName);

        try {
            String objectName = buildObjectName(folder, fileId, fileName);

            RemoveObjectArgs removeObjectArgs = RemoveObjectArgs.builder()
                    .bucket(bucketName)
                    .object(objectName)
                    .build();

            minioClient.removeObject(removeObjectArgs);

            log.info("File deleted successfully: {}", fileName);
        } catch (MinioException e) {
            log.error("MinIO error while deleting file: {}", fileName, e);
            throw new com.catalog.storage.exception.StorageException("Failed to delete file: " + e.getMessage());
        } catch (Exception e) {
            log.error("Error while deleting file: {}", fileName, e);
            throw new com.catalog.storage.exception.StorageException("Failed to delete file: " + e.getMessage());
        }
    }

    /**
     * Get file URL
     */
    public String getFileUrl(String fileId, String fileName, String folder) {
        String objectName = buildObjectName(folder, fileId, fileName);
        return buildFileUrl(objectName);
    }

    /**
     * Download file as input stream
     */
    public InputStream downloadFile(String fileId, String fileName, String folder) {
        log.info("Downloading file: {}", fileName);

        try {
            String objectName = buildObjectName(folder, fileId, fileName);

            GetObjectArgs getObjectArgs = GetObjectArgs.builder()
                    .bucket(bucketName)
                    .object(objectName)
                    .build();

            return minioClient.getObject(getObjectArgs);
        } catch (MinioException e) {
            log.error("MinIO error while downloading file: {}", fileName, e);
            throw new com.catalog.storage.exception.StorageException("Failed to download file: " + e.getMessage());
        } catch (Exception e) {
            log.error("Error while downloading file: {}", fileName, e);
            throw new com.catalog.storage.exception.StorageException("Failed to download file: " + e.getMessage());
        }
    }

    /**
     * Build object name for storage
     */
    private String buildObjectName(String folder, String fileId, String fileName) {
        if (folder != null && !folder.isEmpty()) {
            return folder + "/" + fileId + "/" + fileName;
        }
        return fileId + "/" + fileName;
    }

    /**
     * Build file URL
     */
    private String buildFileUrl(String objectName) {
        return minioEndpoint + "/" + bucketName + "/" + objectName;
    }
}
