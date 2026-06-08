package com.fintech.cuenta_service.application.port.in;

import com.fintech.cuenta_service.application.dto.CuentaResponse;
import com.fintech.cuenta_service.domain.common.PageQuery;
import com.fintech.cuenta_service.domain.common.PageResult;

/**
 * Puerto de entrada para listar cuentas de forma paginada.
 */
public interface FindAllCuentasUseCase {

    /**
     * @param query criterio de paginacion
     * @return pagina de cuentas (vacia si no hay resultados)
     */
    PageResult<CuentaResponse> execute(PageQuery query);
}
