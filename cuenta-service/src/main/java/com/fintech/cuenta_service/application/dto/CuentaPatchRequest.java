package com.fintech.cuenta_service.application.dto;

import com.fintech.cuenta_service.domain.model.TipoCuenta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Datos para actualizacion parcial (PATCH) de una cuenta. Todos los campos son
 * opcionales: solo se aplican los no nulos. No incluye saldos, que no se modifican
 * por actualizacion sino mediante movimientos.
 */
@Schema(description = "Campos opcionales para actualizar parcialmente una cuenta")
public record CuentaPatchRequest(
        @Schema(description = "Numero de cuenta unico", example = "478758")
        String numeroCuenta,

        @Schema(description = "Tipo de cuenta", example = "AHORROS")
        TipoCuenta tipoCuenta,

        @Schema(description = "Estado de la cuenta (activa/inactiva)", example = "true")
        Boolean estado,

        @Schema(description = "Identificador del cliente propietario", example = "1")
        Long clienteId
) {
}
