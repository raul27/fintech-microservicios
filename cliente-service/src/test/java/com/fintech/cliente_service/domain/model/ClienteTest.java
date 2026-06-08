package com.fintech.cliente_service.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ClienteTest {

    @Test
    void shouldCreateClienteWithValidData() {
        Cliente cliente = new Cliente(1L, "Jose Lema", "M", 30, "123", "Otavalo", "098", "$2a$10$hash", true);

        assertEquals(1L, cliente.getClienteId());
        assertEquals("Jose Lema", cliente.getNombre());
        assertEquals("123", cliente.getIdentificacion());
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class, () ->
                new Cliente(1L, " ", "M", 30, "123", "Otavalo", "098", "$2a$10$hash", true));
    }

    @Test
    void shouldRejectNullPasswordHash() {
        assertThrows(IllegalArgumentException.class, () ->
                new Cliente(1L, "Jose Lema", "M", 30, "123", "Otavalo", "098", null, true));
    }

    @Test
    void shouldRejectNullEdad() {
        assertThrows(NullPointerException.class, () ->
                new Cliente(1L, "Jose Lema", "M", null, "123", "Otavalo", "098", "$2a$10$hash", true));
    }

    @Test
    void nuevoShouldCreateClienteWithoutIdentity() {
        Cliente cliente = Cliente.nuevo("Marianela Montalvo", "F", 28, "456",
                "Amazonas y NNUU", "097548965", "$2a$10$hash", true);

        assertEquals(null, cliente.getClienteId());
        assertEquals("Marianela Montalvo", cliente.getNombre());
        assertEquals(true, cliente.isEstado());
    }

    @Test
    void actualizarShouldReturnNewInstancePreservingId() {
        Cliente original = new Cliente(5L, "Juan Osorio", "M", 40, "789",
                "13 junio y Equinoccial", "098874587", "$2a$10$hash", true);

        Cliente actualizado = original.actualizar("Juan Osorio", "M", 41, "789",
                "Nueva direccion", "098874587", "$2a$10$hash", false);

        assertEquals(5L, actualizado.getClienteId());
        assertEquals(41, actualizado.getEdad());
        assertEquals("Nueva direccion", actualizado.getDireccion());
        assertEquals(false, actualizado.isEstado());
    }
}
