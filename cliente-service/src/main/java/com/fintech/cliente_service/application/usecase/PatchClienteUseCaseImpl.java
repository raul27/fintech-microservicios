package com.fintech.cliente_service.application.usecase;

import com.fintech.cliente_service.application.dto.ClientePatchRequest;
import com.fintech.cliente_service.application.dto.ClienteResponse;
import com.fintech.cliente_service.application.mapper.ClienteRequestMapper;
import com.fintech.cliente_service.application.mapper.ClienteResponseMapper;
import com.fintech.cliente_service.application.port.in.PatchClienteUseCase;
import com.fintech.cliente_service.application.usecase.support.ClienteIdentificacionPolicy;
import com.fintech.cliente_service.application.usecase.support.ClienteLookup;
import com.fintech.cliente_service.domain.model.Cliente;
import com.fintech.cliente_service.domain.ports.ClienteEventPublisher;
import com.fintech.cliente_service.domain.ports.ClienteRepository;
import com.fintech.cliente_service.domain.ports.PasswordHasher;
import com.fintech.cliente_service.domain.ports.TransactionRunner;

public class PatchClienteUseCaseImpl implements PatchClienteUseCase {

    private final ClienteRepository clienteRepository;
    private final ClienteEventPublisher clienteEventPublisher;
    private final PasswordHasher passwordHasher;
    private final TransactionRunner transactionRunner;

    public PatchClienteUseCaseImpl(ClienteRepository clienteRepository,
                                   ClienteEventPublisher clienteEventPublisher,
                                   PasswordHasher passwordHasher,
                                   TransactionRunner transactionRunner) {
        this.clienteRepository = clienteRepository;
        this.clienteEventPublisher = clienteEventPublisher;
        this.passwordHasher = passwordHasher;
        this.transactionRunner = transactionRunner;
    }

    @Override
    public ClienteResponse execute(Long clienteId, ClientePatchRequest request) {
        return transactionRunner.execute(() -> {
            Cliente current = ClienteLookup.findOrThrow(clienteRepository, clienteId);
            if (request.identificacion() != null) {
                ClienteIdentificacionPolicy.ensureUnique(clienteRepository, request.identificacion(), clienteId);
            }
            String nuevoHash = request.contrasena() != null ? passwordHasher.hash(request.contrasena()) : null;
            Cliente patched = ClienteRequestMapper.toPatchedCliente(current, request, nuevoHash);
            Cliente saved = clienteRepository.save(patched);
            clienteEventPublisher.publishUpdated(saved);
            return ClienteResponseMapper.toResponse(saved);
        });
    }
}
