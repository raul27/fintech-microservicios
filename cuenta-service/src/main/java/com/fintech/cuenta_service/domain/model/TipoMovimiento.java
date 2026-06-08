package com.fintech.cuenta_service.domain.model;

import java.math.BigDecimal;

/**
 * Tipo de movimiento sobre una cuenta. Se determina a partir del signo del importe.
 */
public enum TipoMovimiento {
    DEPOSITO,
    RETIRO;

    /**
     * Deduce el tipo de movimiento segun el signo del importe.
     *
     * @param amount importe del movimiento
     * @return {@link #DEPOSITO} si el importe es positivo o cero, {@link #RETIRO} si es negativo
     */
    public static TipoMovimiento fromAmount(BigDecimal amount) {
        return amount.signum() >= 0 ? DEPOSITO : RETIRO;
    }
}
