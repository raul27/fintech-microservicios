package com.fintech.cuenta_service.application.usecase.support;

import com.fintech.cuenta_service.domain.exception.DuplicateResourceException;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;

public final class CuentaNumeroPolicy {

    private CuentaNumeroPolicy() {
    }

    public static void ensureUnique(CuentaRepository cuentaRepository, String numeroCuenta, Long cuentaId) {
        boolean exists = cuentaId == null
                ? cuentaRepository.existsByNumeroCuenta(numeroCuenta)
                : cuentaRepository.existsByNumeroCuentaAndCuentaIdNot(numeroCuenta, cuentaId);

        if (exists) {
            throw new DuplicateResourceException("El numero de cuenta ya existe");
        }
    }
}
