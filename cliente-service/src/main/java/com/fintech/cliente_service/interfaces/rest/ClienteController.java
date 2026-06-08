package com.fintech.cliente_service.interfaces.rest;

import com.fintech.cliente_service.application.dto.ClientePatchRequest;
import com.fintech.cliente_service.application.dto.ClienteRequest;
import com.fintech.cliente_service.application.dto.ClienteResponse;
import com.fintech.cliente_service.application.port.in.CreateClienteUseCase;
import com.fintech.cliente_service.application.port.in.DeleteClienteUseCase;
import com.fintech.cliente_service.application.port.in.FindAllClientesUseCase;
import com.fintech.cliente_service.application.port.in.FindClienteByIdUseCase;
import com.fintech.cliente_service.application.port.in.PatchClienteUseCase;
import com.fintech.cliente_service.application.port.in.UpdateClienteUseCase;
import com.fintech.cliente_service.domain.common.PageQuery;
import com.fintech.cliente_service.domain.common.PageResult;
import com.fintech.shared.rest.ApiErrorResponse;
import com.fintech.shared.rest.OperationResponse;
import com.fintech.shared.rest.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Clientes", description = "Operaciones CRUD sobre clientes")
@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final CreateClienteUseCase createClienteUseCase;
    private final FindAllClientesUseCase findAllClientesUseCase;
    private final FindClienteByIdUseCase findClienteByIdUseCase;
    private final UpdateClienteUseCase updateClienteUseCase;
    private final PatchClienteUseCase patchClienteUseCase;
    private final DeleteClienteUseCase deleteClienteUseCase;

    public ClienteController(CreateClienteUseCase createClienteUseCase,
                             FindAllClientesUseCase findAllClientesUseCase,
                             FindClienteByIdUseCase findClienteByIdUseCase,
                             UpdateClienteUseCase updateClienteUseCase,
                             PatchClienteUseCase patchClienteUseCase,
                             DeleteClienteUseCase deleteClienteUseCase) {
        this.createClienteUseCase = createClienteUseCase;
        this.findAllClientesUseCase = findAllClientesUseCase;
        this.findClienteByIdUseCase = findClienteByIdUseCase;
        this.updateClienteUseCase = updateClienteUseCase;
        this.patchClienteUseCase = patchClienteUseCase;
        this.deleteClienteUseCase = deleteClienteUseCase;
    }

    @Operation(summary = "Crear cliente",
            description = "Registra un nuevo cliente y publica el evento de creacion hacia el cuenta-service.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Cliente creado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada invalidos",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "La identificacion ya existe",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OperationResponse<ClienteResponse> create(@Valid @RequestBody ClienteRequest request) {
        return OperationResponse.of("Cliente creado correctamente", createClienteUseCase.execute(request));
    }

    @Operation(summary = "Listar clientes",
            description = "Devuelve los clientes registrados de forma paginada.")
    @ApiResponse(responseCode = "200", description = "Pagina de clientes")
    @GetMapping
    public PageResponse<ClienteResponse> findAll(
            @Parameter(description = "Numero de pagina (base 0)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Tamano de pagina (max 100)", example = "20")
            @RequestParam(defaultValue = "20") int size) {
        PageResult<ClienteResponse> result = findAllClientesUseCase.execute(new PageQuery(page, size));
        return PageResponse.of(result.content(), result.page(), result.size(), result.totalElements());
    }

    @Operation(summary = "Obtener cliente por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{clienteId}")
    public ClienteResponse findById(
            @Parameter(description = "Identificador del cliente", example = "1") @PathVariable Long clienteId) {
        return findClienteByIdUseCase.execute(clienteId);
    }

    @Operation(summary = "Actualizar cliente",
            description = "Actualiza los datos de un cliente existente y publica el evento de actualizacion.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente actualiz  ado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada invalidos",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "La identificacion ya pertenece a otro cliente",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/{clienteId}")
    public OperationResponse<ClienteResponse> update(
            @Parameter(description = "Identificador del cliente", example = "1") @PathVariable Long clienteId,
            @Valid @RequestBody ClienteRequest request) {
        return OperationResponse.of("Cliente actualizado correctamente",
                updateClienteUseCase.execute(clienteId, request));
    }

    @Operation(summary = "Actualizar parcialmente un cliente",
            description = "Actualiza solo los campos enviados (no nulos) de un cliente y publica el evento "
                    + "de actualizacion. Los campos omitidos conservan su valor actual.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente actualizado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada invalidos",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "La identificacion ya pertenece a otro cliente",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PatchMapping("/{clienteId}")
    public OperationResponse<ClienteResponse> patch(
            @Parameter(description = "Identificador del cliente", example = "1") @PathVariable Long clienteId,
            @Valid @RequestBody ClientePatchRequest request) {
        return OperationResponse.of("Cliente actualizado correctamente",
                patchClienteUseCase.execute(clienteId, request));
    }

    @Operation(summary = "Eliminar cliente",
            description = "Elimina un cliente y publica el evento de eliminacion hacia el cuenta-service.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente eliminado"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @DeleteMapping("/{clienteId}")
    public OperationResponse<Void> delete(
            @Parameter(description = "Identificador del cliente", example = "1") @PathVariable Long clienteId) {
        deleteClienteUseCase.execute(clienteId);
        return OperationResponse.of("Cliente eliminado correctamente");
    }
}
