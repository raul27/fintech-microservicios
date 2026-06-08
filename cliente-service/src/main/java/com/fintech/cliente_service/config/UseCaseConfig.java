package com.fintech.cliente_service.config;

import com.fintech.cliente_service.application.port.in.CreateClienteUseCase;
import com.fintech.cliente_service.application.port.in.DeleteClienteUseCase;
import com.fintech.cliente_service.application.port.in.FindAllClientesUseCase;
import com.fintech.cliente_service.application.port.in.FindClienteByIdUseCase;
import com.fintech.cliente_service.application.port.in.PatchClienteUseCase;
import com.fintech.cliente_service.application.port.in.UpdateClienteUseCase;
import com.fintech.cliente_service.application.usecase.CreateClienteUseCaseImpl;
import com.fintech.cliente_service.application.usecase.DeleteClienteUseCaseImpl;
import com.fintech.cliente_service.application.usecase.FindAllClientesUseCaseImpl;
import com.fintech.cliente_service.application.usecase.FindClienteByIdUseCaseImpl;
import com.fintech.cliente_service.application.usecase.PatchClienteUseCaseImpl;
import com.fintech.cliente_service.application.usecase.UpdateClienteUseCaseImpl;
import com.fintech.cliente_service.domain.ports.ClienteEventPublisher;
import com.fintech.cliente_service.domain.ports.ClienteRepository;
import com.fintech.cliente_service.domain.ports.PasswordHasher;
import com.fintech.cliente_service.domain.ports.TransactionRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    CreateClienteUseCase createClienteUseCase(ClienteRepository clienteRepository,
                                              ClienteEventPublisher clienteEventPublisher,
                                              PasswordHasher passwordHasher,
                                              TransactionRunner transactionRunner) {
        return new CreateClienteUseCaseImpl(clienteRepository, clienteEventPublisher, passwordHasher, transactionRunner);
    }

    @Bean
    FindClienteByIdUseCase findClienteByIdUseCase(ClienteRepository clienteRepository) {
        return new FindClienteByIdUseCaseImpl(clienteRepository);
    }

    @Bean
    FindAllClientesUseCase findAllClientesUseCase(ClienteRepository clienteRepository) {
        return new FindAllClientesUseCaseImpl(clienteRepository);
    }

    @Bean
    UpdateClienteUseCase updateClienteUseCase(ClienteRepository clienteRepository,
                                              ClienteEventPublisher clienteEventPublisher,
                                              PasswordHasher passwordHasher,
                                              TransactionRunner transactionRunner) {
        return new UpdateClienteUseCaseImpl(clienteRepository, clienteEventPublisher, passwordHasher, transactionRunner);
    }

    @Bean
    PatchClienteUseCase patchClienteUseCase(ClienteRepository clienteRepository,
                                            ClienteEventPublisher clienteEventPublisher,
                                            PasswordHasher passwordHasher,
                                            TransactionRunner transactionRunner) {
        return new PatchClienteUseCaseImpl(clienteRepository, clienteEventPublisher, passwordHasher, transactionRunner);
    }

    @Bean
    DeleteClienteUseCase deleteClienteUseCase(ClienteRepository clienteRepository,
                                              ClienteEventPublisher clienteEventPublisher,
                                              TransactionRunner transactionRunner) {
        return new DeleteClienteUseCaseImpl(clienteRepository, clienteEventPublisher, transactionRunner);
    }
}
