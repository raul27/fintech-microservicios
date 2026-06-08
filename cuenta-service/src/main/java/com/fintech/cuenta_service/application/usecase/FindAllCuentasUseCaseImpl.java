package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.CuentaResponse;
import com.fintech.cuenta_service.application.mapper.CuentaResponseMapper;
import com.fintech.cuenta_service.application.port.in.FindAllCuentasUseCase;
import com.fintech.cuenta_service.application.usecase.support.DomainLookup;
import com.fintech.cuenta_service.domain.common.PageQuery;
import com.fintech.cuenta_service.domain.common.PageResult;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;

public class FindAllCuentasUseCaseImpl implements FindAllCuentasUseCase {

    private final CuentaRepository cuentaRepository;
    private final ClienteSnapshotRepository clienteSnapshotRepository;

    public FindAllCuentasUseCaseImpl(CuentaRepository cuentaRepository,
                                     ClienteSnapshotRepository clienteSnapshotRepository) {
        this.cuentaRepository = cuentaRepository;
        this.clienteSnapshotRepository = clienteSnapshotRepository;
    }

    @Override
    public PageResult<CuentaResponse> execute(PageQuery query) {
        return cuentaRepository.findAll(query)
                .map(cuenta -> CuentaResponseMapper.toResponse(
                        cuenta,
                        DomainLookup.findClienteOrThrow(clienteSnapshotRepository, cuenta.getClienteId())
                ));
    }
}
