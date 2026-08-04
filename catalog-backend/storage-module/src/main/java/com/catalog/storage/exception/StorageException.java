package com.catalog.storage.exception;

import com.catalog.common.exception.AuthenticationException;

/**
 * Custom exception for storage-specific errors
 */
public class StorageException extends AuthenticationException {

    public StorageException(String message) {
        super("STORAGE_ERROR", message);
    }

    public StorageException(String code, String message) {
        super(code, message);
    }
}
