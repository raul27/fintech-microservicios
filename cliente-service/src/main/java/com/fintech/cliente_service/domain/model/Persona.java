package com.fintech.cliente_service.domain.model;

import java.util.Objects;

/**
 * Clase base de dominio con los datos comunes de una persona. Valida sus campos
 * obligatorios en construccion, garantizando que ninguna instancia exista en un
 * estado invalido. Es inmutable.
 */
public class Persona {

    private final String nombre;
    private final String genero;
    private final Integer edad;
    private final String identificacion;
    private final String direccion;
    private final String telefono;

    public Persona(String nombre, String genero, Integer edad, String identificacion, String direccion, String telefono) {
        this.nombre = require(nombre, "nombre");
        this.genero = require(genero, "genero");
        this.edad = Objects.requireNonNull(edad, "edad es obligatorio");
        this.identificacion = require(identificacion, "identificacion");
        this.direccion = require(direccion, "direccion");
        this.telefono = require(telefono, "telefono");
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public Integer getEdad() {
        return edad;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    /**
     * Valida que un campo de texto no sea nulo ni vacio y lo normaliza recortando
     * espacios. Util para hacer cumplir invariantes en los constructores del dominio.
     *
     * @param value valor a validar
     * @param field nombre del campo, usado en el mensaje de error
     * @return el valor recortado
     * @throws IllegalArgumentException si el valor es nulo o esta en blanco
     */
    protected static String require(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " es obligatorio");
        }
        return value.trim();
    }
}
