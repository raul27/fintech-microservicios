package com.fintech.cuenta_service.application.dto;

import com.fintech.cuenta_service.domain.model.TipoCuenta;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Linea del reporte de estado de cuenta")
public record ReporteEstadoCuentaResponse(
        @Schema(description = "Fecha del movimiento", example = "2026-01-15")
        LocalDate fecha,

        @Schema(description = "Nombre del cliente", example = "Jose Lema")
        String cliente,

        @Schema(description = "Numero de cuenta", example = "478758")
        String numeroCuenta,

        @Schema(description = "Tipo de cuenta", example = "AHORROS")
        TipoCuenta tipo,

        @Schema(description = "Saldo inicial de la cuenta", example = "2000.00")
        BigDecimal saldoInicial,

        @Schema(description = "Estado de la cuenta", example = "true")
        boolean estado,

        @Schema(description = "Valor del movimiento", example = "-575.00")
        BigDecimal movimiento,

        @Schema(description = "Saldo disponible tras el movimiento", example = "1425.00")
        BigDecimal saldoDisponible
) {
}
