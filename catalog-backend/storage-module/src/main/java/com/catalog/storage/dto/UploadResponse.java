package com.catalog.storage.dto;

import java.time.Instant;

/**
 * DTO for file upload response
 */
public record UploadResponse(
        String fileId,
        String fileName,
        String url,
        Long fileSize,
        String contentType,
        Instant uploadedAt
) {
}
