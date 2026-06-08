package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.CuentaPatchRequest;
import com.fintech.cuenta_service.application.dto.CuentaResponse;
import com.fintech.cuenta_service.application.mapper.CuentaResponseMapper;
import com.fintech.cuenta_service.application.port.in.PatchCuentaUseCase;
import com.fintech.cuenta_service.application.usecase.support.CuentaNumeroPolicy;
import com.fintech.cuenta_service.application.usecase.support.DomainLookup;
import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import com.fintech.cuenta_service.domain.model.Cuenta;
import com.fintech.cuenta_service.domain.model.TipoCuenta;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;
import com.fintech.cuenta_service.domain.ports.TransactionRunner;

public class PatchCuentaUseCaseImpl implements PatchCuentaUseCase {

    private final CuentaRepository cuentaRepository;
    private final ClienteSnapshotRepository clienteSnapshotRepository;
    private final TransactionRunner transactionRunner;

    public PatchCuentaUseCaseImpl(CuentaRepository cuentaRepository,
                                  ClienteSnapshotRepository clienteSnapshotRepository,
                                  TransactionRunner transactionRunner) {
        this.cuentaRepository = cuentaRepository;
        this.clienteSnapshotRepository = clienteSnapshotRepository;
        this.transactionRunner = transactionRunner;
    }

    @Override
    public CuentaResponse execute(Long cuentaId, CuentaPatchRequest request) {
        return transactionRunner.execute(() -> {
            Cuenta current = DomainLookup.findCuentaOrThrow(cuentaRepository, cuentaId);
            if (request.numeroCuenta() != null) {
                CuentaNumeroPolicy.ensureUnique(cuentaRepository, request.numeroCuenta(), cuentaId);
            }

            String numeroCuenta = request.numeroCuenta() != null ? request.numeroCuenta() : current.getNumeroCuenta();
            TipoCuenta tipoCuenta = request.tipoCuenta() != null ? request.tipoCuenta() : current.getTipoCuenta();
            boolean estado = request.estado() != null ? request.estado() : current.isEstado();
            Long clienteId = request.clienteId() != null ? request.clienteId() : current.getClienteId();

            ClienteSnapshot cliente = DomainLookup.findClienteOrThrow(clienteSnapshotRepository, clienteId);
            Cuenta patched = current.actualizar(numeroCuenta, tipoCuenta, estado, clienteId);
            return CuentaResponseMapper.toResponse(cuentaRepository.save(patched), cliente);
        });
    }
}
