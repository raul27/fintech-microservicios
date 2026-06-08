package com.fintech.cuenta_service.infrastructure.persistence.entity;

import com.fintech.cuenta_service.domain.model.TipoMovimiento;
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
import java.time.LocalDate;

@Entity
@Table(name = "movimientos")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class MovimientoEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "movimiento_id") private Long movimientoId;
    @Column(nullable = false) private LocalDate fecha;
    @Enumerated(EnumType.STRING) @Column(name = "tipo_movimiento", nullable = false, length = 20) private TipoMovimiento tipoMovimiento;
    @Column(nullable = false, precision = 19, scale = 2) private BigDecimal valor;
    @Column(nullable = false, precision = 19, scale = 2) private BigDecimal saldo;
    @Column(name = "cuenta_id", nullable = false) private Long cuentaId;
}
