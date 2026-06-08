package com.fintech.cuenta_service.domain.exception;

/**
 * Se lanza al intentar crear o actualizar un recurso que violaria una restriccion
 * de unicidad (p. ej. numero de cuenta duplicado). Se traduce a HTTP 409 en interfaces.
 */
public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) { super(message); }
}
