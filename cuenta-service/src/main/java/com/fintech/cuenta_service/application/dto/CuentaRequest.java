package com.fintech.cuenta_service.application.dto;

import com.fintech.cuenta_service.domain.model.TipoCuenta;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Datos para crear o actualizar una cuenta")
public record CuentaRequest(
        @Schema(description = "Numero de cuenta unico", example = "478758")
        @NotBlank String numeroCuenta,

        @Schema(description = "Tipo de cuenta", example = "AHORROS")
        @NotNull TipoCuenta tipoCuenta,

        @Schema(description = "Saldo inicial, no puede ser negativo", example = "2000.00")
        @NotNull @DecimalMin(value = "0.0") BigDecimal saldoInicial,

        @Schema(description = "Estado de la cuenta (activa/inactiva)", example = "true")
        @NotNull Boolean estado,

        @Schema(description = "Identificador del cliente propietario", example = "1")
        @NotNull Long clienteId
) {
}
