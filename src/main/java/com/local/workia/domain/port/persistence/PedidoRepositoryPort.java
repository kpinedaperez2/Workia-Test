package com.local.workia.domain.port.persistence;

import com.local.workia.domain.model.PedidoModel;
import com.local.workia.infrastructure.persistence.entity.PedidoEntity;

import java.util.function.Function;

/**
 * Puerto de salida para la persistencia de pedidos dentro de la arquitectura hexagonal.
 * Define la operación principal para aplicar (guardar) una entidad de pedido en la capa
 * de persistencia y devolver su representación en el modelo de dominio.
 *
 * <p>Extiende {@link java.util.function.Function} para mantener consistencia funcional
 * en la operación de entrada/salida.</p>
 */
public interface PedidoRepositoryPort extends Function<PedidoEntity, PedidoModel> {
    @Override
    PedidoModel apply(PedidoEntity pedidoModel);
}
