package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.ReporteEstadoCuentaResponse;
import com.fintech.cuenta_service.application.dto.ReporteEstadoCuentaResult;
import com.fintech.cuenta_service.application.port.in.GenerateReporteUseCase;
import com.fintech.cuenta_service.application.usecase.support.DomainLookup;
import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import com.fintech.cuenta_service.domain.model.Cuenta;
import com.fintech.cuenta_service.domain.model.Movimiento;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;
import com.fintech.cuenta_service.domain.ports.MovimientoRepository;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

public class GenerateReporteUseCaseImpl implements GenerateReporteUseCase {

    private static final Comparator<ReporteEstadoCuentaResponse> BY_FECHA_DESC =
            Comparator.comparing(ReporteEstadoCuentaResponse::fecha).reversed();

    private final ClienteSnapshotRepository clienteSnapshotRepository;
    private final CuentaRepository cuentaRepository;
    private final MovimientoRepository movimientoRepository;

    public GenerateReporteUseCaseImpl(ClienteSnapshotRepository clienteSnapshotRepository,
                                      CuentaRepository cuentaRepository,
                                      MovimientoRepository movimientoRepository) {
        this.clienteSnapshotRepository = clienteSnapshotRepository;
        this.cuentaRepository = cuentaRepository;
        this.movimientoRepository = movimientoRepository;
    }

    @Override
    public ReporteEstadoCuentaResult execute(LocalDate fechaInicio, LocalDate fechaFin, String clienteIdentificacion) {
        ClienteSnapshot cliente = DomainLookup.findClienteByIdentificacionOrThrow(clienteSnapshotRepository, clienteIdentificacion);
        List<ReporteEstadoCuentaResponse> detalle = cuentaRepository.findByClienteId(cliente.getClienteId()).stream()
                .flatMap(cuenta -> findMovimientos(cuenta, fechaInicio, fechaFin).stream()
                        .map(movimiento -> toReporteLinea(cliente, cuenta, movimiento)))
                .sorted(BY_FECHA_DESC)
                .toList();

        if (detalle.isEmpty()) {
            String mensaje = String.format(
                    "No se encontraron movimientos para el cliente '%s' entre %s y %s",
                    cliente.getNombre(), fechaInicio, fechaFin);
            return new ReporteEstadoCuentaResult(mensaje, detalle);
        }
        return new ReporteEstadoCuentaResult(null, detalle);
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
