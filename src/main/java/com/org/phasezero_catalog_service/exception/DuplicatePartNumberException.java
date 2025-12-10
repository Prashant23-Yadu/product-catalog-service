package com.org.phasezero_catalog_service.exception;

public class DuplicatePartNumberException extends RuntimeException {
    public DuplicatePartNumberException(String msg) {
        super(msg);
    }
}
