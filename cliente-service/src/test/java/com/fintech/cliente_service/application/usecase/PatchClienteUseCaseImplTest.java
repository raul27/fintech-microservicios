package com.fintech.cliente_service.application.usecase;

import com.fintech.cliente_service.application.dto.ClientePatchRequest;
import com.fintech.cliente_service.application.dto.ClienteResponse;
import com.fintech.cliente_service.domain.exception.ResourceNotFoundException;
import com.fintech.cliente_service.domain.model.Cliente;
import com.fintech.cliente_service.domain.ports.ClienteEventPublisher;
import com.fintech.cliente_service.domain.ports.ClienteRepository;
import com.fintech.cliente_service.domain.ports.PasswordHasher;
import com.fintech.cliente_service.domain.ports.TransactionRunner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PatchClienteUseCaseImplTest {

    @Mock private ClienteRepository clienteRepository;
    @Mock private ClienteEventPublisher clienteEventPublisher;
    @Mock private PasswordHasher passwordHasher;
    @Mock private TransactionRunner transactionRunner;

    @Captor private ArgumentCaptor<Cliente> clienteCaptor;

    private PatchClienteUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new PatchClienteUseCaseImpl(clienteRepository, clienteEventPublisher, passwordHasher, transactionRunner);
    }

    private Cliente existente() {
        return new Cliente(1L, "Jose Lema", "Masculino", 30, "0102030405",
                "Otavalo sn y principal", "098254785", "$2a$10$old", true);
    }

    private void runTransactionalSupplier() {
        when(transactionRunner.execute(any(Supplier.class)))
                .thenAnswer(inv -> ((Supplier<?>) inv.getArgument(0)).get());
    }

    @Test
    void shouldUpdateOnlyProvidedFieldsAndKeepTheRest() {
        runTransactionalSupplier();
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(existente()));
        when(clienteRepository.save(any(Cliente.class))).thenAnswer(inv -> inv.getArgument(0));

        ClientePatchRequest patch = new ClientePatchRequest(null, null, null, null,
                "Nueva direccion 123", null, null, false);

        ClienteResponse response = useCase.execute(1L, patch);

        verify(clienteRepository).save(clienteCaptor.capture());
        Cliente saved = clienteCaptor.getValue();
        assertEquals("Jose Lema", saved.getNombre());
        assertEquals("Nueva direccion 123", saved.getDireccion());
        assertEquals(false, saved.isEstado());
        assertEquals("$2a$10$old", saved.getContrasenaHash());
        verify(clienteEventPublisher).publishUpdated(any(Cliente.class));
        verifyNoInteractions(passwordHasher);
        assertEquals("Nueva direccion 123", response.direccion());
    }

    @Test
    void shouldRehashPasswordOnlyWhenProvided() {
        runTransactionalSupplier();
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(existente()));
        when(clienteRepository.save(any(Cliente.class))).thenAnswer(inv -> inv.getArgument(0));
        when(passwordHasher.hash("nuevaClave")).thenReturn("$2a$10$new");

        ClientePatchRequest patch = new ClientePatchRequest(null, null, null, null,
                null, null, "nuevaClave", null);

        useCase.execute(1L, patch);

        verify(clienteRepository).save(clienteCaptor.capture());
        assertEquals("$2a$10$new", clienteCaptor.getValue().getContrasenaHash());
    }

    @Test
    void shouldThrowWhenClienteDoesNotExist() {
        runTransactionalSupplier();
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        ClientePatchRequest patch = new ClientePatchRequest("X", null, null, null, null, null, null, null);

        assertThrows(ResourceNotFoundException.class, () -> useCase.execute(99L, patch));
        verify(clienteRepository, never()).save(any());
    }
}
