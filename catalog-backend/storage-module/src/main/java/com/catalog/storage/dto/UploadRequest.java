package com.catalog.storage.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

/**
 * DTO for file upload request
 */
@Builder
public record UploadRequest(
        @NotBlank(message = "File name is required")
        @Size(max = 255, message = "File name must not exceed 255 characters")
        String fileName,

        @NotBlank(message = "Content type is required")
        String contentType,

        @NotNull(message = "File content is required")
        byte[] content,

        @Size(max = 100, message = "Folder path must not exceed 100 characters")
        String folder
) {
}
