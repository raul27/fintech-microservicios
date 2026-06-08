package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.MovimientoRequest;
import com.fintech.cuenta_service.application.dto.MovimientoResponse;
import com.fintech.cuenta_service.application.mapper.MovimientoResponseMapper;
import com.fintech.cuenta_service.application.port.in.CreateMovimientoUseCase;
import com.fintech.cuenta_service.application.usecase.support.DomainLookup;
import com.fintech.cuenta_service.domain.model.Cuenta;
import com.fintech.cuenta_service.domain.model.Movimiento;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;
import com.fintech.cuenta_service.domain.ports.MovimientoRepository;
import com.fintech.cuenta_service.domain.ports.TransactionRunner;

public class CreateMovimientoUseCaseImpl implements CreateMovimientoUseCase {

    private final MovimientoRepository movimientoRepository;
    private final CuentaRepository cuentaRepository;
    private final TransactionRunner transactionRunner;

    public CreateMovimientoUseCaseImpl(MovimientoRepository movimientoRepository,
                                       CuentaRepository cuentaRepository,
                                       TransactionRunner transactionRunner) {
        this.movimientoRepository = movimientoRepository;
        this.cuentaRepository = cuentaRepository;
        this.transactionRunner = transactionRunner;
    }

    @Override
    public MovimientoResponse execute(MovimientoRequest request) {
        return transactionRunner.execute(() -> {
            Cuenta cuenta = DomainLookup.findCuentaOrThrow(cuentaRepository, request.cuentaId());
            Cuenta cuentaActualizada = cuenta.aplicarMovimiento(request.valor());
            Movimiento movimiento = Movimiento.registrar(request.fecha(), request.valor(), cuentaActualizada);
            Movimiento saved = movimientoRepository.save(movimiento);
            cuentaRepository.save(cuentaActualizada);
            return MovimientoResponseMapper.toResponse(saved);
        });
    }
}
