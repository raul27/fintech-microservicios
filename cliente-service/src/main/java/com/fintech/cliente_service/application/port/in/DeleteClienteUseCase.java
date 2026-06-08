package com.fintech.cliente_service.application.port.in;

/**
 * Puerto de entrada para la eliminacion de un cliente.
 */
public interface DeleteClienteUseCase {

    /**
     * Elimina un cliente y publica el evento de eliminacion.
     *
     * @param clienteId identificador del cliente a eliminar
     * @throws com.fintech.cliente_service.domain.exception.ResourceNotFoundException
     *         si el cliente no existe
     */
    void execute(Long clienteId);
}
