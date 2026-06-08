    CREATE DATABASE cliente_db;
    CREATE DATABASE cuenta_db;

    \connect cliente_db;

    -- Tabla raiz de la jerarquia (herencia JOINED): datos comunes de toda persona.
    CREATE TABLE persona (
        persona_id BIGSERIAL PRIMARY KEY,
        nombre VARCHAR(150) NOT NULL,
        genero VARCHAR(30) NOT NULL,
        edad INTEGER NOT NULL,
        identificacion VARCHAR(50) NOT NULL UNIQUE,
        direccion VARCHAR(255) NOT NULL,
        telefono VARCHAR(50) NOT NULL
    );

    -- Subtipo cliente: su PK es a la vez FK hacia persona.persona_id.
    CREATE TABLE clientes (
        cliente_id BIGINT PRIMARY KEY REFERENCES persona(persona_id),
        contrasena_hash VARCHAR(100) NOT NULL,
        estado BOOLEAN NOT NULL
    );

    INSERT INTO persona (persona_id, nombre, genero, edad, identificacion, direccion, telefono) VALUES
                                                                                                    (1, 'Jose Lema', 'M', 30, '0102030405', 'Otavalo sn y principal', '098254785'),
                                                                                                    (2, 'Marianela Montalvo', 'F', 28, '0203040506', 'Amazonas y NNUU', '097548965'),
                                                                                                    (3, 'Juan Osorio', 'M', 35, '0304050607', '13 junio y Equinoccial', '098874587');

    INSERT INTO clientes (cliente_id, contrasena_hash, estado) VALUES
                                                                   (1, '$2a$10$7EqJtq98hPqEX7fNZaFWoOHiG4sP7FpC18m0tHbdDg14Q6gttxyPq', true),
                                                                   (2, '$2a$10$7EqJtq98hPqEX7fNZaFWoOHiG4sP7FpC18m0tHbdDg14Q6gttxyPq', true),
                                                                   (3, '$2a$10$7EqJtq98hPqEX7fNZaFWoOHiG4sP7FpC18m0tHbdDg14Q6gttxyPq', true);

    SELECT setval('persona_persona_id_seq', 3, true);

    \connect cuenta_db;

    CREATE TABLE clientes_snapshot (
        cliente_id BIGINT PRIMARY KEY,
        nombre VARCHAR(150) NOT NULL,
        identificacion VARCHAR(50) NOT NULL UNIQUE,
        estado BOOLEAN NOT NULL
    );

    CREATE TABLE cuentas (
        cuenta_id BIGSERIAL PRIMARY KEY,
        numero_cuenta VARCHAR(20) NOT NULL UNIQUE,
        tipo_cuenta VARCHAR(20) NOT NULL,
        saldo_inicial NUMERIC(19,2) NOT NULL,
        saldo_actual NUMERIC(19,2) NOT NULL,
        estado BOOLEAN NOT NULL,
        cliente_id BIGINT NOT NULL
    );

    CREATE TABLE movimientos (
        movimiento_id BIGSERIAL PRIMARY KEY,
        fecha DATE NOT NULL,
        tipo_movimiento VARCHAR(20) NOT NULL,
        valor NUMERIC(19,2) NOT NULL,
        saldo NUMERIC(19,2) NOT NULL,
        cuenta_id BIGINT NOT NULL REFERENCES cuentas(cuenta_id)
    );

    -- Indices de apoyo a las consultas mas frecuentes.
    -- Listado de cuentas por cliente (GET /cuentas?clienteId, reportes).
    CREATE INDEX idx_cuentas_cliente_id ON cuentas(cliente_id);
    -- Estado de cuenta: filtro por cuenta y rango de fechas.
    CREATE INDEX idx_movimientos_cuenta_fecha ON movimientos(cuenta_id, fecha);

    INSERT INTO clientes_snapshot (cliente_id, nombre, identificacion, estado) VALUES
                                                                                   (1, 'Jose Lema', '0102030405', true),
                                                                                   (2, 'Marianela Montalvo', '0203040506', true),
                                                                                   (3, 'Juan Osorio', '0304050607', true);

    INSERT INTO cuentas (cuenta_id, numero_cuenta, tipo_cuenta, saldo_inicial, saldo_actual, estado, cliente_id) VALUES
                                                                                                                     (1, '478758', 'AHORROS', 2000.00, 1425.00, true, 1),
                                                                                                                     (2, '225487', 'CORRIENTE', 100.00, 700.00, true, 2),
                                                                                                                     (3, '495878', 'AHORROS', 0.00, 150.00, true, 3),
                                                                                                                     (4, '496825', 'AHORROS', 540.00, 0.00, true, 2);

    INSERT INTO movimientos (movimiento_id, fecha, tipo_movimiento, valor, saldo, cuenta_id) VALUES
                                                                                                 (1, '2022-02-10', 'RETIRO', -575.00, 1425.00, 1),
                                                                                                 (2, '2022-02-10', 'DEPOSITO', 600.00, 700.00, 2),
                                                                                                 (3, '2022-02-08', 'DEPOSITO', 150.00, 150.00, 3),
                                                                                                 (4, '2022-02-08', 'RETIRO', -540.00, 0.00, 4);

    SELECT setval('cuentas_cuenta_id_seq', 4, true);
    SELECT setval('movimientos_movimiento_id_seq', 4, true);
