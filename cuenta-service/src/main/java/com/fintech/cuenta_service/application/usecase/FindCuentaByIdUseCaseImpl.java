package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.CuentaResponse;
import com.fintech.cuenta_service.application.mapper.CuentaResponseMapper;
import com.fintech.cuenta_service.application.port.in.FindCuentaByIdUseCase;
import com.fintech.cuenta_service.application.usecase.support.DomainLookup;
import com.fintech.cuenta_service.domain.model.Cuenta;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;

public class FindCuentaByIdUseCaseImpl implements FindCuentaByIdUseCase {

    private final CuentaRepository cuentaRepository;
    private final ClienteSnapshotRepository clienteSnapshotRepository;

    public FindCuentaByIdUseCaseImpl(CuentaRepository cuentaRepository,
                                     ClienteSnapshotRepository clienteSnapshotRepository) {
        this.cuentaRepository = cuentaRepository;
        this.clienteSnapshotRepository = clienteSnapshotRepository;
    }

    @Override
    public CuentaResponse execute(Long cuentaId) {
        Cuenta cuenta = DomainLookup.findCuentaOrThrow(cuentaRepository, cuentaId);
        return CuentaResponseMapper.toResponse(
                cuenta,
                DomainLookup.findClienteOrThrow(clienteSnapshotRepository, cuenta.getClienteId())
        );
    }
}
