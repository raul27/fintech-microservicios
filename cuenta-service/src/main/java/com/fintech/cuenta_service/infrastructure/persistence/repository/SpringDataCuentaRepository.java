package com.fintech.cuenta_service.infrastructure.persistence.repository;

import com.fintech.cuenta_service.infrastructure.persistence.entity.CuentaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataCuentaRepository extends JpaRepository<CuentaEntity, Long> {

    List<CuentaEntity> findByClienteId(Long clienteId);

    boolean existsByNumeroCuenta(String numeroCuenta);

    boolean existsByNumeroCuentaAndCuentaIdNot(String numeroCuenta, Long cuentaId);
}
