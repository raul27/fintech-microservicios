package com.fintech.cuenta_service.application.port.in;

import com.fintech.cuenta_service.application.dto.MovimientoPatchRequest;
import com.fintech.cuenta_service.application.dto.MovimientoResponse;

/**
 * Puerto de entrada para la actualizacion parcial (PATCH) de un movimiento. Solo
 * permite modificar atributos que no afecten los saldos (la fecha).
 */
public interface PatchMovimientoUseCase {

    /**
     * Aplica los cambios provistos sobre un movimiento existente. Si la fecha es
     * nula, el movimiento no cambia.
     *
     * @param movimientoId identificador del movimiento a actualizar
     * @param request      campos a modificar (solo los no nulos)
     * @return el movimiento actualizado
     * @throws com.fintech.cuenta_service.domain.exception.ResourceNotFoundException
     *         si el movimiento no existe
     */
    MovimientoResponse execute(Long movimientoId, MovimientoPatchRequest request);
}
