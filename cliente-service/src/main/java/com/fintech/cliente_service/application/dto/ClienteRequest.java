package com.fintech.cliente_service.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para crear o actualizar un cliente")
public record ClienteRequest(
        @Schema(description = "Nombre completo", example = "Jose Lema")
        @NotBlank String nombre,

        @Schema(description = "Genero", example = "Masculino")
        @NotBlank String genero,

        @Schema(description = "Edad del cliente, debe ser mayor o igual a 18", example = "30")
        @NotNull @Min(18) Integer edad,

        @Schema(description = "Identificacion unica del cliente", example = "0102030405")
        @NotBlank String identificacion,

        @Schema(description = "Direccion de residencia", example = "Otavalo sn y principal")
        @NotBlank String direccion,

        @Schema(description = "Telefono de contacto", example = "098254785")
        @NotBlank String telefono,

        @Schema(description = "Contrasena en texto plano (se almacena cifrada)", example = "1234")
        @NotBlank @Size(min = 4, max = 72) String contrasena,

        @Schema(description = "Estado del cliente (activo/inactivo)", example = "true")
        @NotNull Boolean estado
) {
}
