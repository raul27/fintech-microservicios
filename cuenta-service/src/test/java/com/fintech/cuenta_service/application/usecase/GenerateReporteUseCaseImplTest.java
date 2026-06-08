package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.ReporteEstadoCuentaResult;
import com.fintech.cuenta_service.domain.exception.ResourceNotFoundException;
import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import com.fintech.cuenta_service.domain.model.Cuenta;
import com.fintech.cuenta_service.domain.model.Movimiento;
import com.fintech.cuenta_service.domain.model.TipoCuenta;
import com.fintech.cuenta_service.domain.model.TipoMovimiento;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;
import com.fintech.cuenta_service.domain.ports.MovimientoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GenerateReporteUseCaseImplTest {

    @Mock private ClienteSnapshotRepository clienteSnapshotRepository;
    @Mock private CuentaRepository cuentaRepository;
    @Mock private MovimientoRepository movimientoRepository;

    private GenerateReporteUseCaseImpl useCase;

    private final LocalDate inicio = LocalDate.parse("2026-01-01");
    private final LocalDate fin = LocalDate.parse("2026-01-31");

    @BeforeEach
    void setUp() {
        useCase = new GenerateReporteUseCaseImpl(clienteSnapshotRepository, cuentaRepository, movimientoRepository);
    }

    @Test
    void shouldBuildReportLinesSortedByFechaDesc() {
        ClienteSnapshot cliente = new ClienteSnapshot(1L, "Jose Lema", "0102030405", true);
        Cuenta cuenta = new Cuenta(10L, "478758", TipoCuenta.AHORROS,
                new BigDecimal("2000.00"), new BigDecimal("1425.00"), true, 1L);

        Movimiento masAntiguo = new Movimiento(1L, LocalDate.parse("2026-01-10"),
                TipoMovimiento.DEPOSITO, new BigDecimal("100.00"), new BigDecimal("2100.00"), 10L);
        Movimiento masReciente = new Movimiento(2L, LocalDate.parse("2026-01-20"),
                TipoMovimiento.RETIRO, new BigDecimal("-675.00"), new BigDecimal("1425.00"), 10L);

        when(clienteSnapshotRepository.findByIdentificacion("0102030405")).thenReturn(Optional.of(cliente));
        when(cuentaRepository.findByClienteId(1L)).thenReturn(List.of(cuenta));
        when(movimientoRepository.findByCuentaIdAndFechaBetween(10L, inicio, fin))
                .thenReturn(List.of(masAntiguo, masReciente));

        ReporteEstadoCuentaResult resultado = useCase.execute(inicio, fin, "0102030405");

        assertNull(resultado.mensaje());
        assertEquals(2, resultado.detalle().size());
        assertEquals(LocalDate.parse("2026-01-20"), resultado.detalle().get(0).fecha());
        assertEquals(LocalDate.parse("2026-01-10"), resultado.detalle().get(1).fecha());
        assertEquals("Jose Lema", resultado.detalle().get(0).cliente());
        assertEquals("478758", resultado.detalle().get(0).numeroCuenta());
        verify(movimientoRepository).findByCuentaIdAndFechaBetween(eq(10L), eq(inicio), eq(fin));
    }

    @Test
    void shouldThrowWhenClienteNotFound() {
        when(clienteSnapshotRepository.findByIdentificacion("9999999999")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> useCase.execute(inicio, fin, "9999999999"));

        verifyNoInteractions(cuentaRepository, movimientoRepository);
    }

    @Test
    void shouldReturnMessageWhenClienteHasNoCuentas() {
        when(clienteSnapshotRepository.findByIdentificacion("0102030405"))
                .thenReturn(Optional.of(new ClienteSnapshot(1L, "Jose Lema", "0102030405", true)));
        when(cuentaRepository.findByClienteId(anyLong())).thenReturn(List.of());

        ReporteEstadoCuentaResult resultado = useCase.execute(inicio, fin, "0102030405");

        assertEquals(0, resultado.detalle().size());
        assertNotNull(resultado.mensaje());
        assertTrue(resultado.mensaje().contains("Jose Lema"));
        verifyNoInteractions(movimientoRepository);
    }

    @Test
    void shouldReturnMessageWhenNoMovimientosInRange() {
        ClienteSnapshot cliente = new ClienteSnapshot(1L, "Jose Lema", "0102030405", true);
        Cuenta cuenta = new Cuenta(10L, "478758", TipoCuenta.AHORROS,
                new BigDecimal("2000.00"), new BigDecimal("2000.00"), true, 1L);

        when(clienteSnapshotRepository.findByIdentificacion("0102030405")).thenReturn(Optional.of(cliente));
        when(cuentaRepository.findByClienteId(1L)).thenReturn(List.of(cuenta));
        when(movimientoRepository.findByCuentaIdAndFechaBetween(10L, inicio, fin)).thenReturn(List.of());

        ReporteEstadoCuentaResult resultado = useCase.execute(inicio, fin, "0102030405");

        assertEquals(0, resultado.detalle().size());
        assertNotNull(resultado.mensaje());
    }
}
