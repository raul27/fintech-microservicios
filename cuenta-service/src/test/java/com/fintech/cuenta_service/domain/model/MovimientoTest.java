package com.fintech.cuenta_service.domain.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class MovimientoTest {

    private Cuenta cuentaConSaldo(BigDecimal saldoActual) {
        return new Cuenta(1L, "478758", TipoCuenta.AHORROS,
                new BigDecimal("2000.00"), saldoActual, true, 1L);
    }

    @Test
    void shouldRegisterDepositWithPositiveValueAndResultingBalance() {
        Cuenta cuenta = cuentaConSaldo(new BigDecimal("1500.00"));

        Movimiento movimiento = Movimiento.registrar(LocalDate.parse("2026-01-15"), new BigDecimal("500.00"), cuenta);

        assertNull(movimiento.getMovimientoId());
        assertEquals(TipoMovimiento.DEPOSITO, movimiento.getTipoMovimiento());
        assertEquals(new BigDecimal("500.00"), movimiento.getValor());
        assertEquals(new BigDecimal("1500.00"), movimiento.getSaldo());
        assertEquals(1L, movimiento.getCuentaId());
    }

    @Test
    void shouldRegisterWithdrawalWithNegativeValue() {
        Cuenta cuenta = cuentaConSaldo(new BigDecimal("425.00"));

        Movimiento movimiento = Movimiento.registrar(LocalDate.parse("2026-01-15"), new BigDecimal("-575.00"), cuenta);

        assertEquals(TipoMovimiento.RETIRO, movimiento.getTipoMovimiento());
        assertEquals(new BigDecimal("425.00"), movimiento.getSaldo());
    }

    @Test
    void shouldChangeOnlyFechaPreservingTheRest() {
        Movimiento original = new Movimiento(7L, LocalDate.parse("2026-01-15"),
                TipoMovimiento.RETIRO, new BigDecimal("-575.00"), new BigDecimal("1425.00"), 1L);

        Movimiento actualizado = original.conFecha(LocalDate.parse("2026-02-01"));

        assertEquals(LocalDate.parse("2026-02-01"), actualizado.getFecha());
        assertEquals(original.getMovimientoId(), actualizado.getMovimientoId());
        assertEquals(original.getValor(), actualizado.getValor());
        assertEquals(original.getTipoMovimiento(), actualizado.getTipoMovimiento());
        assertEquals(original.getSaldo(), actualizado.getSaldo());
    }

    @Test
    void tipoMovimientoShouldTreatZeroAsDeposito() {
        assertEquals(TipoMovimiento.DEPOSITO, TipoMovimiento.fromAmount(BigDecimal.ZERO));
        assertEquals(TipoMovimiento.DEPOSITO, TipoMovimiento.fromAmount(new BigDecimal("0.01")));
        assertEquals(TipoMovimiento.RETIRO, TipoMovimiento.fromAmount(new BigDecimal("-0.01")));
    }
}
