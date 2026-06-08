package com.fintech.cuenta_service.interfaces.rest;

import com.fintech.cuenta_service.application.dto.ReporteEstadoCuentaResult;
import com.fintech.cuenta_service.application.port.in.GenerateReporteUseCase;
import com.fintech.shared.rest.ApiErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@Tag(name = "Reportes", description = "Generacion del estado de cuenta por cliente y rango de fechas")
@RestController
@RequestMapping("/reportes")
public class ReporteController {

    private final GenerateReporteUseCase generateReporteUseCase;

    public ReporteController(GenerateReporteUseCase generateReporteUseCase) {
        this.generateReporteUseCase = generateReporteUseCase;
    }

    @Operation(summary = "Generar estado de cuenta",
            description = "Genera el reporte de estado de cuenta de un cliente para el rango de fechas indicado, "
                    + "incluyendo saldos y movimientos por cuenta.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reporte generado"),
            @ApiResponse(responseCode = "400", description = "Parametros invalidos",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping
    public ReporteEstadoCuentaResult generate(
            @Parameter(description = "Fecha inicial del rango (ISO-8601)", example = "2026-01-01")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @Parameter(description = "Fecha final del rango (ISO-8601)", example = "2026-01-31")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
            @Parameter(description = "Identificacion del cliente", example = "0102030405")
            @RequestParam String identificacion) {
        return generateReporteUseCase.execute(fechaInicio, fechaFin, identificacion);
    }
}
