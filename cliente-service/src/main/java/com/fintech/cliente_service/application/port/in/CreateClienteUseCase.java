package com.fintech.cliente_service.application.port.in;

import com.fintech.cliente_service.application.dto.ClienteRequest;
import com.fintech.cliente_service.application.dto.ClienteResponse;

/**
 * Puerto de entrada para la creacion de un cliente. Define el contrato que expone
 * la capa de aplicacion hacia los adaptadores de entrada (p. ej. controladores REST).
 */
public interface CreateClienteUseCase {

    /**
     * Crea un cliente, cifra su contrasena y publica el evento de creacion.
     *
     * @param request datos del cliente a crear
     * @return el cliente creado
     * @throws com.fintech.cliente_service.domain.exception.DuplicateResourceException
     *         si la identificacion ya esta registrada
     */
    ClienteResponse execute(ClienteRequest request);
}
