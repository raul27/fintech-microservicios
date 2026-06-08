package com.fintech.cliente_service.infrastructure.messaging;

import com.fintech.cliente_service.domain.event.ClienteEventOperation;
import com.fintech.cliente_service.config.RabbitMqConfig;
import com.fintech.cliente_service.domain.model.Cliente;
import com.fintech.cliente_service.domain.ports.ClienteEventPublisher;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class RabbitClienteEventPublisher implements ClienteEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public RabbitClienteEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void publishCreated(Cliente cliente) {
        publish(ClienteEventOperation.CREATED, cliente);
    }

    @Override
    public void publishUpdated(Cliente cliente) {
        publish(ClienteEventOperation.UPDATED, cliente);
    }

    @Override
    public void publishDeleted(Cliente cliente) {
        publish(ClienteEventOperation.DELETED, cliente);
    }

    private void publish(ClienteEventOperation operation, Cliente cliente) {
        rabbitTemplate.convertAndSend(
                RabbitMqConfig.CLIENT_EXCHANGE,
                RabbitMqConfig.CLIENT_ROUTING_KEY,
                toMessage(operation, cliente)
        );
    }
}
