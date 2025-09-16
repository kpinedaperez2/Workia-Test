package com.local.workia.infrastructure.exception;

public class BusinessException extends RuntimeException {
    public BusinessException(String message) { super(message); }
}