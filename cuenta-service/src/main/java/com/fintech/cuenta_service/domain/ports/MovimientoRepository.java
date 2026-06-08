package com.fintech.cuenta_service.domain.ports;

import com.fintech.cuenta_service.domain.common.PageQuery;
import com.fintech.cuenta_service.domain.common.PageResult;
import com.fintech.cuenta_service.domain.model.Movimiento;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para la persistencia de movimientos. El adaptador JPA que lo
 * implementa reside en la capa de infraestructura.
 */
public interface MovimientoRepository {

    /**
     * Persiste un movimiento.
     *
     * @param movimiento movimiento a guardar
     * @return el movimiento persistido, con su identidad asignada
     */
    Movimiento save(Movimiento movimiento);

    /**
     * Busca un movimiento por su identificador.
     *
     * @param movimientoId identificador del movimiento
     * @return el movimiento si existe, o {@link Optional#empty()} en caso contrario
     */
    Optional<Movimiento> findById(Long movimientoId);

    /**
     * Devuelve una pagina de movimientos registrados.
     *
     * @param query criterio de paginacion
     * @return pagina de movimientos (vacia si no hay resultados)
     */
    PageResult<Movimiento> findAll(PageQuery query);

    /**
     * Busca los movimientos de una cuenta dentro de un rango de fechas inclusivo.
     * Sustento para la generacion del estado de cuenta.
     *
     * @param cuentaId    identificador de la cuenta
     * @param fechaInicio fecha inicial del rango (inclusive)
     * @param fechaFin    fecha final del rango (inclusive)
     * @return movimientos en el rango; lista vacia si no hay ninguno
     */
    List<Movimiento> findByCuentaIdAndFechaBetween(Long cuentaId, LocalDate fechaInicio, LocalDate fechaFin);
}
