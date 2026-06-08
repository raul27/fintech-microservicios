package com.fintech.cuenta_service.domain.ports;

import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import java.util.Optional;

/**
 * Puerto de salida para la copia local (snapshot) de los datos de cliente que el
 * cuenta-service mantiene a partir de los eventos publicados por el cliente-service.
 * Evita llamadas sincronas entre microservicios.
 */
public interface ClienteSnapshotRepository {

    /**
     * Crea o actualiza el snapshot de un cliente.
     *
     * @param clienteSnapshot snapshot a guardar
     * @return el snapshot persistido
     */
    ClienteSnapshot save(ClienteSnapshot clienteSnapshot);

    /**
     * Busca el snapshot de un cliente por su identificador.
     *
     * @param clienteId identificador del cliente
     * @return el snapshot si existe, o {@link Optional#empty()} en caso contrario
     */
    Optional<ClienteSnapshot> findById(Long clienteId);

    /**
     * Busca el snapshot de un cliente por su identificacion. Sustento para la
     * generacion de reportes que reciben la identificacion del cliente como criterio.
     *
     * @param identificacion identificacion del cliente
     * @return el snapshot si existe, o {@link Optional#empty()} en caso contrario
     */
    Optional<ClienteSnapshot> findByIdentificacion(String identificacion);

    /**
     * Elimina el snapshot del cliente indicado. Operacion idempotente.
     *
     * @param clienteId identificador del cliente
     */
    void deleteById(Long clienteId);
}
