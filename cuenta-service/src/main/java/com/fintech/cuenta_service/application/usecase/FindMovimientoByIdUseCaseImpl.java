package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.MovimientoResponse;
import com.fintech.cuenta_service.application.mapper.MovimientoResponseMapper;
import com.fintech.cuenta_service.application.port.in.FindMovimientoByIdUseCase;
import com.fintech.cuenta_service.application.usecase.support.DomainLookup;
import com.fintech.cuenta_service.domain.ports.MovimientoRepository;

public class FindMovimientoByIdUseCaseImpl implements FindMovimientoByIdUseCase {

    private final MovimientoRepository movimientoRepository;

    public FindMovimientoByIdUseCaseImpl(MovimientoRepository movimientoRepository) {
        this.movimientoRepository = movimientoRepository;
    }

    @Override
    public MovimientoResponse execute(Long movimientoId) {
        return MovimientoResponseMapper.toResponse(DomainLookup.findMovimientoOrThrow(movimientoRepository, movimientoId));
    }
}
