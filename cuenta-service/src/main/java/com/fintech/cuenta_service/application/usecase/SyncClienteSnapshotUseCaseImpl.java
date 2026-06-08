package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.port.in.SyncClienteSnapshotUseCase;
import com.fintech.cuenta_service.domain.event.ClienteEventMessage;
import com.fintech.cuenta_service.domain.event.ClienteEventOperation;
import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.domain.ports.TransactionRunner;

public class SyncClienteSnapshotUseCaseImpl implements SyncClienteSnapshotUseCase {

    private final ClienteSnapshotRepository clienteSnapshotRepository;
    private final TransactionRunner transactionRunner;

    public SyncClienteSnapshotUseCaseImpl(ClienteSnapshotRepository clienteSnapshotRepository,
                                          TransactionRunner transactionRunner) {
        this.clienteSnapshotRepository = clienteSnapshotRepository;
        this.transactionRunner = transactionRunner;
    }

    @Override
    public void execute(ClienteEventMessage message) {
        transactionRunner.execute(() -> {
            if (message.operation() == ClienteEventOperation.DELETED) {
                clienteSnapshotRepository.deleteById(message.clienteId());
                return;
            }

            clienteSnapshotRepository.save(toSnapshot(message));
        });
    }

    private ClienteSnapshot toSnapshot(ClienteEventMessage message) {
        return new ClienteSnapshot(
                message.clienteId(),
                message.nombre(),
                message.identificacion(),
                message.estado()
        );
    }
}
