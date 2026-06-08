package com.fintech.cuenta_service.application.port.in;

import com.fintech.cuenta_service.application.dto.MovimientoResponse;

/**
 * Puerto de entrada para obtener un movimiento por su identificador.
 */
public interface FindMovimientoByIdUseCase {

    /**
     * Busca un movimiento por su identificador.
     *
     * @param movimientoId identificador del movimiento
     * @return el movimiento encontrado
     * @throws com.fintech.cuenta_service.domain.exception.ResourceNotFoundException
     *         si el movimiento no existe
     */
    MovimientoResponse execute(Long movimientoId);
}
