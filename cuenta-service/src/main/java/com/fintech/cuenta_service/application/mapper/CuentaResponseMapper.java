package com.fintech.cuenta_service.application.mapper;

import com.fintech.cuenta_service.application.dto.CuentaResponse;
import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import com.fintech.cuenta_service.domain.model.Cuenta;

public final class CuentaResponseMapper {

    private CuentaResponseMapper() {
    }

    public static CuentaResponse toResponse(Cuenta cuenta, ClienteSnapshot cliente) {
        return new CuentaResponse(
                cuenta.getCuentaId(),
                cuenta.getNumeroCuenta(),
                cuenta.getTipoCuenta(),
                cuenta.getSaldoInicial(),
                cuenta.getSaldoActual(),
                cuenta.isEstado(),
                cuenta.getClienteId(),
                cliente.getNombre()
        );
    }
}
