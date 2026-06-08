package com.fintech.cuenta_service.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "clientes_snapshot")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class ClienteSnapshotEntity {
    @Id @Column(name = "cliente_id") private Long clienteId;
    @Column(nullable = false, length = 150) private String nombre;
    @Column(nullable = false, unique = true, length = 50) private String identificacion;
    @Column(nullable = false) private boolean estado;
}
