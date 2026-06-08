package com.fintech.cuenta_service.config;

import com.fintech.cuenta_service.application.port.in.CreateCuentaUseCase;
import com.fintech.cuenta_service.application.port.in.CreateMovimientoUseCase;
import com.fintech.cuenta_service.application.port.in.FindAllCuentasUseCase;
import com.fintech.cuenta_service.application.port.in.FindAllMovimientosUseCase;
import com.fintech.cuenta_service.application.port.in.FindCuentaByIdUseCase;
import com.fintech.cuenta_service.application.port.in.FindMovimientoByIdUseCase;
import com.fintech.cuenta_service.application.port.in.GenerateReporteUseCase;
import com.fintech.cuenta_service.application.port.in.PatchCuentaUseCase;
import com.fintech.cuenta_service.application.port.in.PatchMovimientoUseCase;
import com.fintech.cuenta_service.application.port.in.SyncClienteSnapshotUseCase;
import com.fintech.cuenta_service.application.port.in.UpdateCuentaUseCase;
import com.fintech.cuenta_service.application.port.in.UpdateMovimientoUseCase;
import com.fintech.cuenta_service.application.usecase.CreateCuentaUseCaseImpl;
import com.fintech.cuenta_service.application.usecase.CreateMovimientoUseCaseImpl;
import com.fintech.cuenta_service.application.usecase.FindAllCuentasUseCaseImpl;
import com.fintech.cuenta_service.application.usecase.FindAllMovimientosUseCaseImpl;
import com.fintech.cuenta_service.application.usecase.FindCuentaByIdUseCaseImpl;
import com.fintech.cuenta_service.application.usecase.FindMovimientoByIdUseCaseImpl;
import com.fintech.cuenta_service.application.usecase.GenerateReporteUseCaseImpl;
import com.fintech.cuenta_service.application.usecase.PatchCuentaUseCaseImpl;
import com.fintech.cuenta_service.application.usecase.PatchMovimientoUseCaseImpl;
import com.fintech.cuenta_service.application.usecase.SyncClienteSnapshotUseCaseImpl;
import com.fintech.cuenta_service.application.usecase.UpdateCuentaUseCaseImpl;
import com.fintech.cuenta_service.application.usecase.UpdateMovimientoUseCaseImpl;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.domain.ports.CuentaRepository;
import com.fintech.cuenta_service.domain.ports.MovimientoRepository;
import com.fintech.cuenta_service.domain.ports.TransactionRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    CreateCuentaUseCase createCuentaUseCase(CuentaRepository cuentaRepository,
                                            ClienteSnapshotRepository clienteSnapshotRepository,
                                            TransactionRunner transactionRunner) {
        return new CreateCuentaUseCaseImpl(cuentaRepository, clienteSnapshotRepository, transactionRunner);
    }

    @Bean
    FindCuentaByIdUseCase findCuentaByIdUseCase(CuentaRepository cuentaRepository,
                                                 ClienteSnapshotRepository clienteSnapshotRepository) {
        return new FindCuentaByIdUseCaseImpl(cuentaRepository, clienteSnapshotRepository);
    }

    @Bean
    FindAllCuentasUseCase findAllCuentasUseCase(CuentaRepository cuentaRepository,
                                                ClienteSnapshotRepository clienteSnapshotRepository) {
        return new FindAllCuentasUseCaseImpl(cuentaRepository, clienteSnapshotRepository);
    }

    @Bean
    UpdateCuentaUseCase updateCuentaUseCase(CuentaRepository cuentaRepository,
                                            ClienteSnapshotRepository clienteSnapshotRepository,
                                            TransactionRunner transactionRunner) {
        return new UpdateCuentaUseCaseImpl(cuentaRepository, clienteSnapshotRepository, transactionRunner);
    }

    @Bean
    PatchCuentaUseCase patchCuentaUseCase(CuentaRepository cuentaRepository,
                                          ClienteSnapshotRepository clienteSnapshotRepository,
                                          TransactionRunner transactionRunner) {
        return new PatchCuentaUseCaseImpl(cuentaRepository, clienteSnapshotRepository, transactionRunner);
    }

    @Bean
    CreateMovimientoUseCase createMovimientoUseCase(MovimientoRepository movimientoRepository,
                                                    CuentaRepository cuentaRepository,
                                                    TransactionRunner transactionRunner) {
        return new CreateMovimientoUseCaseImpl(movimientoRepository, cuentaRepository, transactionRunner);
    }

    @Bean
    UpdateMovimientoUseCase updateMovimientoUseCase(MovimientoRepository movimientoRepository,
                                                    TransactionRunner transactionRunner) {
        return new UpdateMovimientoUseCaseImpl(movimientoRepository, transactionRunner);
    }

    @Bean
    PatchMovimientoUseCase patchMovimientoUseCase(MovimientoRepository movimientoRepository,
                                                  TransactionRunner transactionRunner) {
        return new PatchMovimientoUseCaseImpl(movimientoRepository, transactionRunner);
    }

    @Bean
    FindMovimientoByIdUseCase findMovimientoByIdUseCase(MovimientoRepository movimientoRepository) {
        return new FindMovimientoByIdUseCaseImpl(movimientoRepository);
    }

    @Bean
    FindAllMovimientosUseCase findAllMovimientosUseCase(MovimientoRepository movimientoRepository) {
        return new FindAllMovimientosUseCaseImpl(movimientoRepository);
    }

    @Bean
    SyncClienteSnapshotUseCase syncClienteSnapshotUseCase(ClienteSnapshotRepository clienteSnapshotRepository,
                                                         TransactionRunner transactionRunner) {
        return new SyncClienteSnapshotUseCaseImpl(clienteSnapshotRepository, transactionRunner);
    }

    @Bean
    GenerateReporteUseCase generateReporteUseCase(ClienteSnapshotRepository clienteSnapshotRepository,
                                                  CuentaRepository cuentaRepository,
                                                  MovimientoRepository movimientoRepository) {
        return new GenerateReporteUseCaseImpl(clienteSnapshotRepository, cuentaRepository, movimientoRepository);
    }
}
