package com.fintech.cuenta_service.application.usecase;

import com.fintech.cuenta_service.application.dto.CuentaRequest;
import com.fintech.cuenta_service.application.dto.CuentaResponse;
import com.fintech.cuenta_service.domain.exception.DuplicateResourceException;
import com.fintech.cuenta_service.domain.exception.ResourceNotFoundException;
import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import com.fintech.cuenta_service.domain.model.Cuenta;
import com.fintech.cuenta_service.domain.model.TipoCuenta;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;
import com.fintech.cuenta_service.domain.ports.TransactionRunner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateCuentaUseCaseImplTest {

    @Mock private CuentaRepository cuentaRepository;
    @Mock private ClienteSnapshotRepository clienteSnapshotRepository;
    @Mock private TransactionRunner transactionRunner;

    private CreateCuentaUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new CreateCuentaUseCaseImpl(cuentaRepository, clienteSnapshotRepository, transactionRunner);
    }

    private CuentaRequest request() {
        return new CuentaRequest("478758", TipoCuenta.AHORROS, new BigDecimal("2000.00"), true, 1L);
    }

    private void runTransactionalSupplier() {
        when(transactionRunner.execute(any(Supplier.class)))
                .thenAnswer(inv -> ((Supplier<?>) inv.getArgument(0)).get());
    }

    @Test
    void shouldCreateCuentaWhenNumeroIsUniqueAndClienteExists() {
        runTransactionalSupplier();
        when(cuentaRepository.existsByNumeroCuenta("478758")).thenReturn(false);
        when(clienteSnapshotRepository.findById(1L))
                .thenReturn(Optional.of(new ClienteSnapshot(1L, "Jose Lema", "0102030405", true)));
        when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(inv -> inv.getArgument(0));

        CuentaResponse response = useCase.execute(request());

        assertEquals("478758", response.numeroCuenta());
        assertEquals("Jose Lema", response.clienteNombre());
        assertEquals(new BigDecimal("2000.00"), response.saldoActual());
        verify(cuentaRepository).save(any(Cuenta.class));
    }

    @Test
    void shouldRejectWhenNumeroCuentaAlreadyExists() {
        runTransactionalSupplier();
        when(cuentaRepository.existsByNumeroCuenta("478758")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> useCase.execute(request()));

        verify(cuentaRepository, never()).save(any());
    }

    @Test
    void shouldThrowWhenClienteSnapshotIsMissing() {
        runTransactionalSupplier();
        when(cuentaRepository.existsByNumeroCuenta("478758")).thenReturn(false);
        when(clienteSnapshotRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> useCase.execute(request()));

        verify(cuentaRepository, never()).save(any());
    }
}
