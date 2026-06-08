package com.fintech.cuenta_service.application.port.in;

import com.fintech.cuenta_service.application.dto.CuentaPatchRequest;
import com.fintech.cuenta_service.application.dto.CuentaResponse;

/**
 * Puerto de entrada para la actualizacion parcial (PATCH) de una cuenta.
 */
public interface PatchCuentaUseCase {

    /**
     * Aplica los cambios provistos sobre una cuenta existente, conservando los campos
     * no enviados. No modifica los saldos.
     *
     * @param cuentaId identificador de la cuenta a actualizar
     * @param request  campos a modificar (solo los no nulos)
     * @return la cuenta actualizada
     * @throws com.fintech.cuenta_service.domain.exception.ResourceNotFoundException
     *         si la cuenta o el cliente asociado no existen
     * @throws com.fintech.cuenta_service.domain.exception.DuplicateResourceException
     *         si el nuevo numero de cuenta ya pertenece a otra cuenta
     */
    CuentaResponse execute(Long cuentaId, CuentaPatchRequest request);
}
