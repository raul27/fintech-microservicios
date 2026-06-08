package com.fintech.cliente_service.application.port.in;

import com.fintech.cliente_service.application.dto.ClienteResponse;

/**
 * Puerto de entrada para obtener un cliente por su identificador.
 */
public interface FindClienteByIdUseCase {

    /**
     * Busca un cliente por su identificador.
     *
     * @param clienteId identificador del cliente
     * @return el cliente encontrado
     * @throws com.fintech.cliente_service.domain.exception.ResourceNotFoundException
     *         si el cliente no existe
     */
    ClienteResponse execute(Long clienteId);
}
