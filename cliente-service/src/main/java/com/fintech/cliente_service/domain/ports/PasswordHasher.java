package com.fintech.cliente_service.domain.ports;

/**
 * Puerto de salida para el cifrado de contrasenas. Aisla al dominio del algoritmo
 * concreto (p. ej. BCrypt), que se implementa en la capa de infraestructura.
 */
public interface PasswordHasher {

    /**
     * Calcula el hash de una contrasena en texto plano.
     *
     * @param rawPassword contrasena en texto plano
     * @return representacion cifrada apta para almacenar
     */
    String hash(String rawPassword);
}
