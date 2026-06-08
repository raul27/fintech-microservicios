package com.fintech.cliente_service.application.usecase;

import com.fintech.cliente_service.application.dto.ClienteRequest;
import com.fintech.cliente_service.application.dto.ClienteResponse;
import com.fintech.cliente_service.domain.exception.DuplicateResourceException;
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

import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateClienteUseCaseImplTest {

    @Mock private ClienteRepository clienteRepository;
    @Mock private ClienteEventPublisher clienteEventPublisher;
    @Mock private PasswordHasher passwordHasher;
    @Mock private TransactionRunner transactionRunner;

    @Captor private ArgumentCaptor<Cliente> clienteCaptor;

    private CreateClienteUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new CreateClienteUseCaseImpl(clienteRepository, clienteEventPublisher, passwordHasher, transactionRunner);
    }

    private ClienteRequest request() {
        return new ClienteRequest("Jose Lema", "Masculino", 30, "0102030405",
                "Otavalo sn y principal", "098254785", "1234", true);
    }

    private void runTransactionalSupplier() {
        when(transactionRunner.execute(any(Supplier.class)))
                .thenAnswer(inv -> ((Supplier<?>) inv.getArgument(0)).get());
    }

    @Test
    void shouldHashPasswordPersistAndPublishWhenIdentificacionIsUnique() {
        runTransactionalSupplier();
        when(clienteRepository.existsByIdentificacion("0102030405")).thenReturn(false);
        when(passwordHasher.hash("1234")).thenReturn("$2a$10$hash");
        when(clienteRepository.save(any(Cliente.class)))
                .thenAnswer(inv -> {
                    Cliente c = inv.getArgument(0);
                    return c.actualizar(c.getNombre(), c.getGenero(), c.getEdad(), c.getIdentificacion(),
                            c.getDireccion(), c.getTelefono(), c.getContrasenaHash(), c.isEstado());
                });

        ClienteResponse response = useCase.execute(request());

        assertEquals("Jose Lema", response.nombre());
        verify(clienteRepository).save(clienteCaptor.capture());
        assertEquals("$2a$10$hash", clienteCaptor.getValue().getContrasenaHash());
        verify(clienteEventPublisher).publishCreated(any(Cliente.class));
    }

    @Test
    void shouldRejectWhenIdentificacionAlreadyExists() {
        runTransactionalSupplier();
        when(clienteRepository.existsByIdentificacion("0102030405")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> useCase.execute(request()));

        verify(clienteRepository, never()).save(any());
        verify(clienteEventPublisher, never()).publishCreated(any());
    }
}
