package com.local.workia.application.usecase.impl;

import com.local.workia.application.mapper.PedidoMapper;
import com.local.workia.application.usecase.PedidoService;
import com.local.workia.domain.model.PedidoModel;
import com.local.workia.domain.port.persistence.PedidoRepositoryPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

/**
 * Implementación del servicio de gestión de pedidos.
 * <p>
 * Encargado de aplicar la lógica de negocio sobre los pedidos,
 * incluyendo el cálculo de subtotales, total del pedido y la asignación
 * de la fecha de creación antes de persistir la información.
 */
@Service
@Slf4j
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepositoryPort pedidoRepositoryPort;

    private final PedidoMapper pedidoMapper;

    public PedidoServiceImpl(PedidoRepositoryPort pedidoRepositoryPort, PedidoMapper pedidoMapper) {
        this.pedidoRepositoryPort = pedidoRepositoryPort;
        this.pedidoMapper = pedidoMapper;
    }

    /**
     * Procesa un pedido: calcula subtotales de productos, suma el total,
     * asigna la fecha de creación y persiste la entidad resultante.
     *
     * @param pedidoModel modelo de negocio del pedido recibido
     * @return pedido procesado y persistido con total y fecha asignados
     */
    @Transactional
    @Override
    public PedidoModel apply(PedidoModel pedidoModel) {

        BigDecimal total = pedidoModel.getProductos().stream()
                .map(p -> {
                    BigDecimal subtotal = p.getPrecioUnitario()
                            .multiply(BigDecimal.valueOf(p.getCantidad()))
                            .setScale(2, RoundingMode.HALF_UP);
                    p.setSubtotal(subtotal);
                    return (subtotal);
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        pedidoModel.setTotal(total.setScale(2, RoundingMode.HALF_UP));
        pedidoModel.setFechaCreacion(LocalDateTime.now());

        log.debug("Persistiendo pedido con total {}", pedidoModel.getTotal());
        return pedidoRepositoryPort.apply(pedidoMapper.modelToEntity(pedidoModel));
    }
}
