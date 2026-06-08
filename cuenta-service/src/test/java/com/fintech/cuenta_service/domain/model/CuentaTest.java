package com.fintech.cuenta_service.domain.model;

import com.fintech.cuenta_service.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CuentaTest {

    @Test
    void shouldApplyDepositAndUpdateBalance() {
        Cuenta cuenta = cuentaActiva(new BigDecimal("100.00"));

        Cuenta actualizada = cuenta.aplicarMovimiento(new BigDecimal("50.00"));

        assertEquals(new BigDecimal("150.00"), actualizada.getSaldoActual());
    }

    @Test
    void shouldRejectMovementWhenAccountIsInactive() {
        Cuenta cuenta = Cuenta.nueva("478358", TipoCuenta.AHORROS, new BigDecimal("100.00"), false, 1L);

        assertThrows(DomainException.class, () -> cuenta.aplicarMovimiento(new BigDecimal("-10.00")));
    }

    @Test
    void shouldRejectMovementWhenBalanceIsInsufficient() {
        Cuenta cuenta = cuentaActiva(new BigDecimal("100.00"));

        assertThrows(DomainException.class, () -> cuenta.aplicarMovimiento(new BigDecimal("-150.00")));
    }

    private Cuenta cuentaActiva(BigDecimal saldoInicial) {
        return Cuenta.nueva("478358", TipoCuenta.AHORROS, saldoInicial, true, 1L);
    }
}
