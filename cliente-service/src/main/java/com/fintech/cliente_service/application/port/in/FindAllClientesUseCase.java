package com.fintech.cliente_service.application.port.in;

import com.fintech.cliente_service.application.dto.ClienteResponse;
import com.fintech.cliente_service.domain.common.PageQuery;
import com.fintech.cliente_service.domain.common.PageResult;

/**
 * Puerto de entrada para listar clientes de forma paginada.
 */
public interface FindAllClientesUseCase {

    /**
     * @param query criterio de paginacion
     * @return pagina de clientes (vacia si no hay resultados)
     */
    PageResult<ClienteResponse> execute(PageQuery query);
}
