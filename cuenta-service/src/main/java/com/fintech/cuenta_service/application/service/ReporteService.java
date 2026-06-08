package com.fintech.cuenta_service.application.service;

import com.fintech.cuenta_service.application.dto.ReporteEstadoCuentaResponse;
import com.fintech.cuenta_service.domain.exception.ResourceNotFoundException;
import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import com.fintech.cuenta_service.domain.model.Cuenta;
import com.fintech.cuenta_service.domain.model.Movimiento;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;
import com.fintech.cuenta_service.domain.ports.MovimientoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReporteService {

    private static final Comparator<ReporteEstadoCuentaResponse> BY_FECHA_DESC =
            Comparator.comparing(ReporteEstadoCuentaResponse::fecha).reversed();

    private final ClienteSnapshotRepository clienteSnapshotRepository;
    private final CuentaRepository cuentaRepository;
    private final MovimientoRepository movimientoRepository;

    public ReporteService(ClienteSnapshotRepository clienteSnapshotRepository,
                          CuentaRepository cuentaRepository,
                          MovimientoRepository movimientoRepository) {
        this.clienteSnapshotRepository = clienteSnapshotRepository;
        this.cuentaRepository = cuentaRepository;
        this.movimientoRepository = movimientoRepository;
    }

    public List<ReporteEstadoCuentaResponse> generar(LocalDate fechaInicio, LocalDate fechaFin, String clienteIdentificacion) {
        ClienteSnapshot cliente = findCliente(clienteIdentificacion);
        return cuentaRepository.findByClienteId(cliente.getClienteId()).stream()
                .flatMap(cuenta -> findMovimientos(cuenta, fechaInicio, fechaFin).stream()
                        .map(movimiento -> toReporteLinea(cliente, cuenta, movimiento)))
                .sorted(BY_FECHA_DESC)
                .toList();
    }

    private ClienteSnapshot findCliente(String clienteIdentificacion) {
        return clienteSnapshotRepository.findByIdentificacion(clienteIdentificacion)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado para reporte: " + clienteIdentificacion));
    }

    private List<Movimiento> findMovimientos(Cuenta cuenta, LocalDate fechaInicio, LocalDate fechaFin) {
        return movimientoRepository.findByCuentaIdAndFechaBetween(
                cuenta.getCuentaId(),
                fechaInicio,
                fechaFin
        );
    }

    private ReporteEstadoCuentaResponse toReporteLinea(ClienteSnapshot cliente, Cuenta cuenta, Movimiento movimiento) {
        return new ReporteEstadoCuentaResponse(
                movimiento.getFecha(),
                cliente.getNombre(),
                cuenta.getNumeroCuenta(),
                cuenta.getTipoCuenta(),
                cuenta.getSaldoInicial(),
                cuenta.isEstado(),
                movimiento.getValor(),
                movimiento.getSaldo()
        );
    }
}
