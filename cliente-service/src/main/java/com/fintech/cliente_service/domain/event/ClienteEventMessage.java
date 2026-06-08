package com.fintech.cliente_service.domain.event;

/**
 * Mensaje de evento de dominio publicado ante cambios en el ciclo de vida de un
 * cliente. Transporta solo los datos que otros servicios necesitan para mantener
 * su copia sincronizada.
 *
 * @param operation      tipo de operacion ocurrida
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
