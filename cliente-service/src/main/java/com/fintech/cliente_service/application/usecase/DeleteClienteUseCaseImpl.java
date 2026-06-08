package com.fintech.cliente_service.application.usecase;

import com.fintech.cliente_service.application.port.in.DeleteClienteUseCase;
import com.fintech.cliente_service.application.usecase.support.ClienteLookup;
import com.fintech.cliente_service.domain.model.Cliente;
import com.fintech.cliente_service.domain.ports.ClienteEventPublisher;
import com.fintech.cliente_service.domain.ports.ClienteRepository;
import com.fintech.cliente_service.domain.ports.TransactionRunner;

public class DeleteClienteUseCaseImpl implements DeleteClienteUseCase {

    private final ClienteRepository clienteRepository;
    private final ClienteEventPublisher clienteEventPublisher;
    private final TransactionRunner transactionRunner;

    public DeleteClienteUseCaseImpl(ClienteRepository clienteRepository,
                                    ClienteEventPublisher clienteEventPublisher,
                                    TransactionRunner transactionRunner) {
        this.clienteRepository = clienteRepository;
        this.clienteEventPublisher = clienteEventPublisher;
        this.transactionRunner = transactionRunner;
    }

    @Override
    public void execute(Long clienteId) {
        transactionRunner.execute(() -> {
            Cliente cliente = ClienteLookup.findOrThrow(clienteRepository, clienteId);
            clienteRepository.deleteById(clienteId);
            clienteEventPublisher.publishDeleted(cliente);
        });
    }
}
