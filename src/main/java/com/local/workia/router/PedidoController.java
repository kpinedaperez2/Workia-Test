package com.local.workia.router;

import com.local.workia.application.dto.PedidoRequestDTO;
import com.local.workia.application.dto.PedidoResponseDTO;
import com.local.workia.application.mapper.PedidoMapper;
import com.local.workia.application.usecase.PedidoService;
import com.local.workia.domain.model.PedidoModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * Controlador REST para la gestión de pedidos.
 * <p>
 * Expone los endpoints relacionados con la creación de pedidos,
 * validando los datos de entrada y delegando la lógica de negocio
 * al servicio correspondiente.
 */
@RestController
@RequestMapping("/api/pedidos")
@Slf4j
public class PedidoController {

    private final PedidoService pedidoService;

    private final PedidoMapper pedidoMapper;

    public PedidoController(PedidoService pedidoService, PedidoMapper pedidoMapper) {
        this.pedidoService = pedidoService;
        this.pedidoMapper = pedidoMapper;
    }

    /**
     * Crea un nuevo pedido a partir de la información recibida.
     * <p>
     * Valida el request, transforma el DTO a modelo de negocio,
     * delega el procesamiento al servicio y devuelve el resultado
     * en un DTO de respuesta.
     *
     * @param request DTO con los datos del pedido recibido
     * @return {@link ResponseEntity} con el pedido creado y código HTTP 201
     */
    @PostMapping
    public ResponseEntity<PedidoResponseDTO> createPedido(@Valid @RequestBody PedidoRequestDTO request) {
        log.info("Recibido nuevo pedido para cliente: {}", request.getNombre());

        PedidoModel saved = pedidoService.apply(pedidoMapper.requestDtoToModel(request));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pedidoMapper.modelToResponseDto(saved));
    }
}
