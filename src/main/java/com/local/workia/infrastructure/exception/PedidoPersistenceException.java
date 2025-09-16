package com.local.workia.infrastructure.exception;

import org.springframework.dao.DataAccessException;

public class PedidoPersistenceException extends DataAccessException {
    public PedidoPersistenceException(String message, Throwable cause) {
        super(message, cause);
    }
}
