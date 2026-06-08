package com.fintech.cuenta_service.application.dto;

import com.fintech.cuenta_service.domain.model.TipoCuenta;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Representacion de una cuenta")
public record CuentaResponse(
        @Schema(description = "Identificador de la cuenta", example = "1")
        Long cuentaId,

        @Schema(description = "Numero de cuenta unico", example = "478758")
        String numeroCuenta,

        @Schema(description = "Tipo de cuenta", example = "AHORROS")
        TipoCuenta tipoCuenta,

        @Schema(description = "Saldo con el que se abrio la cuenta", example = "2000.00")
        BigDecimal saldoInicial,

        @Schema(description = "Saldo actual tras los movimientos", example = "1425.00")
        BigDecimal saldoActual,

        @Schema(description = "Estado de la cuenta (activa/inactiva)", example = "true")
        boolean estado,

        @Schema(description = "Identificador del cliente propietario", example = "1")
        Long clienteId,

        @Schema(description = "Nombre del cliente propietario", example = "Jose Lema")
        String clienteNombre
) {
}
