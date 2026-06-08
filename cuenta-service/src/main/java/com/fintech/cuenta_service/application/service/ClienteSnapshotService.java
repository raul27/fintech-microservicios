package com.fintech.cuenta_service.application.service;

import com.fintech.cuenta_service.application.event.ClienteEventMessage;
import com.fintech.cuenta_service.application.event.ClienteEventOperation;
import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ClienteSnapshotService {

    private final ClienteSnapshotRepository clienteSnapshotRepository;

    public ClienteSnapshotService(ClienteSnapshotRepository clienteSnapshotRepository) {
        this.clienteSnapshotRepository = clienteSnapshotRepository;
    }

    public void sync(ClienteEventMessage message) {
        if (message.operation() == ClienteEventOperation.DELETED) {
            clienteSnapshotRepository.deleteById(message.clienteId());
            return;
        }

        clienteSnapshotRepository.save(toSnapshot(message));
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
