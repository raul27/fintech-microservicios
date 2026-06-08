package com.fintech.cliente_service.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Representacion de un cliente")
public record ClienteResponse(
        @Schema(description = "Identificador del cliente", example = "1")
        Long clienteId,

        @Schema(description = "Nombre completo", example = "Jose Lema")
        String nombre,

        @Schema(description = "Genero", example = "Masculino")
        String genero,

        @Schema(description = "Edad del cliente", example = "30")
        Integer edad,

        @Schema(description = "Identificacion unica del cliente", example = "0102030405")
        String identificacion,

        @Schema(description = "Direccion de residencia", example = "Otavalo sn y principal")
        String direccion,

        @Schema(description = "Telefono de contacto", example = "098254785")
        String telefono,

        @Schema(description = "Estado del cliente (activo/inactivo)", example = "true")
        boolean estado
) {
}
