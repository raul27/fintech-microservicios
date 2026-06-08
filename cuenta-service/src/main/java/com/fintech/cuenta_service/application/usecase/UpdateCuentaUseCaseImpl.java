package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.CuentaRequest;
import com.fintech.cuenta_service.application.dto.CuentaResponse;
import com.fintech.cuenta_service.application.mapper.CuentaResponseMapper;
import com.fintech.cuenta_service.application.port.in.UpdateCuentaUseCase;
import com.fintech.cuenta_service.application.usecase.support.CuentaNumeroPolicy;
import com.fintech.cuenta_service.application.usecase.support.DomainLookup;
import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import com.fintech.cuenta_service.domain.model.Cuenta;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;
import com.fintech.cuenta_service.domain.ports.TransactionRunner;

public class UpdateCuentaUseCaseImpl implements UpdateCuentaUseCase {

    private final CuentaRepository cuentaRepository;
    private final ClienteSnapshotRepository clienteSnapshotRepository;
    private final TransactionRunner transactionRunner;

    public UpdateCuentaUseCaseImpl(CuentaRepository cuentaRepository,
                                   ClienteSnapshotRepository clienteSnapshotRepository,
                                   TransactionRunner transactionRunner) {
        this.cuentaRepository = cuentaRepository;
        this.clienteSnapshotRepository = clienteSnapshotRepository;
        this.transactionRunner = transactionRunner;
    }

    @Override
    public CuentaResponse execute(Long cuentaId, CuentaRequest request) {
        return transactionRunner.execute(() -> {
            Cuenta current = DomainLookup.findCuentaOrThrow(cuentaRepository, cuentaId);
            CuentaNumeroPolicy.ensureUnique(cuentaRepository, request.numeroCuenta(), cuentaId);
            ClienteSnapshot cliente = DomainLookup.findClienteOrThrow(clienteSnapshotRepository, request.clienteId());
            Cuenta updated = current.actualizar(
                    request.numeroCuenta(),
                    request.tipoCuenta(),
                    request.estado(),
                    request.clienteId()
            );
            return CuentaResponseMapper.toResponse(cuentaRepository.save(updated), cliente);
        });
    }
}
