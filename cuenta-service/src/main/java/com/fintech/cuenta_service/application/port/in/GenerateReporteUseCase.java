package com.fintech.cuenta_service.application.port.in;

import com.fintech.cuenta_service.application.dto.ReporteEstadoCuentaResult;

import java.time.LocalDate;

/**
 * Puerto de entrada para generar el estado de cuenta de un cliente.
 */
public interface GenerateReporteUseCase {

    /**
     * Genera el reporte de estado de cuenta del cliente para el rango de fechas
     * indicado, incluyendo saldos y movimientos por cada cuenta.
     *
     * @param fechaInicio  fecha inicial del rango (inclusive)
     * @param fechaFin     fecha final del rango (inclusive)
     * @param clienteIdentificacion identificacion del cliente a reportar
     * @return resultado del reporte; cuando no hay movimientos en el rango el
     *         detalle viene vacio y se incluye un mensaje informativo
     * @throws com.fintech.cuenta_service.domain.exception.ResourceNotFoundException
     *         si no existe un cliente con esa identificacion
     */
    ReporteEstadoCuentaResult execute(LocalDate fechaInicio, LocalDate fechaFin, String clienteIdentificacion);
}
