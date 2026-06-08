package com.fintech.cuenta_service.domain.ports;

import com.fintech.cuenta_service.domain.common.PageQuery;
import com.fintech.cuenta_service.domain.common.PageResult;
import com.fintech.cuenta_service.domain.model.Cuenta;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para la persistencia de cuentas. El dominio depende de esta
 * abstraccion; el adaptador JPA que la implementa reside en infraestructura.
 */
public interface CuentaRepository {

    /**
     * Persiste una cuenta. Si {@code cuentaId} es {@code null} se crea una nueva;
     * en caso contrario se actualiza la existente.
     *
     * @param cuenta cuenta a guardar
     * @return la cuenta persistida, con su identidad asignada
     */
    Cuenta save(Cuenta cuenta);

    /**
     * Busca una cuenta por su identificador.
     *
     * @param cuentaId identificador de la cuenta
     * @return la cuenta si existe, o {@link Optional#empty()} en caso contrario
     */
    Optional<Cuenta> findById(Long cuentaId);

    /**
     * Devuelve una pagina de cuentas registradas.
     *
     * @param query criterio de paginacion
     * @return pagina de cuentas (vacia si no hay resultados)
     */
    PageResult<Cuenta> findAll(PageQuery query);

    /**
     * Busca las cuentas pertenecientes a un cliente.
     *
     * @param clienteId identificador del cliente propietario
     * @return cuentas del cliente; lista vacia si no tiene ninguna
     */
    List<Cuenta> findByClienteId(Long clienteId);

    /**
     * Verifica la existencia de una cuenta con el numero dado. Util para garantizar
     * la unicidad al crear.
     *
     * @param numeroCuenta numero de cuenta
     * @return {@code true} si ya existe una cuenta con ese numero
     */
    boolean existsByNumeroCuenta(String numeroCuenta);

    /**
     * Verifica si el numero de cuenta ya pertenece a otra cuenta distinta de la indicada.
     * Util para validar unicidad en actualizaciones sin colisionar con el propio registro.
     *
     * @param numeroCuenta numero a verificar
     * @param cuentaId     identificador a excluir de la busqueda
     * @return {@code true} si otra cuenta distinta ya usa ese numero
     */
    boolean existsByNumeroCuentaAndCuentaIdNot(String numeroCuenta, Long cuentaId);
}
