package com.fintech.cuenta_service.application.port.in;

import com.fintech.cuenta_service.application.dto.MovimientoRequest;
import com.fintech.cuenta_service.application.dto.MovimientoResponse;

/**
 * Puerto de entrada para registrar un movimiento sobre una cuenta.
 */
public interface CreateMovimientoUseCase {

    /**
     * Registra un movimiento (deposito o retiro segun el signo del valor), aplica el
     * cambio sobre el saldo de la cuenta y persiste ambos de forma transaccional.
     *
     * @param request datos del movimiento a registrar
     * @return el movimiento registrado, incluyendo el saldo resultante
     * @throws com.fintech.cuenta_service.domain.exception.ResourceNotFoundException
     *         si la cuenta asociada no existe
     * @throws com.fintech.cuenta_service.domain.exception.DomainException
     *         si la cuenta esta inactiva o el saldo es insuficiente
     */
    MovimientoResponse execute(MovimientoRequest request);
}
