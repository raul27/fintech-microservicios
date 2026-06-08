package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.MovimientoRequest;
import com.fintech.cuenta_service.application.dto.MovimientoResponse;
import com.fintech.cuenta_service.domain.exception.DomainException;
import com.fintech.cuenta_service.domain.exception.ResourceNotFoundException;
import com.fintech.cuenta_service.domain.model.Cuenta;
import com.fintech.cuenta_service.domain.model.Movimiento;
import com.fintech.cuenta_service.domain.model.TipoCuenta;
import com.fintech.cuenta_service.domain.model.TipoMovimiento;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;
import com.fintech.cuenta_service.domain.ports.MovimientoRepository;
import com.fintech.cuenta_service.domain.ports.TransactionRunner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateMovimientoUseCaseImplTest {

    @Mock private MovimientoRepository movimientoRepository;
    @Mock private CuentaRepository cuentaRepository;
    @Mock private TransactionRunner transactionRunner;

    @Captor private ArgumentCaptor<Cuenta> cuentaCaptor;

    private CreateMovimientoUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new CreateMovimientoUseCaseImpl(movimientoRepository, cuentaRepository, transactionRunner);
    }

    private Cuenta cuentaActiva(BigDecimal saldo) {
        return new Cuenta(1L, "478758", TipoCuenta.AHORROS, new BigDecimal("2000.00"), saldo, true, 1L);
    }

    private void runTransactionalSupplier() {
        when(transactionRunner.execute(any(Supplier.class)))
                .thenAnswer(inv -> ((Supplier<?>) inv.getArgument(0)).get());
    }

    @Test
    void shouldApplyDepositUpdateBalanceAndPersistBoth() {
        runTransactionalSupplier();
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuentaActiva(new BigDecimal("1000.00"))));
        when(movimientoRepository.save(any(Movimiento.class))).thenAnswer(inv -> inv.getArgument(0));

        MovimientoResponse response = useCase.execute(
                new MovimientoRequest(1L, LocalDate.parse("2026-01-15"), new BigDecimal("500.00")));

        assertEquals(TipoMovimiento.DEPOSITO, response.tipoMovimiento());
        assertEquals(new BigDecimal("1500.00"), response.saldo());

        verify(cuentaRepository).save(cuentaCaptor.capture());
        assertEquals(new BigDecimal("1500.00"), cuentaCaptor.getValue().getSaldoActual());
        verify(movimientoRepository).save(any(Movimiento.class));
    }

    @Test
    void shouldRegisterWithdrawalAsNegativeMovement() {
        runTransactionalSupplier();
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuentaActiva(new BigDecimal("1000.00"))));
        when(movimientoRepository.save(any(Movimiento.class))).thenAnswer(inv -> inv.getArgument(0));

        MovimientoResponse response = useCase.execute(
                new MovimientoRequest(1L, LocalDate.parse("2026-01-15"), new BigDecimal("-575.00")));

        assertEquals(TipoMovimiento.RETIRO, response.tipoMovimiento());
        assertEquals(new BigDecimal("425.00"), response.saldo());
    }

    @Test
    void shouldRejectWhenBalanceIsInsufficient() {
        runTransactionalSupplier();
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuentaActiva(new BigDecimal("100.00"))));

        assertThrows(DomainException.class, () -> useCase.execute(
                new MovimientoRequest(1L, LocalDate.parse("2026-01-15"), new BigDecimal("-500.00"))));

        verify(movimientoRepository, never()).save(any());
        verify(cuentaRepository, never()).save(any());
    }

    @Test
    void shouldThrowWhenCuentaDoesNotExist() {
        runTransactionalSupplier();
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> useCase.execute(
                new MovimientoRequest(99L, LocalDate.parse("2026-01-15"), new BigDecimal("10.00"))));
    }
}
