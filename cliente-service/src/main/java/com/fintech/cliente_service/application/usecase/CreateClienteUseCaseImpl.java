package com.fintech.cliente_service.application.usecase;

import com.fintech.cliente_service.application.dto.ClienteRequest;
import com.fintech.cliente_service.application.dto.ClienteResponse;
import com.fintech.cliente_service.application.mapper.ClienteRequestMapper;
import com.fintech.cliente_service.application.mapper.ClienteResponseMapper;
import com.fintech.cliente_service.application.port.in.CreateClienteUseCase;
import com.fintech.cliente_service.application.usecase.support.ClienteIdentificacionPolicy;
import com.fintech.cliente_service.domain.model.Cliente;
import com.fintech.cliente_service.domain.ports.ClienteEventPublisher;
import com.fintech.cliente_service.domain.ports.ClienteRepository;
import com.fintech.cliente_service.domain.ports.PasswordHasher;
import com.fintech.cliente_service.domain.ports.TransactionRunner;

public class CreateClienteUseCaseImpl implements CreateClienteUseCase {

    private final ClienteRepository clienteRepository;
    private final ClienteEventPublisher clienteEventPublisher;
    private final PasswordHasher passwordHasher;
    private final TransactionRunner transactionRunner;

    public CreateClienteUseCaseImpl(ClienteRepository clienteRepository,
                                    ClienteEventPublisher clienteEventPublisher,
                                    PasswordHasher passwordHasher,
                                    TransactionRunner transactionRunner) {
        this.clienteRepository = clienteRepository;
        this.clienteEventPublisher = clienteEventPublisher;
        this.passwordHasher = passwordHasher;
        this.transactionRunner = transactionRunner;
    }

    @Override
    public ClienteResponse execute(ClienteRequest request) {
        return transactionRunner.execute(() -> {
            ClienteIdentificacionPolicy.ensureUnique(clienteRepository, request.identificacion(), null);
            Cliente cliente = ClienteRequestMapper.toNewCliente(request, passwordHasher.hash(request.contrasena()));
            Cliente saved = clienteRepository.save(cliente);
            clienteEventPublisher.publishCreated(saved);
            return ClienteResponseMapper.toResponse(saved);
        });
    }
}
