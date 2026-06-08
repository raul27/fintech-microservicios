package com.fintech.cliente_service.application.usecase;

import com.fintech.cliente_service.domain.exception.ResourceNotFoundException;
import com.fintech.cliente_service.domain.model.Cliente;
import com.fintech.cliente_service.domain.ports.ClienteEventPublisher;
import com.fintech.cliente_service.domain.ports.ClienteRepository;
import com.fintech.cliente_service.domain.ports.TransactionRunner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeleteClienteUseCaseImplTest {

    @Mock private ClienteRepository clienteRepository;
    @Mock private ClienteEventPublisher clienteEventPublisher;
    @Mock private TransactionRunner transactionRunner;

    private DeleteClienteUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new DeleteClienteUseCaseImpl(clienteRepository, clienteEventPublisher, transactionRunner);
    }

    private void runTransactionalRunnable() {
        doAnswer(inv -> {
            ((Runnable) inv.getArgument(0)).run();
            return null;
        }).when(transactionRunner).execute(any(Runnable.class));
    }

    private Cliente existente() {
        return new Cliente(1L, "Jose Lema", "Masculino", 30, "0102030405",
                "Otavalo", "098254785", "$2a$10$hash", true);
    }

    @Test
    void shouldDeleteAndPublishEventWhenClienteExists() {
        runTransactionalRunnable();
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(existente()));

        useCase.execute(1L);

        verify(clienteRepository).deleteById(1L);
        verify(clienteEventPublisher).publishDeleted(any(Cliente.class));
    }

    @Test
    void shouldThrowWhenClienteDoesNotExist() {
        runTransactionalRunnable();
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> useCase.execute(99L));

        verify(clienteRepository, never()).deleteById(any());
        verify(clienteEventPublisher, never()).publishDeleted(any());
    }
}
