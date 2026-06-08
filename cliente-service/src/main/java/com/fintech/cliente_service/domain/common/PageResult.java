package com.fintech.cliente_service.domain.common;

import java.util.List;
import java.util.function.Function;

/**
 * Resultado paginado del dominio. Transporta los elementos de la pagina junto con
 * los metadatos necesarios para construir la respuesta de la API.
 *
 * @param <T> tipo de los elementos
 */
public record PageResult<T>(List<T> content, int page, int size, long totalElements) {

    public int totalPages() {
        return size <= 0 ? 0 : (int) Math.ceil((double) totalElements / size);
    }

    /**
     * Transforma los elementos conservando los metadatos de paginacion.
     */
    public <R> PageResult<R> map(Function<? super T, ? extends R> mapper) {
        List<R> mapped = content.stream().<R>map(mapper).toList();
        return new PageResult<>(mapped, page, size, totalElements);
    }
}
