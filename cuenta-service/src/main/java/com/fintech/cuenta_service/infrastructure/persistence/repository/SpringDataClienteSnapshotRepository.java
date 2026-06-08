package com.fintech.cuenta_service.infrastructure.persistence.repository;

import com.fintech.cuenta_service.infrastructure.persistence.entity.ClienteSnapshotEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataClienteSnapshotRepository extends JpaRepository<ClienteSnapshotEntity, Long> {
    Optional<ClienteSnapshotEntity> findByIdentificacion(String identificacion);
}
