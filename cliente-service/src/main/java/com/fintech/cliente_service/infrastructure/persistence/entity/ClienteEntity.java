package com.fintech.cliente_service.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * Subtipo de {@link PersonaEntity}. Sus atributos propios viven en la tabla
 * {@code clientes}, cuya PK ({@code cliente_id}) es a la vez FK hacia
 * {@code persona.persona_id} (estrategia JOINED).
 */
@Entity
@Table(name = "clientes")
@PrimaryKeyJoinColumn(name = "cliente_id")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class ClienteEntity extends PersonaEntity {

    @Column(name = "contrasena_hash", nullable = false, length = 100)
    private String contrasenaHash;

    @Column(nullable = false)
    private boolean estado;
}
