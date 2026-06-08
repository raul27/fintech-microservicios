package com.fintech.cliente_service.application.usecase;

import com.fintech.cliente_service.application.dto.ClienteResponse;
import com.fintech.cliente_service.application.mapper.ClienteResponseMapper;
import com.fintech.cliente_service.application.port.in.FindClienteByIdUseCase;
import com.fintech.cliente_service.application.usecase.support.ClienteLookup;
import com.fintech.cliente_service.domain.ports.ClienteRepository;

public class FindClienteByIdUseCaseImpl implements FindClienteByIdUseCase {

    private final ClienteRepository clienteRepository;

    public FindClienteByIdUseCaseImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public ClienteResponse execute(Long clienteId) {
        return ClienteResponseMapper.toResponse(ClienteLookup.findOrThrow(clienteRepository, clienteId));
    }
}
