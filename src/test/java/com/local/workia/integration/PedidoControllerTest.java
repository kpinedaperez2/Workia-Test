package com.local.workia.integration;

import com.local.workia.application.dto.PedidoRequestDTO;
import com.local.workia.application.dto.ProductoDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Tests de integración para {@link com.local.workia.router.PedidoController}.
 * <p>
 * Validan el comportamiento del endpoint de creación de pedidos,
 * incluyendo casos correctos y de error por validaciones.
 */
@SpringBootTest
@AutoConfigureMockMvc
class PedidoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private PedidoRequestDTO buildValidRequest() {
        ProductoDTO producto = new ProductoDTO();
        producto.setNombre("Producto Test");
        producto.setCantidad(2);
        producto.setPrecioUnitario(BigDecimal.valueOf(50));

        PedidoRequestDTO request = new PedidoRequestDTO();
        request.setNombre("Cliente Test");
        request.setEmail("cliente@test.com");
        request.setProductos(List.of(producto));

        return request;
    }

    @Test
    void createPedido_ok() throws Exception {
        PedidoRequestDTO request = buildValidRequest();

        mockMvc.perform(post("/api/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.total").value(100.00))
                .andExpect(jsonPath("$.nombre").value("Cliente Test"))
                .andExpect(jsonPath("$.productos[0].nombre").value("Producto Test"));
    }

    @Test
    void createPedido_invalidEmail() throws Exception {
        PedidoRequestDTO request = buildValidRequest();
        request.setEmail("invalido");

        mockMvc.perform(post("/api/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors").exists());
    }

    @Test
    void createPedido_emptyName() throws Exception {
        PedidoRequestDTO request = buildValidRequest();
        request.setNombre("");

        mockMvc.perform(post("/api/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors").exists());
    }

    @Test
    void createPedido_emptyProducts() throws Exception {
        PedidoRequestDTO request = buildValidRequest();
        request.setProductos(Collections.emptyList());

        mockMvc.perform(post("/api/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors").exists());
    }

    @Test
    void createPedido_invalidQuantity() throws Exception {
        PedidoRequestDTO request = buildValidRequest();
        request.getProductos().get(0).setCantidad(0);

        mockMvc.perform(post("/api/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors").exists());
    }
}
