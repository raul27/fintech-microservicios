package com.fintech.cuenta_service.infrastructure.messaging;

import com.fintech.cuenta_service.application.port.in.SyncClienteSnapshotUseCase;
import com.fintech.cuenta_service.config.RabbitMqConfig;
import com.fintech.cuenta_service.domain.event.ClienteEventMessage;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ClienteEventListener {

    private final SyncClienteSnapshotUseCase syncClienteSnapshotUseCase;

    public ClienteEventListener(SyncClienteSnapshotUseCase syncClienteSnapshotUseCase) {
        this.syncClienteSnapshotUseCase = syncClienteSnapshotUseCase;
    }

    @RabbitListener(queues = RabbitMqConfig.CLIENT_QUEUE)
    public void onClientEvent(ClienteEventMessage message) {
        syncClienteSnapshotUseCase.execute(message);
    }
}
