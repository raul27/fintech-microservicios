package com.fintech.cuenta_service.infrastructure.persistence.adapter;

import com.fintech.cuenta_service.domain.model.ClienteSnapshot;
import com.fintech.cuenta_service.domain.ports.ClienteSnapshotRepository;
import com.fintech.cuenta_service.infrastructure.persistence.entity.ClienteSnapshotEntity;
import com.fintech.cuenta_service.infrastructure.persistence.repository.SpringDataClienteSnapshotRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ClienteSnapshotRepositoryAdapter implements ClienteSnapshotRepository {

    private final SpringDataClienteSnapshotRepository repository;

    public ClienteSnapshotRepositoryAdapter(SpringDataClienteSnapshotRepository repository) {
        this.repository = repository;
    }

    @Override
    public ClienteSnapshot save(ClienteSnapshot clienteSnapshot) {
        return toDomain(repository.save(toEntity(clienteSnapshot)));
    }

    @Override
    public Optional<ClienteSnapshot> findById(Long clienteId) {
        return repository.findById(clienteId).map(this::toDomain);
    }

    @Override
    public Optional<ClienteSnapshot> findByIdentificacion(String identificacion) {
        return repository.findByIdentificacion(identificacion).map(this::toDomain);
    }

    @Override
    public void deleteById(Long clienteId) {
        repository.deleteById(clienteId);
    }

    private ClienteSnapshotEntity toEntity(ClienteSnapshot clienteSnapshot) {
        return ClienteSnapshotEntity.builder()
                .clienteId(clienteSnapshot.getClienteId())
                .nombre(clienteSnapshot.getNombre())
                .identificacion(clienteSnapshot.getIdentificacion())
                .estado(clienteSnapshot.isEstado())
                .build();
    }

    private ClienteSnapshot toDomain(ClienteSnapshotEntity entity) {
        return new ClienteSnapshot(
                entity.getClienteId(),
                entity.getNombre(),
                entity.getIdentificacion(),
                entity.isEstado()
        );
    }
}
