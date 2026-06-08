package com.fintech.cliente_service.application.event;

public record ClienteEventMessage(
        ClienteEventOperation operation,
        Long clienteId,
        String nombre,
        String identificacion,
        boolean estado
) {
}
