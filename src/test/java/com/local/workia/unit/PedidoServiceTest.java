package com.local.workia.unit;

import com.local.workia.application.mapper.PedidoMapper;
import com.local.workia.application.usecase.impl.PedidoServiceImpl;
import com.local.workia.domain.model.PedidoModel;
import com.local.workia.domain.model.ProductoModel;
import com.local.workia.domain.port.persistence.PedidoRepositoryPort;
import com.local.workia.infrastructure.persistence.entity.PedidoEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PedidoServiceTest {

    @Mock
    private PedidoRepositoryPort pedidoRepositoryPort;

    @Mock
    private PedidoMapper pedidoMapper;

    @InjectMocks
    private PedidoServiceImpl pedidoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void apply_shouldCalculateTotalAndPersistPedido() {
        // given
        ProductoModel prod1 = new ProductoModel();
        prod1.setPrecioUnitario(BigDecimal.valueOf(10));
        prod1.setCantidad(2);

        ProductoModel prod2 = new ProductoModel();
        prod2.setPrecioUnitario(BigDecimal.valueOf(5.5));
        prod2.setCantidad(1);

        PedidoModel pedidoModel = new PedidoModel();
        pedidoModel.setProductos(List.of(prod1, prod2));

        PedidoEntity pedidoEntity = new PedidoEntity();
        PedidoModel persistedModel = new PedidoModel();
        persistedModel.setId(1L);

        when(pedidoMapper.modelToEntity(any())).thenReturn(pedidoEntity);
        when(pedidoRepositoryPort.apply(pedidoEntity)).thenReturn(persistedModel);

        // when
        PedidoModel result = pedidoService.apply(pedidoModel);

        // then
        assertThat(prod1.getSubtotal()).isEqualByComparingTo("20.00");
        assertThat(prod2.getSubtotal()).isEqualByComparingTo("5.50");
        assertThat(pedidoModel.getTotal()).isEqualByComparingTo("25.50");
        assertThat(pedidoModel.getFechaCreacion()).isNotNull();

        assertThat(result.getId()).isEqualTo(1L);

        verify(pedidoMapper).modelToEntity(pedidoModel);
        verify(pedidoRepositoryPort).apply(pedidoEntity);
    }

    @Test
    void apply_withEmptyProductos_shouldSetTotalZero() {
        // given
        PedidoModel pedidoModel = new PedidoModel();
        pedidoModel.setProductos(List.of());

        PedidoEntity pedidoEntity = new PedidoEntity();
        PedidoModel persistedModel = new PedidoModel();
        persistedModel.setId(2L);

        when(pedidoMapper.modelToEntity(any())).thenReturn(pedidoEntity);
        when(pedidoRepositoryPort.apply(pedidoEntity)).thenReturn(persistedModel);

        // when
        PedidoModel result = pedidoService.apply(pedidoModel);

        // then
        assertThat(pedidoModel.getTotal()).isEqualByComparingTo("0.00");
        assertThat(pedidoModel.getFechaCreacion()).isNotNull();
        assertThat(result.getId()).isEqualTo(2L);

        verify(pedidoMapper).modelToEntity(pedidoModel);
        verify(pedidoRepositoryPort).apply(pedidoEntity);
    }
}
