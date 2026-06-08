package com.fintech.cuenta_service.application.port.in;

import com.fintech.cuenta_service.domain.event.ClienteEventMessage;

/**
 * Puerto de entrada para sincronizar la copia local (snapshot) del cliente a partir
 * de los eventos recibidos del cliente-service. Lo invoca el listener de mensajeria.
 */
public interface SyncClienteSnapshotUseCase {

    /**
     * Aplica el evento de cliente recibido: crea, actualiza o elimina el snapshot
     * local segun la operacion indicada en el mensaje.
     *
     * @param message evento de cliente recibido por mensajeria
     */
    void execute(ClienteEventMessage message);
}
