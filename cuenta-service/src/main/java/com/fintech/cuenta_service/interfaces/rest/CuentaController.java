package com.fintech.cuenta_service.interfaces.rest;

import com.fintech.cuenta_service.application.dto.CuentaPatchRequest;
import com.fintech.cuenta_service.application.dto.CuentaRequest;
import com.fintech.cuenta_service.application.dto.CuentaResponse;
import com.fintech.cuenta_service.application.port.in.CreateCuentaUseCase;
import com.fintech.cuenta_service.application.port.in.FindAllCuentasUseCase;
import com.fintech.cuenta_service.application.port.in.FindCuentaByIdUseCase;
import com.fintech.cuenta_service.application.port.in.PatchCuentaUseCase;
import com.fintech.cuenta_service.application.port.in.UpdateCuentaUseCase;
import com.fintech.cuenta_service.domain.common.PageQuery;
import com.fintech.cuenta_service.domain.common.PageResult;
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

@Tag(name = "Cuentas", description = "Gestion de cuentas bancarias")
@RestController
@RequestMapping("/cuentas")
public class CuentaController {

    private final CreateCuentaUseCase createCuentaUseCase;
    private final FindAllCuentasUseCase findAllCuentasUseCase;
    private final FindCuentaByIdUseCase findCuentaByIdUseCase;
    private final UpdateCuentaUseCase updateCuentaUseCase;
    private final PatchCuentaUseCase patchCuentaUseCase;

    public CuentaController(CreateCuentaUseCase createCuentaUseCase,
                            FindAllCuentasUseCase findAllCuentasUseCase,
                            FindCuentaByIdUseCase findCuentaByIdUseCase,
                            UpdateCuentaUseCase updateCuentaUseCase,
                            PatchCuentaUseCase patchCuentaUseCase) {
        this.createCuentaUseCase = createCuentaUseCase;
        this.findAllCuentasUseCase = findAllCuentasUseCase;
        this.findCuentaByIdUseCase = findCuentaByIdUseCase;
        this.updateCuentaUseCase = updateCuentaUseCase;
        this.patchCuentaUseCase = patchCuentaUseCase;
    }

    @Operation(summary = "Crear cuenta",
            description = "Registra una nueva cuenta para un cliente existente. El saldo actual se inicializa "
                    + "con el saldo inicial indicado.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Cuenta creada"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada invalidos",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "El cliente asociado no existe",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "El numero de cuenta ya existe",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OperationResponse<CuentaResponse> create(@Valid @RequestBody CuentaRequest request) {
        return OperationResponse.of("Cuenta creada correctamente", createCuentaUseCase.execute(request));
    }

    @Operation(summary = "Listar cuentas",
            description = "Devuelve las cuentas registradas de forma paginada.")
    @ApiResponse(responseCode = "200", description = "Pagina de cuentas")
    @GetMapping
    public PageResponse<CuentaResponse> findAll(
            @Parameter(description = "Numero de pagina (base 0)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Tamano de pagina (max 100)", example = "20")
            @RequestParam(defaultValue = "20") int size) {
        PageResult<CuentaResponse> result = findAllCuentasUseCase.execute(new PageQuery(page, size));
        return PageResponse.of(result.content(), result.page(), result.size(), result.totalElements());
    }

    @Operation(summary = "Obtener cuenta por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cuenta encontrada"),
            @ApiResponse(responseCode = "404", description = "Cuenta no encontrada",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{cuentaId}")
    public CuentaResponse findById(
            @Parameter(description = "Identificador de la cuenta", example = "1") @PathVariable Long cuentaId) {
        return findCuentaByIdUseCase.execute(cuentaId);
    }

    @Operation(summary = "Actualizar cuenta",
            description = "Actualiza los datos de una cuenta existente. No modifica los saldos.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cuenta actualizada"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada invalidos",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Cuenta no encontrada",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "El numero de cuenta ya pertenece a otra cuenta",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/{cuentaId}")
    public OperationResponse<CuentaResponse> update(
            @Parameter(description = "Identificador de la cuenta", example = "1") @PathVariable Long cuentaId,
            @Valid @RequestBody CuentaRequest request) {
        return OperationResponse.of("Cuenta actualizada correctamente",
                updateCuentaUseCase.execute(cuentaId, request));
    }

    @Operation(summary = "Actualizar parcialmente una cuenta",
            description = "Actualiza solo los campos enviados (no nulos) de una cuenta. No modifica los saldos.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cuenta actualizada"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada invalidos",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Cuenta o cliente no encontrados",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "El numero de cuenta ya pertenece a otra cuenta",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PatchMapping("/{cuentaId}")
    public OperationResponse<CuentaResponse> patch(
            @Parameter(description = "Identificador de la cuenta", example = "1") @PathVariable Long cuentaId,
            @Valid @RequestBody CuentaPatchRequest request) {
        return OperationResponse.of("Cuenta actualizada correctamente",
                patchCuentaUseCase.execute(cuentaId, request));
    }
}
