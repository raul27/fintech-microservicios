package com.fintech.cuenta_service.application.usecase.support;

import com.fintech.cuenta_service.domain.exception.ResourceNotFoundException;
import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import com.fintech.cuenta_service.domain.model.Cuenta;
import com.fintech.cuenta_service.domain.model.Movimiento;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;
import com.fintech.cuenta_service.domain.ports.MovimientoRepository;

public final class DomainLookup {

    private DomainLookup() {
    }

    public static Cuenta findCuentaOrThrow(CuentaRepository cuentaRepository, Long cuentaId) {
        return cuentaRepository.findById(cuentaId)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada con id " + cuentaId));
    }

    public static ClienteSnapshot findClienteOrThrow(ClienteSnapshotRepository clienteSnapshotRepository, Long clienteId) {
        return clienteSnapshotRepository.findById(clienteId)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no sincronizado con id " + clienteId));
    }

    public static ClienteSnapshot findClienteByIdentificacionOrThrow(ClienteSnapshotRepository clienteSnapshotRepository, String identificacion) {
        return clienteSnapshotRepository.findByIdentificacion(identificacion)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado para reporte: " + identificacion));
    }

    public static Movimiento findMovimientoOrThrow(MovimientoRepository movimientoRepository, Long movimientoId) {
        return movimientoRepository.findById(movimientoId)
                .orElseThrow(() -> new ResourceNotFoundException("Movimiento no encontrado con id " + movimientoId));
    }
}
