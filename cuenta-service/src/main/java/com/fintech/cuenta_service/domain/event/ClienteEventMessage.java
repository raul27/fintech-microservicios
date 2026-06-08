package com.fintech.cuenta_service.domain.event;

/**
 * Mensaje de evento de cliente recibido desde el cliente-service. Es la
 * representacion local del contrato de mensajeria y alimenta la sincronizacion
 * del snapshot de cliente.
 *
 * @param operation      tipo de operacion ocurrida en el origen
 * @param clienteId      identificador del cliente
 * @param nombre         nombre del cliente
 * @param identificacion identificacion del cliente
 * @param estado         estado del cliente (activo/inactivo)
 */
public record ClienteEventMessage(
        ClienteEventOperation operation,
        Long clienteId,
        String nombre,
        String identificacion,
        boolean estado
) {
}
