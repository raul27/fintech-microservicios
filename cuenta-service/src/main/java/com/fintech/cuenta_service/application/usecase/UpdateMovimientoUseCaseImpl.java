package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.MovimientoResponse;
import com.fintech.cuenta_service.application.dto.MovimientoUpdateRequest;
import com.fintech.cuenta_service.application.mapper.MovimientoResponseMapper;
import com.fintech.cuenta_service.application.port.in.UpdateMovimientoUseCase;
import com.fintech.cuenta_service.application.usecase.support.DomainLookup;
import com.fintech.cuenta_service.domain.model.Movimiento;
import com.fintech.cuenta_service.domain.ports.MovimientoRepository;
import com.fintech.cuenta_service.domain.ports.TransactionRunner;

public class UpdateMovimientoUseCaseImpl implements UpdateMovimientoUseCase {

    private final MovimientoRepository movimientoRepository;
    private final TransactionRunner transactionRunner;

    public UpdateMovimientoUseCaseImpl(MovimientoRepository movimientoRepository,
                                       TransactionRunner transactionRunner) {
        this.movimientoRepository = movimientoRepository;
        this.transactionRunner = transactionRunner;
    }

    @Override
    public MovimientoResponse execute(Long movimientoId, MovimientoUpdateRequest request) {
        return transactionRunner.execute(() -> {
            Movimiento current = DomainLookup.findMovimientoOrThrow(movimientoRepository, movimientoId);
            Movimiento updated = current.conFecha(request.fecha());
            return MovimientoResponseMapper.toResponse(movimientoRepository.save(updated));
        });
    }
}
