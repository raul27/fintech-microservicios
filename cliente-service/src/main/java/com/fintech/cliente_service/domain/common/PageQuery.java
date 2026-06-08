package com.fintech.cliente_service.domain.common;

/**
 * Criterio de paginacion del dominio, independiente del framework de persistencia.
 * Normaliza valores invalidos a un rango seguro.
 *
 * @param page numero de pagina (base 0)
 * @param size tamano de pagina
 */
public record PageQuery(int page, int size) {

    private static final int DEFAULT_SIZE = 20;
    private static final int MAX_SIZE = 100;

    public PageQuery {
        if (page < 0) {
            page = 0;
        }
        if (size <= 0) {
            size = DEFAULT_SIZE;
        } else if (size > MAX_SIZE) {
            size = MAX_SIZE;
        }
    }
}
