package com.fintech.cliente_service.application.port.in;

import com.fintech.cliente_service.application.dto.ClienteRequest;
import com.fintech.cliente_service.application.dto.ClienteResponse;

/**
 * Puerto de entrada para la actualizacion de un cliente existente.
 */
public interface UpdateClienteUseCase {

    /**
     * Actualiza los datos de un cliente y publica el evento de actualizacion.
     *
     * @param clienteId identificador del cliente a actualizar
     * @param request   nuevos datos del cliente
     * @return el cliente actualizado
     * @throws com.fintech.cliente_service.domain.exception.ResourceNotFoundException
     *         si el cliente no existe
     * @throws com.fintech.cliente_service.domain.exception.DuplicateResourceException
     *         si la identificacion ya pertenece a otro cliente
     */
    ClienteResponse execute(Long clienteId, ClienteRequest request);
}
