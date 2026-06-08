package com.fintech.shared.rest;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.OffsetDateTime;
import java.util.List;

@Schema(description = "Respuesta estandar de error de la API")
public record ApiErrorResponse(
        @Schema(description = "Momento en que se genero el error", example = "2026-01-15T10:15:30+00:00")
        OffsetDateTime timestamp,

        @Schema(description = "Codigo de estado HTTP", example = "400")
        int status,

        @Schema(description = "Frase asociada al estado HTTP", example = "Bad Request")
        String error,

        @Schema(description = "Mensaje descriptivo del error", example = "Solicitud invalida")
        String message,

        @Schema(description = "Detalles adicionales, por ejemplo errores de validacion por campo")
        List<String> details
) {
}
