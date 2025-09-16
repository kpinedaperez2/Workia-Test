package com.local.workia.infrastructure.persistence.adapter;

import com.local.workia.application.mapper.PedidoMapper;
import com.local.workia.domain.model.PedidoModel;
import com.local.workia.domain.port.persistence.PedidoRepositoryPort;
import com.local.workia.infrastructure.exception.PedidoPersistenceException;
import com.local.workia.infrastructure.persistence.entity.PedidoEntity;
import com.local.workia.infrastructure.persistence.jpa.PedidoJpaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * Adaptador de persistencia para la entidad Pedido.
 * <p>
 * Implementa el puerto {@link PedidoRepositoryPort} para interactuar con
 * la base de datos mediante JPA, encapsulando la lógica de persistencia.
 */
@Component
@Slf4j
public class PedidoPersistenceAdapter implements PedidoRepositoryPort {

    private final PedidoJpaRepository pedidoJpaRepository;

    private final PedidoMapper pedidoMapper;

    public PedidoPersistenceAdapter(PedidoJpaRepository pedidoJpaRepository, PedidoMapper pedidoMapper) {
        this.pedidoJpaRepository = pedidoJpaRepository;
        this.pedidoMapper = pedidoMapper;
    }

    /**
     * Persiste un pedido en la base de datos, asignando la relación con sus productos
     * y devolviendo el modelo de negocio correspondiente.
     *
     * @param pedidoEntity entidad del pedido a persistir
     * @return modelo de negocio del pedido ya guardado
     * @throws PedidoPersistenceException si ocurre un error en la capa de persistencia
     */
    @Override
    public PedidoModel apply(PedidoEntity pedidoEntity) {
        try {

            pedidoEntity.getProductos().forEach(prod -> prod.setPedido(pedidoEntity));

            PedidoEntity saved = pedidoJpaRepository.save(pedidoEntity);
            return pedidoMapper.entityToModel(saved);
        } catch (DataAccessException ex) {
            log.error("Error saving pedido: {}", ex.getMessage(), ex);
            throw new PedidoPersistenceException("Error persisting pedido", ex);
        }
    }
}
