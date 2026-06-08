package com.fintech.cuenta_service.interfaces.rest;

import com.fintech.cuenta_service.application.dto.MovimientoPatchRequest;
import com.fintech.cuenta_service.application.dto.MovimientoRequest;
import com.fintech.cuenta_service.application.dto.MovimientoResponse;
import com.fintech.cuenta_service.application.dto.MovimientoUpdateRequest;
import com.fintech.cuenta_service.application.port.in.CreateMovimientoUseCase;
import com.fintech.cuenta_service.application.port.in.FindAllMovimientosUseCase;
import com.fintech.cuenta_service.application.port.in.FindMovimientoByIdUseCase;
import com.fintech.cuenta_service.application.port.in.PatchMovimientoUseCase;
import com.fintech.cuenta_service.application.port.in.UpdateMovimientoUseCase;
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

@Tag(name = "Movimientos", description = "Registro y consulta de movimientos sobre cuentas")
@RestController
@RequestMapping("/movimientos")
public class MovimientoController {

    private final CreateMovimientoUseCase createMovimientoUseCase;
    private final FindAllMovimientosUseCase findAllMovimientosUseCase;
    private final FindMovimientoByIdUseCase findMovimientoByIdUseCase;
    private final UpdateMovimientoUseCase updateMovimientoUseCase;
    private final PatchMovimientoUseCase patchMovimientoUseCase;

    public MovimientoController(CreateMovimientoUseCase createMovimientoUseCase,
                                FindAllMovimientosUseCase findAllMovimientosUseCase,
                                FindMovimientoByIdUseCase findMovimientoByIdUseCase,
                                UpdateMovimientoUseCase updateMovimientoUseCase,
                                PatchMovimientoUseCase patchMovimientoUseCase) {
        this.createMovimientoUseCase = createMovimientoUseCase;
        this.findAllMovimientosUseCase = findAllMovimientosUseCase;
        this.findMovimientoByIdUseCase = findMovimientoByIdUseCase;
        this.updateMovimientoUseCase = updateMovimientoUseCase;
        this.patchMovimientoUseCase = patchMovimientoUseCase;
    }

    @Operation(summary = "Registrar movimiento",
            description = "Registra un deposito (valor positivo) o retiro (valor negativo) sobre una cuenta. "
                    + "El tipo de movimiento se deduce del signo del valor y se valida la disponibilidad de saldo.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Movimiento registrado"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos, cuenta inactiva o saldo no disponible",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "La cuenta asociada no existe",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OperationResponse<MovimientoResponse> create(@Valid @RequestBody MovimientoRequest request) {
        return OperationResponse.of("Movimiento registrado correctamente", createMovimientoUseCase.execute(request));
    }

    @Operation(summary = "Listar movimientos",
            description = "Devuelve los movimientos registrados de forma paginada.")
    @ApiResponse(responseCode = "200", description = "Pagina de movimientos")
    @GetMapping
    public PageResponse<MovimientoResponse> findAll(
            @Parameter(description = "Numero de pagina (base 0)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Tamano de pagina (max 100)", example = "20")
            @RequestParam(defaultValue = "20") int size) {
        PageResult<MovimientoResponse> result = findAllMovimientosUseCase.execute(new PageQuery(page, size));
        return PageResponse.of(result.content(), result.page(), result.size(), result.totalElements());
    }

    @Operation(summary = "Obtener movimiento por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Movimiento encontrado"),
            @ApiResponse(responseCode = "404", description = "Movimiento no encontrado",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{movimientoId}")
    public MovimientoResponse findById(
            @Parameter(description = "Identificador del movimiento", example = "1") @PathVariable Long movimientoId) {
        return findMovimientoByIdUseCase.execute(movimientoId);
    }

    @Operation(summary = "Actualizar un movimiento",
            description = "Reemplaza la representacion editable de un movimiento. Solo la fecha es modificable; "
                    + "el valor, tipo y saldo son inmutables para preservar la integridad contable de la cuenta.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Movimiento actualizado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada invalidos",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Movimiento no encontrado",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/{movimientoId}")
    public OperationResponse<MovimientoResponse> update(
            @Parameter(description = "Identificador del movimiento", example = "1") @PathVariable Long movimientoId,
            @Valid @RequestBody MovimientoUpdateRequest request) {
        return OperationResponse.of("Movimiento actualizado correctamente",
                updateMovimientoUseCase.execute(movimientoId, request));
    }

    @Operation(summary = "Actualizar parcialmente un movimiento",
            description = "Permite modificar unicamente la fecha del movimiento. El valor, tipo y saldo son "
                    + "inmutables para preservar la integridad contable de la cuenta.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Movimiento actualizado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada invalidos",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Movimiento no encontrado",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PatchMapping("/{movimientoId}")
    public OperationResponse<MovimientoResponse> patch(
            @Parameter(description = "Identificador del movimiento", example = "1") @PathVariable Long movimientoId,
            @Valid @RequestBody MovimientoPatchRequest request) {
        return OperationResponse.of("Movimiento actualizado correctamente",
                patchMovimientoUseCase.execute(movimientoId, request));
    }
}
