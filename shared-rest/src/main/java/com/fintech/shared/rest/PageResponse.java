package com.fintech.shared.rest;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

/**
 * Respuesta paginada estandar de la API. Es la representacion de salida de la capa
 * REST, desacoplada de los tipos de paginacion del framework de persistencia.
 *
 * @param <T> tipo de los elementos de la pagina
 */
@Schema(description = "Respuesta paginada estandar")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PageResponse<T>(
        @Schema(description = "Elementos de la pagina actual")
        List<T> content,

        @Schema(description = "Numero de pagina (base 0)", example = "0")
        int page,

        @Schema(description = "Tamano de pagina solicitado", example = "20")
        int size,

        @Schema(description = "Total de elementos disponibles", example = "42")
        long totalElements,

        @Schema(description = "Total de paginas", example = "3")
        int totalPages,

        @Schema(description = "Mensaje informativo. Solo se incluye cuando no hay resultados.",
                example = "No se encontro informacion")
        String message
) {

    /**
     * Mensaje devuelto cuando la consulta no arroja resultados.
     */
    public static final String EMPTY_MESSAGE = "No se encontro informacion";

    public static <T> PageResponse<T> of(List<T> content, int page, int size, long totalElements) {
        int totalPages = size <= 0 ? 0 : (int) Math.ceil((double) totalElements / size);
        String message = (content == null || content.isEmpty()) ? EMPTY_MESSAGE : null;
        return new PageResponse<>(content, page, size, totalElements, totalPages, message);
    }
}
