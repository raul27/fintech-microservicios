package com.fintech.cliente_service.domain.ports;

import com.fintech.cliente_service.domain.event.ClienteEventMessage;
import com.fintech.cliente_service.domain.event.ClienteEventOperation;
import com.fintech.cliente_service.domain.model.Cliente;

/**
 * Puerto de salida para publicar eventos de dominio del ciclo de vida del cliente.
 * Permite que otros servicios (p. ej. cuenta-service) sincronicen su informacion.
 * La implementacion concreta (RabbitMQ) reside en la capa de infraestructura.
 */
public interface ClienteEventPublisher {

    /**
     * Publica el evento de creacion de un cliente.
     *
     * @param cliente cliente recien creado
     */
    void publishCreated(Cliente cliente);

    /**
     * Publica el evento de actualizacion de un cliente.
     *
     * @param cliente cliente actualizado
     */
    void publishUpdated(Cliente cliente);

    /**
     * Publica el evento de eliminacion de un cliente.
     *
     * @param cliente cliente eliminado
     */
    void publishDeleted(Cliente cliente);

    /**
     * Construye el mensaje de evento a partir de la operacion y el cliente. Expone
     * solo los datos que otros servicios necesitan conocer.
     *
     * @param operation tipo de operacion ejecutada
     * @param cliente   cliente afectado
     * @return mensaje listo para publicar
     */
    default ClienteEventMessage toMessage(ClienteEventOperation operation, Cliente cliente) {
        return new ClienteEventMessage(
                operation,
                cliente.getClienteId(),
                cliente.getNombre(),
                cliente.getIdentificacion(),
                cliente.isEstado()
        );
    }
}
