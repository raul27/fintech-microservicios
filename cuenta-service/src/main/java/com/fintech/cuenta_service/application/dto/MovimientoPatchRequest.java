package com.fintech.cuenta_service.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

/**
 * Datos para actualizacion parcial (PATCH) de un movimiento. Por integridad
 * contable solo se permite editar la fecha; el valor, tipo y saldo son inmutables.
 */
@Schema(description = "Campos opcionales para actualizar parcialmente un movimiento")
public record MovimientoPatchRequest(
        @Schema(description = "Nueva fecha del movimiento (ISO-8601)", example = "2026-01-20")
        LocalDate fecha
) {
}
