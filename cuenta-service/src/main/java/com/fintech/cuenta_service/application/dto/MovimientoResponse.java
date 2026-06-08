package com.fintech.cuenta_service.application.dto;

import com.fintech.cuenta_service.domain.model.TipoMovimiento;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Representacion de un movimiento registrado")
public record MovimientoResponse(
        @Schema(description = "Identificador del movimiento", example = "1")
        Long movimientoId,

        @Schema(description = "Fecha del movimiento", example = "2026-01-15")
        LocalDate fecha,

        @Schema(description = "Tipo de movimiento deducido del signo del valor", example = "RETIRO")
        TipoMovimiento tipoMovimiento,

        @Schema(description = "Valor del movimiento", example = "-575.00")
        BigDecimal valor,

        @Schema(description = "Saldo resultante tras aplicar el movimiento", example = "1425.00")
        BigDecimal saldo,

        @Schema(description = "Identificador de la cuenta afectada", example = "1")
        Long cuentaId
) {
}
