package com.fintech.cliente_service.domain.model;

/**
 * Entidad de dominio que representa un cliente. Extiende {@link Persona} con los
 * datos propios del cliente (credenciales y estado). Es inmutable: las operaciones
 * de modificacion devuelven una nueva instancia. La contrasena se guarda siempre
 * cifrada ({@code contrasenaHash}); el dominio nunca maneja texto plano.
 */
public class Cliente extends Persona {

    private final Long clienteId;
    private final String contrasenaHash;
    private final boolean estado;

    public Cliente(Long clienteId,
                   String nombre,
                   String genero,
                   Integer edad,
                   String identificacion,
                   String direccion,
                   String telefono,
                   String contrasenaHash,
                   boolean estado) {
        super(nombre, genero, edad, identificacion, direccion, telefono);
        this.clienteId = clienteId;
        this.contrasenaHash = require(contrasenaHash, "contrasenaHash");
        this.estado = estado;
    }

    /**
     * Crea un cliente nuevo sin identidad asignada.
     *
     * @param contrasenaHash contrasena ya cifrada (no texto plano)
     * @return un nuevo cliente cuyo {@code clienteId} sera {@code null} hasta persistirlo
     */
    public static Cliente nuevo(String nombre,
                                String genero,
                                Integer edad,
                                String identificacion,
                                String direccion,
                                String telefono,
                                String contrasenaHash,
                                boolean estado) {
        return new Cliente(null, nombre, genero, edad, identificacion, direccion, telefono, contrasenaHash, estado);
    }

    /**
     * Devuelve una copia del cliente con los datos actualizados, preservando su identidad.
     *
     * @param contrasenaHash contrasena ya cifrada (no texto plano)
     * @return un nuevo cliente con el mismo {@code clienteId}
     */
    public Cliente actualizar(String nombre,
                              String genero,
                              Integer edad,
                              String identificacion,
                              String direccion,
                              String telefono,
                              String contrasenaHash,
                              boolean estado) {
        return new Cliente(clienteId, nombre, genero, edad, identificacion, direccion, telefono, contrasenaHash, estado);
    }

    public Long getClienteId() {
        return clienteId;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public boolean isEstado() {
        return estado;
    }
}
