package com.fintech.cuenta_service.application.port.in;

import com.fintech.cuenta_service.application.dto.CuentaResponse;

/**
 * Puerto de entrada para obtener una cuenta por su identificador.
 */
public interface FindCuentaByIdUseCase {

    /**
     * Busca una cuenta por su identificador.
     *
     * @param cuentaId identificador de la cuenta
     * @return la cuenta encontrada
     * @throws com.fintech.cuenta_service.domain.exception.ResourceNotFoundException
     *         si la cuenta no existe
     */
    CuentaResponse execute(Long cuentaId);
}
