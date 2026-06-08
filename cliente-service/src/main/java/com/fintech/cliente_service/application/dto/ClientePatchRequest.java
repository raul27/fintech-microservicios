package com.fintech.cliente_service.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

/**
 * Datos para actualizacion parcial (PATCH) de un cliente. Todos los campos son
 * opcionales: solo se aplican los que llegan con valor no nulo; el resto conserva
 * su valor actual. Las validaciones solo se evaluan cuando el campo viene presente.
 */
@Schema(description = "Campos opcionales para actualizar parcialmente un cliente")
public record ClientePatchRequest(
        @Schema(description = "Nombre completo", example = "Jose Lema")
        String nombre,

        @Schema(description = "Genero", example = "Masculino")
        String genero,

        @Schema(description = "Edad del cliente, debe ser mayor o igual a 18", example = "30")
        @Min(18) Integer edad,

        @Schema(description = "Identificacion unica del cliente", example = "0102030405")
        String identificacion,

        @Schema(description = "Direccion de residencia", example = "Otavalo sn y principal")
        String direccion,

        @Schema(description = "Telefono de contacto", example = "098254785")
        String telefono,

        @Schema(description = "Contrasena en texto plano (se almacena cifrada)", example = "1234")
        @Size(min = 4, max = 72) String contrasena,

        @Schema(description = "Estado del cliente (activo/inactivo)", example = "true")
        Boolean estado
) {
}
