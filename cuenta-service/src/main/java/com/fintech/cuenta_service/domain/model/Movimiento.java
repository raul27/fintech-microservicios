package com.fintech.cuenta_service.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Entidad de dominio que representa un movimiento (deposito o retiro) sobre una
 * cuenta. Es inmutable y registra el saldo resultante en el momento de aplicarse.
 */
public class Movimiento {

    private final Long movimientoId;
    private final LocalDate fecha;
    private final TipoMovimiento tipoMovimiento;
    private final BigDecimal valor;
    private final BigDecimal saldo;
    private final Long cuentaId;

    public Movimiento(Long movimientoId,
                      LocalDate fecha,
                      TipoMovimiento tipoMovimiento,
                      BigDecimal valor,
                      BigDecimal saldo,
                      Long cuentaId) {
        this.movimientoId = movimientoId;
        this.fecha = Objects.requireNonNull(fecha, "fecha es obligatoria");
        this.tipoMovimiento = Objects.requireNonNull(tipoMovimiento, "tipoMovimiento es obligatorio");
        this.valor = Objects.requireNonNull(valor, "valor es obligatorio");
        this.saldo = Objects.requireNonNull(saldo, "saldo es obligatorio");
        this.cuentaId = Objects.requireNonNull(cuentaId, "cuentaId es obligatorio");
    }

    /**
     * Crea un movimiento a partir de la cuenta ya actualizada. El tipo se deduce del
     * signo del valor y el saldo se toma del saldo actual de la cuenta resultante.
     *
     * @param fecha             fecha del movimiento
     * @param valor             importe; positivo para deposito, negativo para retiro
     * @param cuentaActualizada cuenta con el saldo ya recalculado
     * @return un nuevo movimiento sin identidad asignada
     */
    public static Movimiento registrar(LocalDate fecha, BigDecimal valor, Cuenta cuentaActualizada) {
        return new Movimiento(
                null,
                fecha,
                TipoMovimiento.fromAmount(valor),
                valor,
                cuentaActualizada.getSaldoActual(),
                cuentaActualizada.getCuentaId()
        );
    }

    /**
     * Devuelve una copia del movimiento con una nueva fecha, preservando importe,
     * tipo y saldo. Es el unico atributo editable: cambiar el valor alteraria el
     * saldo de la cuenta y de los movimientos posteriores, rompiendo la integridad
     * contable.
     *
     * @param nuevaFecha nueva fecha del movimiento
     * @return un nuevo movimiento con la fecha actualizada
     */
    public Movimiento conFecha(LocalDate nuevaFecha) {
        return new Movimiento(movimientoId, nuevaFecha, tipoMovimiento, valor, saldo, cuentaId);
    }

    public Long getMovimientoId() {
        return movimientoId;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public TipoMovimiento getTipoMovimiento() {
        return tipoMovimiento;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public Long getCuentaId() {
        return cuentaId;
    }
}
