package com.fintech.cliente_service.application.usecase.support;

import com.fintech.cliente_service.domain.exception.ResourceNotFoundException;
import com.fintech.cliente_service.domain.model.Cliente;
import com.fintech.cliente_service.domain.ports.ClienteRepository;

public final class ClienteLookup {

    private ClienteLookup() {
    }

    public static Cliente findOrThrow(ClienteRepository clienteRepository, Long clienteId) {
        return clienteRepository.findById(clienteId)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con id " + clienteId));
    }
}
