package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.MovimientoPatchRequest;
import com.fintech.cuenta_service.application.dto.MovimientoResponse;
import com.fintech.cuenta_service.application.mapper.MovimientoResponseMapper;
import com.fintech.cuenta_service.application.port.in.PatchMovimientoUseCase;
import com.fintech.cuenta_service.application.usecase.support.DomainLookup;
import com.fintech.cuenta_service.domain.model.Movimiento;
import com.fintech.cuenta_service.domain.ports.MovimientoRepository;
import com.fintech.cuenta_service.domain.ports.TransactionRunner;

public class PatchMovimientoUseCaseImpl implements PatchMovimientoUseCase {

    private final MovimientoRepository movimientoRepository;
    private final TransactionRunner transactionRunner;

    public PatchMovimientoUseCaseImpl(MovimientoRepository movimientoRepository,
                                      TransactionRunner transactionRunner) {
        this.movimientoRepository = movimientoRepository;
        this.transactionRunner = transactionRunner;
    }

    @Override
    public MovimientoResponse execute(Long movimientoId, MovimientoPatchRequest request) {
        return transactionRunner.execute(() -> {
            Movimiento current = DomainLookup.findMovimientoOrThrow(movimientoRepository, movimientoId);
            Movimiento patched = request.fecha() != null ? current.conFecha(request.fecha()) : current;
            return MovimientoResponseMapper.toResponse(movimientoRepository.save(patched));
        });
    }
}
