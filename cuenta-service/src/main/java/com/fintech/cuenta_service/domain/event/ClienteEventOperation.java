package com.fintech.cuenta_service.domain.event;

/**
 * Operacion del ciclo de vida del cliente recibida en un evento de mensajeria.
 */
public enum ClienteEventOperation {
    CREATED,
    UPDATED,
    DELETED
}
