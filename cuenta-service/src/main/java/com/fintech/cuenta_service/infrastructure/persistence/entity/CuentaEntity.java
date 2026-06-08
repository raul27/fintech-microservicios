package com.fintech.cuenta_service.infrastructure.persistence.entity;

import com.fintech.cuenta_service.domain.model.TipoCuenta;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "cuentas")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class CuentaEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "cuenta_id") private Long cuentaId;
    @Column(name = "numero_cuenta", nullable = false, unique = true, length = 20) private String numeroCuenta;
    @Enumerated(EnumType.STRING) @Column(name = "tipo_cuenta", nullable = false, length = 20) private TipoCuenta tipoCuenta;
    @Column(name = "saldo_inicial", nullable = false, precision = 19, scale = 2) private BigDecimal saldoInicial;
    @Column(name = "saldo_actual", nullable = false, precision = 19, scale = 2) private BigDecimal saldoActual;
    @Column(nullable = false) private boolean estado;
    @Column(name = "cliente_id", nullable = false) private Long clienteId;
}
