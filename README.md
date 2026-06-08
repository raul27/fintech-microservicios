# Prueba Tecnica/Practica

Solucion en Java 21 y Spring Boot 3 con dos microservicios:
- `cliente-service`: administra clientes
- `cuenta-service`: administra cuentas, movimientos y reportes

## Arquitectura
- Arquitectura hexagonal (puertos y adaptadores) con capas `domain`, `application`, `infrastructure` e `interfaces`
- Proyecto Maven multi-modulo: `shared-rest`, `cliente-service` y `cuenta-service`
- Modulo compartido `shared-rest`
- Inyeccion de casos de uso mediante `@Configuration` (`UseCaseConfig`)
- Puerto `TransactionRunner` con adaptador `SpringTransactionRunner`
- Persistencia con Spring Data JPA
- Paginacion (`PageQuery` / `PageResult` / `PageResponse`)
- Mensajeria asincrona con RabbitMQ
- Patron snapshot en `cuenta-service`
- PostgreSQL (H2 en pruebas)
- Validacion con Jakarta Bean Validation
- OpenAPI/Swagger
- Manejo global de errores
- BCrypt

## Endpoints principales
- `cliente-service`: `/clientes`
- `cuenta-service`: `/cuentas`, `/movimientos`, `/reportes`

## Requisitos
- Docker y Docker Compose
- Java 21
- Maven 3.9+ si ejecutas fuera de Docker

## Levantar con Docker
```bash
docker compose up --build
```

Servicios:
- Cliente API: `http://localhost:8081`
- Cuenta API: `http://localhost:8082`

- Swagger cliente: `http://localhost:8081/swagger-ui.html`
- Swagger cuenta: `http://localhost:8082/swagger-ui.html`
- cliente-service: `http://localhost:8081/api-docs`
- cuenta-service: `http://localhost:8082/api-docs`
- RabbitMQ UI: `http://localhost:15672` (`guest` / `guest`)

## Base de datos
El archivo `BaseDatos.sql` crea:
- `cliente_db`
- `cuenta_db`
- tablas, restricciones y datos semilla
- Usuario: postgres
- contraseña: postgres

## Ejecucion local
En terminales separadas:
```bash
cd cliente-service
./mvnw spring-boot:run
```

```bash
cd cuenta-service
./mvnw spring-boot:run
```

Asegura tener PostgreSQL y RabbitMQ disponibles con la configuracion por defecto de `application.properties`.

## Pruebas

### Pruebas unitarias
```bash
cd cliente-service
./mvnw test -Dtest="!*ApplicationTests"
```

```bash
cd cuenta-service
./mvnw test -Dtest="!*ApplicationTests"
```

### Pruebas de integracion
```bash
cd cliente-service
./mvnw test -Dtest="*ApplicationTests"
```

```bash
cd cuenta-service
./mvnw test -Dtest="*ApplicationTests"
```

## Coleccion Postman
Importa `Fintech.postman_collection.json`.

## Notas de diseno
- `cuenta-service` mantiene un `clientes_snapshot` para desacoplar reportes y validaciones de la disponibilidad del servicio de clientes.
- Cuando `cliente-service` crea, actualiza o elimina clientes, publica eventos a RabbitMQ.
- `cuenta-service` consume esos eventos y sincroniza su vista local.
