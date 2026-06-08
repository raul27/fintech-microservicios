package com.fintech.cliente_service.domain.ports;

import com.fintech.cliente_service.domain.common.PageQuery;
import com.fintech.cliente_service.domain.common.PageResult;
import com.fintech.cliente_service.domain.model.Cliente;

import java.util.Optional;

/**
 * Puerto de salida para la persistencia de clientes. El dominio depende de esta
 * abstraccion; la implementacion concreta (adaptador JPA) vive en la capa de
 * infraestructura, respetando la inversion de dependencias.
 */
public interface ClienteRepository {

    /**
     * Persiste un cliente. Si {@code clienteId} es {@code null} se crea uno nuevo;
     * en caso contrario se actualiza el existente.
     *
     * @param cliente cliente a guardar
     * @return el cliente persistido, con su identidad asignada
     */
    Cliente save(Cliente cliente);

    /**
     * Busca un cliente por su identificador.
     *
     * @param clienteId identificador del cliente
     * @return el cliente si existe, o {@link Optional#empty()} en caso contrario
     */
    Optional<Cliente> findById(Long clienteId);

    /**
     * Devuelve una pagina de clientes registrados.
     *
     * @param query criterio de paginacion
     * @return pagina de clientes (vacia si no hay resultados)
     */
    PageResult<Cliente> findAll(PageQuery query);

    /**
     * Verifica la existencia de un cliente con la identificacion dada. Util para
     * garantizar la unicidad al crear.
     *
     * @param identificacion documento del cliente
     * @return {@code true} si ya existe un cliente con esa identificacion
     */
    boolean existsByIdentificacion(String identificacion);

    /**
     * Verifica si la identificacion ya pertenece a otro cliente distinto del indicado.
     * Util para validar unicidad en actualizaciones sin colisionar con el propio registro.
     *
     * @param identificacion documento a verificar
     * @param clienteId       identificador a excluir de la busqueda
     * @return {@code true} si otro cliente distinto ya usa esa identificacion
     */
    boolean existsByIdentificacionAndClienteIdNot(String identificacion, Long clienteId);

    /**
     * Elimina el cliente con el identificador dado. Operacion idempotente.
     *
     * @param clienteId identificador del cliente a eliminar
     */
    void deleteById(Long clienteId);
}
