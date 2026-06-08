package com.fintech.cuenta_service.infrastructure.persistence.adapter;

import com.fintech.cuenta_service.domain.common.PageQuery;
import com.fintech.cuenta_service.domain.common.PageResult;
import com.fintech.cuenta_service.domain.model.Cuenta;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;
import com.fintech.cuenta_service.infrastructure.persistence.entity.CuentaEntity;
import com.fintech.cuenta_service.infrastructure.persistence.repository.SpringDataCuentaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CuentaRepositoryAdapter implements CuentaRepository {

    private final SpringDataCuentaRepository repository;

    public CuentaRepositoryAdapter(SpringDataCuentaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Cuenta save(Cuenta cuenta) {
        return toDomain(repository.save(toEntity(cuenta)));
    }

    @Override
    public Optional<Cuenta> findById(Long cuentaId) {
        return repository.findById(cuentaId).map(this::toDomain);
    }

    @Override
    public PageResult<Cuenta> findAll(PageQuery query) {
        Page<CuentaEntity> page = repository.findAll(PageRequest.of(query.page(), query.size()));
        return new PageResult<>(
                page.getContent().stream().map(this::toDomain).toList(),
                query.page(),
                query.size(),
                page.getTotalElements()
        );
    }

    @Override
    public List<Cuenta> findByClienteId(Long clienteId) {
        return repository.findByClienteId(clienteId).stream().map(this::toDomain).toList();
    }

    @Override
    public boolean existsByNumeroCuenta(String numeroCuenta) {
        return repository.existsByNumeroCuenta(numeroCuenta);
    }

    @Override
    public boolean existsByNumeroCuentaAndCuentaIdNot(String numeroCuenta, Long cuentaId) {
        return repository.existsByNumeroCuentaAndCuentaIdNot(numeroCuenta, cuentaId);
    }

    private CuentaEntity toEntity(Cuenta cuenta) {
        return CuentaEntity.builder()
                .cuentaId(cuenta.getCuentaId())
                .numeroCuenta(cuenta.getNumeroCuenta())
                .tipoCuenta(cuenta.getTipoCuenta())
                .saldoInicial(cuenta.getSaldoInicial())
                .saldoActual(cuenta.getSaldoActual())
                .estado(cuenta.isEstado())
                .clienteId(cuenta.getClienteId())
                .build();
    }

    private Cuenta toDomain(CuentaEntity entity) {
        return new Cuenta(
                entity.getCuentaId(),
                entity.getNumeroCuenta(),
                entity.getTipoCuenta(),
                entity.getSaldoInicial(),
                entity.getSaldoActual(),
                entity.isEstado(),
                entity.getClienteId()
        );
    }
}
