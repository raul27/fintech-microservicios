package com.fintech.cuenta_service.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/**
 * Datos para la actualizacion completa (PUT) de un movimiento. Por integridad
 * contable el valor, tipo y saldo son inmutables, por lo que la unica propiedad
 * editable es la fecha, que aqui es obligatoria al tratarse de un reemplazo total
 * de la representacion editable del recurso.
 */
@Schema(description = "Datos para actualizar (reemplazar) un movimiento")
public record MovimientoUpdateRequest(
        @Schema(description = "Fecha del movimiento (ISO-8601)", example = "2026-01-20")
        @NotNull LocalDate fecha
) {
}
