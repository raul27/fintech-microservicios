package com.fintech.cliente_service.application.usecase;

import com.fintech.cliente_service.application.dto.ClienteRequest;
import com.fintech.cliente_service.application.dto.ClienteResponse;
import com.fintech.cliente_service.application.mapper.ClienteRequestMapper;
import com.fintech.cliente_service.application.mapper.ClienteResponseMapper;
import com.fintech.cliente_service.application.port.in.UpdateClienteUseCase;
import com.fintech.cliente_service.application.usecase.support.ClienteIdentificacionPolicy;
import com.fintech.cliente_service.application.usecase.support.ClienteLookup;
import com.fintech.cliente_service.domain.model.Cliente;
import com.fintech.cliente_service.domain.ports.ClienteEventPublisher;
import com.fintech.cliente_service.domain.ports.ClienteRepository;
import com.fintech.cliente_service.domain.ports.PasswordHasher;
import com.fintech.cliente_service.domain.ports.TransactionRunner;

public class UpdateClienteUseCaseImpl implements UpdateClienteUseCase {

    private final ClienteRepository clienteRepository;
    private final ClienteEventPublisher clienteEventPublisher;
    private final PasswordHasher passwordHasher;
    private final TransactionRunner transactionRunner;

    public UpdateClienteUseCaseImpl(ClienteRepository clienteRepository,
                                    ClienteEventPublisher clienteEventPublisher,
                                    PasswordHasher passwordHasher,
                                    TransactionRunner transactionRunner) {
        this.clienteRepository = clienteRepository;
        this.clienteEventPublisher = clienteEventPublisher;
        this.passwordHasher = passwordHasher;
        this.transactionRunner = transactionRunner;
    }

    @Override
    public ClienteResponse execute(Long clienteId, ClienteRequest request) {
        return transactionRunner.execute(() -> {
            Cliente current = ClienteLookup.findOrThrow(clienteRepository, clienteId);
            ClienteIdentificacionPolicy.ensureUnique(clienteRepository, request.identificacion(), clienteId);
            Cliente updated = ClienteRequestMapper.toUpdatedCliente(
                    current,
                    request,
                    passwordHasher.hash(request.contrasena())
            );
            Cliente saved = clienteRepository.save(updated);
            clienteEventPublisher.publishUpdated(saved);
            return ClienteResponseMapper.toResponse(saved);
        });
    }
}
