package com.fintech.cuenta_service.application.mapper;

import com.fintech.cuenta_service.application.dto.MovimientoResponse;
import com.fintech.cuenta_service.domain.model.Movimiento;

public final class MovimientoResponseMapper {

    private MovimientoResponseMapper() {
    }

    public static MovimientoResponse toResponse(Movimiento movimiento) {
        return new MovimientoResponse(
                movimiento.getMovimientoId(),
                movimiento.getFecha(),
                movimiento.getTipoMovimiento(),
                movimiento.getValor(),
                movimiento.getSaldo(),
                movimiento.getCuentaId()
        );
    }
}
