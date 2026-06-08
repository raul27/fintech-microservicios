package com.fintech.cuenta_service.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Datos para registrar un movimiento sobre una cuenta")
public record MovimientoRequest(
        @Schema(description = "Identificador de la cuenta afectada", example = "1")
        @NotNull Long cuentaId,

        @Schema(description = "Fecha del movimiento (ISO-8601)", example = "2026-01-15")
        @NotNull LocalDate fecha,

        @Schema(description = "Valor del movimiento; positivo para deposito, negativo para retiro", example = "-575.00")
        @NotNull BigDecimal valor
) {
}
