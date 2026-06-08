package com.fintech.cliente_service.domain.exception;

/**
 * Excepcion base para violaciones de reglas de negocio del dominio. Se traduce a
 * una respuesta HTTP 400 en la capa de interfaces.
 */
public class DomainException extends RuntimeException {

    public DomainException(String message) {
        super(message);
    }
}
