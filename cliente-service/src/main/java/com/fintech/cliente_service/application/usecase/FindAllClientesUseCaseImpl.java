package com.fintech.cliente_service.application.usecase;

import com.fintech.cliente_service.application.dto.ClienteResponse;
import com.fintech.cliente_service.application.mapper.ClienteResponseMapper;
import com.fintech.cliente_service.application.port.in.FindAllClientesUseCase;
import com.fintech.cliente_service.domain.common.PageQuery;
import com.fintech.cliente_service.domain.common.PageResult;
import com.fintech.cliente_service.domain.ports.ClienteRepository;

public class FindAllClientesUseCaseImpl implements FindAllClientesUseCase {

    private final ClienteRepository clienteRepository;

    public FindAllClientesUseCaseImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public PageResult<ClienteResponse> execute(PageQuery query) {
        return clienteRepository.findAll(query).map(ClienteResponseMapper::toResponse);
    }
}
