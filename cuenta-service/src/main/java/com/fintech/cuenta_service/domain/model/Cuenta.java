package com.fintech.cuenta_service.domain.model;

import com.fintech.cuenta_service.domain.exception.DomainException;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Entidad de dominio que representa una cuenta bancaria. Es inmutable: toda
 * operacion que cambia su estado devuelve una nueva instancia. Concentra las
 * reglas de negocio de la cuenta (estado activo y disponibilidad de saldo) para
 * que no se filtren a las capas externas.
 */
public class Cuenta {

    private final Long cuentaId;
    private final String numeroCuenta;
    private final TipoCuenta tipoCuenta;
    private final BigDecimal saldoInicial;
    private final BigDecimal saldoActual;
    private final boolean estado;
    private final Long clienteId;

    public Cuenta(Long cuentaId,
                  String numeroCuenta,
                  TipoCuenta tipoCuenta,
                  BigDecimal saldoInicial,
                  BigDecimal saldoActual,
                  boolean estado,
                  Long clienteId) {
        this.cuentaId = cuentaId;
        this.numeroCuenta = require(numeroCuenta, "numeroCuenta");
        this.tipoCuenta = Objects.requireNonNull(tipoCuenta, "tipoCuenta es obligatorio");
        this.saldoInicial = Objects.requireNonNull(saldoInicial, "saldoInicial es obligatorio");
        this.saldoActual = Objects.requireNonNull(saldoActual, "saldoActual es obligatorio");
        this.estado = estado;
        this.clienteId = Objects.requireNonNull(clienteId, "clienteId es obligatorio");
    }

    /**
     * Crea una cuenta nueva sin identidad asignada. El saldo actual se inicializa
     * igual al saldo inicial.
     *
     * @return una nueva cuenta cuyo {@code cuentaId} sera {@code null} hasta persistirla
     */
    public static Cuenta nueva(String numeroCuenta,
                               TipoCuenta tipoCuenta,
                               BigDecimal saldoInicial,
                               boolean estado,
                               Long clienteId) {
        return new Cuenta(null, numeroCuenta, tipoCuenta, saldoInicial, saldoInicial, estado, clienteId);
    }

    /**
     * Devuelve una copia con los datos editables actualizados, preservando la
     * identidad y los saldos (inicial y actual) de la cuenta.
     */
    public Cuenta actualizar(String numeroCuenta, TipoCuenta tipoCuenta, boolean estado, Long clienteId) {
        return new Cuenta(cuentaId, numeroCuenta, tipoCuenta, saldoInicial, saldoActual, estado, clienteId);
    }

    /**
     * Aplica un movimiento al saldo actual. Regla de negocio: la cuenta debe estar
     * activa y el saldo resultante no puede ser negativo.
     *
     * @param valor importe a aplicar; positivo para deposito, negativo para retiro
     * @return una nueva cuenta con el saldo actualizado
     * @throws DomainException si la cuenta esta inactiva o el saldo resultante es negativo
     */
    public Cuenta aplicarMovimiento(BigDecimal valor) {
        validarCuentaActiva();
        BigDecimal nuevoSaldo = saldoActual.add(valor);
        validarSaldoDisponible(nuevoSaldo);
        return conSaldoActual(nuevoSaldo);
    }

    public Cuenta conSaldoActual(BigDecimal nuevoSaldo) {
        return new Cuenta(cuentaId, numeroCuenta, tipoCuenta, saldoInicial, nuevoSaldo, estado, clienteId);
    }

    public Long getCuentaId() {
        return cuentaId;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public TipoCuenta getTipoCuenta() {
        return tipoCuenta;
    }

    public BigDecimal getSaldoInicial() {
        return saldoInicial;
    }

    public BigDecimal getSaldoActual() {
        return saldoActual;
    }

    public boolean isEstado() {
        return estado;
    }

    public Long getClienteId() {
        return clienteId;
    }

    private void validarCuentaActiva() {
        if (!estado) {
            throw new DomainException("La cuenta se encuentra inactiva");
        }
    }

    private void validarSaldoDisponible(BigDecimal nuevoSaldo) {
        if (nuevoSaldo.signum() < 0) {
            throw new DomainException("Saldo no disponible");
        }
    }

    private String require(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " es obligatorio");
        }
        return value.trim();
    }
}
