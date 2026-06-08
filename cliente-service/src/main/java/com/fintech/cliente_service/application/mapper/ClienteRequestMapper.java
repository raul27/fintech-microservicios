package com.fintech.cliente_service.application.mapper;

import com.fintech.cliente_service.application.dto.ClientePatchRequest;
import com.fintech.cliente_service.application.dto.ClienteRequest;
import com.fintech.cliente_service.domain.model.Cliente;

public final class ClienteRequestMapper {

    private ClienteRequestMapper() {
    }

    public static Cliente toNewCliente(ClienteRequest request, String contrasenaHash) {
        return Cliente.nuevo(
                request.nombre(),
                request.genero(),
                request.edad(),
                request.identificacion(),
                request.direccion(),
                request.telefono(),
                contrasenaHash,
                request.estado()
        );
    }

    public static Cliente toUpdatedCliente(Cliente current, ClienteRequest request, String contrasenaHash) {
        return current.actualizar(
                request.nombre(),
                request.genero(),
                request.edad(),
                request.identificacion(),
                request.direccion(),
                request.telefono(),
                contrasenaHash,
                request.estado()
        );
    }

    /**
     * Aplica una actualizacion parcial: para cada campo usa el valor del request si
     * viene presente (no nulo) o conserva el actual del cliente. El nuevo hash de
     * contrasena, si es {@code null}, mantiene el hash existente.
     */
    public static Cliente toPatchedCliente(Cliente current, ClientePatchRequest request, String nuevoContrasenaHash) {
        return current.actualizar(
                request.nombre() != null ? request.nombre() : current.getNombre(),
                request.genero() != null ? request.genero() : current.getGenero(),
                request.edad() != null ? request.edad() : current.getEdad(),
                request.identificacion() != null ? request.identificacion() : current.getIdentificacion(),
                request.direccion() != null ? request.direccion() : current.getDireccion(),
                request.telefono() != null ? request.telefono() : current.getTelefono(),
                nuevoContrasenaHash != null ? nuevoContrasenaHash : current.getContrasenaHash(),
                request.estado() != null ? request.estado() : current.isEstado()
        );
    }
}
