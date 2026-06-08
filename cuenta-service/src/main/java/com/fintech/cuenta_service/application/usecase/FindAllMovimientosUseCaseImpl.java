package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.MovimientoResponse;
import com.fintech.cuenta_service.application.mapper.MovimientoResponseMapper;
import com.fintech.cuenta_service.application.port.in.FindAllMovimientosUseCase;
import com.fintech.cuenta_service.domain.common.PageQuery;
import com.fintech.cuenta_service.domain.common.PageResult;
import com.fintech.cuenta_service.domain.ports.MovimientoRepository;

public class FindAllMovimientosUseCaseImpl implements FindAllMovimientosUseCase {

    private final MovimientoRepository movimientoRepository;

    public FindAllMovimientosUseCaseImpl(MovimientoRepository movimientoRepository) {
        this.movimientoRepository = movimientoRepository;
    }

    @Override
    public PageResult<MovimientoResponse> execute(PageQuery query) {
        return movimientoRepository.findAll(query).map(MovimientoResponseMapper::toResponse);
    }
}
