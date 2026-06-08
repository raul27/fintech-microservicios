package com.fintech.cliente_service.application.usecase.support;

import com.fintech.cliente_service.domain.exception.DuplicateResourceException;
import com.fintech.cliente_service.domain.ports.ClienteRepository;

public final class ClienteIdentificacionPolicy {

    private ClienteIdentificacionPolicy() {
    }

    public static void ensureUnique(ClienteRepository clienteRepository, String identificacion, Long clienteId) {
        boolean exists = clienteId == null
                ? clienteRepository.existsByIdentificacion(identificacion)
                : clienteRepository.existsByIdentificacionAndClienteIdNot(identificacion, clienteId);

        if (exists) {
            throw new DuplicateResourceException("La identificacion ya existe");
        }
    }
}
