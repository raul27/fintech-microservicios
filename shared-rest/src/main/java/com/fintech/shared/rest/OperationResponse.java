package com.fintech.shared.rest;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Envoltura estandar para las operaciones de escritura (crear, actualizar,
 * eliminar). Acompana el recurso afectado con un mensaje que indica la operacion
 * realizada. En operaciones sin cuerpo de retorno (por ejemplo eliminar), el
 * campo {@code data} se omite.
 *
 * @param <T> tipo del recurso afectado
 */
@Schema(description = "Respuesta estandar de una operacion de escritura")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record OperationResponse<T>(
        @Schema(description = "Mensaje que describe la operacion realizada",
                example = "Cliente creado correctamente")
        String message,

        @Schema(description = "Recurso afectado por la operacion")
        T data
) {

    public static <T> OperationResponse<T> of(String message, T data) {
        return new OperationResponse<>(message, data);
    }

    public static OperationResponse<Void> of(String message) {
        return new OperationResponse<>(message, null);
    }
}
