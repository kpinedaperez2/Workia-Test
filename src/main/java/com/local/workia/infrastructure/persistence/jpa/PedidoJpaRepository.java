package com.local.workia.infrastructure.persistence.jpa;

import com.local.workia.infrastructure.persistence.entity.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para la entidad {@link PedidoEntity}.
 * <p>
 * Extiende de {@link JpaRepository} para proporcionar operaciones CRUD
 * estándar sobre la tabla de pedidos.
 */
@Repository
public interface PedidoJpaRepository extends JpaRepository<PedidoEntity, Long> {
}
