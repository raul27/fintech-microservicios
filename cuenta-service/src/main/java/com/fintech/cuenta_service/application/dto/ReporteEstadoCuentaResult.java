package com.fintech.cuenta_service.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "Resultado del reporte de estado de cuenta")
public record ReporteEstadoCuentaResult(
        @Schema(description = "Mensaje informativo, presente cuando no hay movimientos en el rango",
                example = "No se encontraron movimientos para el cliente 'Jose Lema' entre 2026-01-01 y 2026-01-31")
        String mensaje,

        @Schema(description = "Detalle de los movimientos del reporte")
        List<ReporteEstadoCuentaResponse> detalle
) {
}
