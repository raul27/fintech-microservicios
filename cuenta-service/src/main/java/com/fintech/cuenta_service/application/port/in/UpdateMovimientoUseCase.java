package com.fintech.cuenta_service.application.port.in;

import com.fintech.cuenta_service.application.dto.MovimientoResponse;
import com.fintech.cuenta_service.application.dto.MovimientoUpdateRequest;

/**
 * Puerto de entrada para la actualizacion completa (PUT) de un movimiento. Solo
 * permite reemplazar atributos que no afecten los saldos (la fecha); el valor,
 * tipo y saldo son inmutables para preservar la integridad contable.
 */
public interface UpdateMovimientoUseCase {

    /**
     * Reemplaza la representacion editable de un movimiento existente.
     *
     * @param movimientoId identificador del movimiento a actualizar
     * @param request      datos completos del movimiento (fecha obligatoria)
     * @return el movimiento actualizado
     * @throws com.fintech.cuenta_service.domain.exception.ResourceNotFoundException
     *         si el movimiento no existe
     */
    MovimientoResponse execute(Long movimientoId, MovimientoUpdateRequest request);
}
