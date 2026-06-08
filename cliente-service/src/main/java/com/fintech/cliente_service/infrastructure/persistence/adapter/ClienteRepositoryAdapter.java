package com.fintech.cliente_service.infrastructure.persistence.adapter;

import com.fintech.cliente_service.domain.common.PageQuery;
import com.fintech.cliente_service.domain.common.PageResult;
import com.fintech.cliente_service.domain.model.Cliente;
import com.fintech.cliente_service.domain.ports.ClienteRepository;
import com.fintech.cliente_service.infrastructure.persistence.entity.ClienteEntity;
import com.fintech.cliente_service.infrastructure.persistence.repository.SpringDataClienteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ClienteRepositoryAdapter implements ClienteRepository {

    private final SpringDataClienteRepository repository;

    public ClienteRepositoryAdapter(SpringDataClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    public Cliente save(Cliente cliente) {
        ClienteEntity entity = repository.save(toEntity(cliente));
        return toDomain(entity);
    }

    @Override
    public Optional<Cliente> findById(Long clienteId) {
        return repository.findById(clienteId).map(this::toDomain);
    }

    @Override
    public PageResult<Cliente> findAll(PageQuery query) {
        Page<ClienteEntity> page = repository.findAll(PageRequest.of(query.page(), query.size()));
        return new PageResult<>(
                page.getContent().stream().map(this::toDomain).toList(),
                query.page(),
                query.size(),
                page.getTotalElements()
        );
    }

    @Override
    public boolean existsByIdentificacion(String identificacion) {
        return repository.existsByIdentificacion(identificacion);
    }

    @Override
    public boolean existsByIdentificacionAndClienteIdNot(String identificacion, Long clienteId) {
        return repository.existsByIdentificacionAndIdNot(identificacion, clienteId);
    }

    @Override
    public void deleteById(Long clienteId) {
        repository.deleteById(clienteId);
    }

    private ClienteEntity toEntity(Cliente cliente) {
        return ClienteEntity.builder()
                .id(cliente.getClienteId())
                .nombre(cliente.getNombre())
                .genero(cliente.getGenero())
                .edad(cliente.getEdad())
                .identificacion(cliente.getIdentificacion())
                .direccion(cliente.getDireccion())
                .telefono(cliente.getTelefono())
                .contrasenaHash(cliente.getContrasenaHash())
                .estado(cliente.isEstado())
                .build();
    }

    private Cliente toDomain(ClienteEntity entity) {
        return new Cliente(
                entity.getId(),
                entity.getNombre(),
                entity.getGenero(),
                entity.getEdad(),
                entity.getIdentificacion(),
                entity.getDireccion(),
                entity.getTelefono(),
                entity.getContrasenaHash(),
                entity.isEstado()
        );
    }
}
