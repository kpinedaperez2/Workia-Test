package com.local.workia.application.usecase;

import com.local.workia.domain.model.PedidoModel;

import java.util.function.Function;

/**
 * Servicio de negocio para la gestión de pedidos.
 * <p>
 * Define la operación principal de procesamiento de un pedido,
 * representada como una función que recibe y retorna un {@link PedidoModel}.
 */
public interface PedidoService extends Function<PedidoModel, PedidoModel> {
    @Override
    PedidoModel apply(PedidoModel pedidoModel);
}
