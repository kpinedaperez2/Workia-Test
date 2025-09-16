package com.local.workia.unit;

import com.local.workia.application.mapper.PedidoMapper;
import com.local.workia.domain.model.PedidoModel;
import com.local.workia.infrastructure.exception.PedidoPersistenceException;
import com.local.workia.infrastructure.persistence.adapter.PedidoPersistenceAdapter;
import com.local.workia.infrastructure.persistence.entity.PedidoEntity;
import com.local.workia.infrastructure.persistence.entity.ProductoEntity;
import com.local.workia.infrastructure.persistence.jpa.PedidoJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DataAccessException;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PedidoPersistenceAdapterTest {

    @Mock
    private PedidoJpaRepository pedidoJpaRepository;

    @Mock
    private PedidoMapper pedidoMapper;

    @InjectMocks
    private PedidoPersistenceAdapter adapter;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void apply_successfullyPersistsPedido() {
        // given
        PedidoEntity pedidoEntity = new PedidoEntity();
        ProductoEntity productoEntity = new ProductoEntity();
        pedidoEntity.setProductos(Collections.singletonList(productoEntity));

        PedidoEntity savedEntity = new PedidoEntity();
        PedidoModel mappedModel = new PedidoModel();

        when(pedidoJpaRepository.save(pedidoEntity)).thenReturn(savedEntity);
        when(pedidoMapper.entityToModel(savedEntity)).thenReturn(mappedModel);

        // when
        PedidoModel result = adapter.apply(pedidoEntity);

        // then
        assertNotNull(result);
        assertEquals(mappedModel, result);
        assertEquals(pedidoEntity, productoEntity.getPedido());
        verify(pedidoJpaRepository, times(1)).save(pedidoEntity);
        verify(pedidoMapper, times(1)).entityToModel(savedEntity);
    }

    @Test
    void apply_throwsPedidoPersistenceExceptionOnError() {
        // given
        PedidoEntity pedidoEntity = new PedidoEntity();

        //when
        when(pedidoJpaRepository.save(pedidoEntity))
                .thenThrow(new DataAccessException("DB error") {});
        // then
        assertThrows(PedidoPersistenceException.class, () -> adapter.apply(pedidoEntity));
        verify(pedidoJpaRepository, times(1)).save(pedidoEntity);
        verifyNoInteractions(pedidoMapper);
    }
}