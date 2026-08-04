package com.catalog.storage.controller;

import com.catalog.storage.dto.UploadRequest;
import com.catalog.storage.dto.UploadResponse;
import com.catalog.storage.service.StorageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * REST controller for storage operations
 */
@Tag(name = "Storage", description = "File storage APIs")
@RestController
@RequestMapping("/api/v1/storage")
@RequiredArgsConstructor
@ConditionalOnBean(StorageService.class)
public class StorageController {

    private final StorageService storageService;

    @Operation(summary = "Upload a file")
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<UploadResponse> uploadFile(
            @Parameter(description = "File to upload") @RequestParam("file") MultipartFile file,
            @Parameter(description = "Folder path") @RequestParam(required = false) String folder) throws IOException {

        UploadRequest request = UploadRequest.builder()
                .fileName(file.getOriginalFilename())
                .contentType(file.getContentType())
                .content(file.getBytes())
                .folder(folder)
                .build();

        UploadResponse response = storageService.uploadFile(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Delete a file")
    @DeleteMapping("/{fileId}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<Void> deleteFile(
            @Parameter(description = "File ID") @PathVariable String fileId,
            @Parameter(description = "File name") @RequestParam String fileName,
            @Parameter(description = "Folder path") @RequestParam(required = false) String folder) {

        storageService.deleteFile(fileId, fileName, folder);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get file URL")
    @GetMapping("/{fileId}/url")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<String> getFileUrl(
            @Parameter(description = "File ID") @PathVariable String fileId,
            @Parameter(description = "File name") @RequestParam String fileName,
            @Parameter(description = "Folder path") @RequestParam(required = false) String folder) {

        String url = storageService.getFileUrl(fileId, fileName, folder);
        return ResponseEntity.ok(url);
    }
}
