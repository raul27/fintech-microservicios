package com.fintech.cuenta_service.infrastructure.persistence.adapter;

import com.fintech.cuenta_service.domain.common.PageQuery;
import com.fintech.cuenta_service.domain.common.PageResult;
import com.fintech.cuenta_service.domain.model.Movimiento;
import com.fintech.cuenta_service.domain.ports.MovimientoRepository;
import com.fintech.cuenta_service.infrastructure.persistence.entity.MovimientoEntity;
import com.fintech.cuenta_service.infrastructure.persistence.repository.SpringDataMovimientoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
public class MovimientoRepositoryAdapter implements MovimientoRepository {

    private final SpringDataMovimientoRepository repository;

    public MovimientoRepositoryAdapter(SpringDataMovimientoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Movimiento save(Movimiento movimiento) {
        return toDomain(repository.save(toEntity(movimiento)));
    }

    @Override
    public Optional<Movimiento> findById(Long movimientoId) {
        return repository.findById(movimientoId).map(this::toDomain);
    }

    @Override
    public PageResult<Movimiento> findAll(PageQuery query) {
        Page<MovimientoEntity> page = repository.findAll(PageRequest.of(query.page(), query.size()));
        return new PageResult<>(
                page.getContent().stream().map(this::toDomain).toList(),
                query.page(),
                query.size(),
                page.getTotalElements()
        );
    }

    @Override
    public List<Movimiento> findByCuentaIdAndFechaBetween(Long cuentaId, LocalDate fechaInicio, LocalDate fechaFin) {
        return repository.findByCuentaIdAndFechaBetween(cuentaId, fechaInicio, fechaFin)
                .stream()
                .map(this::toDomain)
                .toList();
    }

    private MovimientoEntity toEntity(Movimiento movimiento) {
        return MovimientoEntity.builder()
                .movimientoId(movimiento.getMovimientoId())
                .fecha(movimiento.getFecha())
                .tipoMovimiento(movimiento.getTipoMovimiento())
                .valor(movimiento.getValor())
                .saldo(movimiento.getSaldo())
                .cuentaId(movimiento.getCuentaId())
                .build();
    }

    private Movimiento toDomain(MovimientoEntity entity) {
        return new Movimiento(
                entity.getMovimientoId(),
                entity.getFecha(),
                entity.getTipoMovimiento(),
                entity.getValor(),
                entity.getSaldo(),
                entity.getCuentaId()
        );
    }
}
