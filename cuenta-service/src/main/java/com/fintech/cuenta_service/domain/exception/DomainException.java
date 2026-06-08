package com.fintech.cuenta_service.domain.exception;

/**
 * Excepcion base para violaciones de reglas de negocio del dominio (p. ej. cuenta
 * inactiva o saldo no disponible). Se traduce a HTTP 400 en la capa de interfaces.
 */
public class DomainException extends RuntimeException {
    public DomainException(String message) { super(message); }
}
