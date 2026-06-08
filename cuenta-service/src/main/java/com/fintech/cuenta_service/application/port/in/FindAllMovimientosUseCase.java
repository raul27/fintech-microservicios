package com.fintech.cuenta_service.application.port.in;

import com.fintech.cuenta_service.application.dto.MovimientoResponse;
import com.fintech.cuenta_service.domain.common.PageQuery;
import com.fintech.cuenta_service.domain.common.PageResult;

/**
 * Puerto de entrada para listar movimientos de forma paginada.
 */
public interface FindAllMovimientosUseCase {

    /**
     * @param query criterio de paginacion
     * @return pagina de movimientos (vacia si no hay resultados)
     */
    PageResult<MovimientoResponse> execute(PageQuery query);
}
