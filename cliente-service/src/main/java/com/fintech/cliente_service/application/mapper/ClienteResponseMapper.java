package com.fintech.cliente_service.application.mapper;

import com.fintech.cliente_service.application.dto.ClienteResponse;
import com.fintech.cliente_service.domain.model.Cliente;

public final class ClienteResponseMapper {

    private ClienteResponseMapper() {
    }

    public static ClienteResponse toResponse(Cliente cliente) {
        return new ClienteResponse(
                cliente.getClienteId(),
                cliente.getNombre(),
                cliente.getGenero(),
                cliente.getEdad(),
                cliente.getIdentificacion(),
                cliente.getDireccion(),
                cliente.getTelefono(),
                cliente.isEstado()
        );
    }
}
