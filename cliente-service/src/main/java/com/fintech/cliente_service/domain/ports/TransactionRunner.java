package com.fintech.cliente_service.domain.ports;

import java.util.function.Supplier;

/**
 * Puerto de salida que ejecuta una accion dentro de una transaccion. Permite que
 * los casos de uso controlen los limites transaccionales sin acoplarse al gestor
 * de transacciones concreto (Spring), que se inyecta desde infraestructura.
 */
public interface TransactionRunner {

    /**
     * Ejecuta la accion dentro de una transaccion y devuelve su resultado.
     * Si la accion lanza una excepcion, la transaccion se revierte.
     *
     * @param action accion a ejecutar
     * @param <T>    tipo del resultado
     * @return el valor producido por la accion
     */
    <T> T execute(Supplier<T> action);

    /**
     * Ejecuta la accion dentro de una transaccion sin devolver resultado.
     * Si la accion lanza una excepcion, la transaccion se revierte.
     *
     * @param action accion a ejecutar
     */
    void execute(Runnable action);
}
