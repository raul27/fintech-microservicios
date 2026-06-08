package com.fintech.cliente_service.application.port.in;

import com.fintech.cliente_service.application.dto.ClientePatchRequest;
import com.fintech.cliente_service.application.dto.ClienteResponse;

/**
 * Puerto de entrada para la actualizacion parcial (PATCH) de un cliente.
 */
public interface PatchClienteUseCase {

    /**
     * Aplica los cambios provistos sobre un cliente existente, conservando los
     * campos no enviados, y publica el evento de actualizacion.
     *
     * @param clienteId identificador del cliente a actualizar
     * @param request   campos a modificar (solo los no nulos)
     * @return el cliente actualizado
     * @throws com.fintech.cliente_service.domain.exception.ResourceNotFoundException
     *         si el cliente no existe
     * @throws com.fintech.cliente_service.domain.exception.DuplicateResourceException
     *         si la nueva identificacion ya pertenece a otro cliente
     */
    ClienteResponse execute(Long clienteId, ClientePatchRequest request);
}
