package com.fintech.cuenta_service.application.port.in;

import com.fintech.cuenta_service.application.dto.CuentaRequest;
import com.fintech.cuenta_service.application.dto.CuentaResponse;

/**
 * Puerto de entrada para la creacion de una cuenta.
 */
public interface CreateCuentaUseCase {

    /**
     * Crea una cuenta para un cliente existente, inicializando el saldo actual con
     * el saldo inicial indicado.
     *
     * @param request datos de la cuenta a crear
     * @return la cuenta creada
     * @throws com.fintech.cuenta_service.domain.exception.ResourceNotFoundException
     *         si el cliente asociado no existe
     * @throws com.fintech.cuenta_service.domain.exception.DuplicateResourceException
     *         si el numero de cuenta ya esta registrado
     */
    CuentaResponse execute(CuentaRequest request);
}
