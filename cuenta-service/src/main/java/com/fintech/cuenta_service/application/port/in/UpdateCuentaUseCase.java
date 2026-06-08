package com.fintech.cuenta_service.application.port.in;

import com.fintech.cuenta_service.application.dto.CuentaRequest;
import com.fintech.cuenta_service.application.dto.CuentaResponse;

/**
 * Puerto de entrada para la actualizacion de una cuenta existente.
 */
public interface UpdateCuentaUseCase {

    /**
     * Actualiza los datos de una cuenta sin modificar sus saldos.
     *
     * @param cuentaId identificador de la cuenta a actualizar
     * @param request  nuevos datos de la cuenta
     * @return la cuenta actualizada
     * @throws com.fintech.cuenta_service.domain.exception.ResourceNotFoundException
     *         si la cuenta no existe
     * @throws com.fintech.cuenta_service.domain.exception.DuplicateResourceException
     *         si el numero de cuenta ya pertenece a otra cuenta
     */
    CuentaResponse execute(Long cuentaId, CuentaRequest request);
}
