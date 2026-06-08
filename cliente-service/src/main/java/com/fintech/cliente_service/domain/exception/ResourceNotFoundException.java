package com.fintech.cliente_service.domain.exception;

/**
 * Se lanza cuando un recurso solicitado no existe. Se traduce a HTTP 404 en interfaces.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
