package com.fintech.cuenta_service.domain.model;

/**
 * Copia local de solo lectura de los datos de cliente que el cuenta-service necesita.
 * Se mantiene sincronizada mediante los eventos publicados por el cliente-service,
 * evitando llamadas sincronas entre microservicios.
 */
public class ClienteSnapshot {

    private final Long clienteId;
    private final String nombre;
    private final String identificacion;
    private final boolean estado;

    public ClienteSnapshot(Long clienteId, String nombre, String identificacion, boolean estado) {
        this.clienteId = clienteId;
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.estado = estado;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public boolean isEstado() {
        return estado;
    }
}
