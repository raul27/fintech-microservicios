package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.CuentaRequest;
import com.fintech.cuenta_service.application.dto.CuentaResponse;
import com.fintech.cuenta_service.application.mapper.CuentaResponseMapper;
import com.fintech.cuenta_service.application.port.in.CreateCuentaUseCase;
import com.fintech.cuenta_service.application.usecase.support.CuentaNumeroPolicy;
import com.fintech.cuenta_service.application.usecase.support.DomainLookup;
import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import com.fintech.cuenta_service.domain.model.Cuenta;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;
import com.fintech.cuenta_service.domain.ports.TransactionRunner;

public class CreateCuentaUseCaseImpl implements CreateCuentaUseCase {

    private final CuentaRepository cuentaRepository;
    private final ClienteSnapshotRepository clienteSnapshotRepository;
    private final TransactionRunner transactionRunner;

    public CreateCuentaUseCaseImpl(CuentaRepository cuentaRepository,
                                   ClienteSnapshotRepository clienteSnapshotRepository,
                                   TransactionRunner transactionRunner) {
        this.cuentaRepository = cuentaRepository;
        this.clienteSnapshotRepository = clienteSnapshotRepository;
        this.transactionRunner = transactionRunner;
    }

    @Override
    public CuentaResponse execute(CuentaRequest request) {
        return transactionRunner.execute(() -> {
            CuentaNumeroPolicy.ensureUnique(cuentaRepository, request.numeroCuenta(), null);
            ClienteSnapshot cliente = DomainLookup.findClienteOrThrow(clienteSnapshotRepository, request.clienteId());
            Cuenta cuenta = Cuenta.nueva(
                    request.numeroCuenta(),
                    request.tipoCuenta(),
                    request.saldoInicial(),
                    request.estado(),
                    request.clienteId()
            );
            return CuentaResponseMapper.toResponse(cuentaRepository.save(cuenta), cliente);
        });
    }
}
