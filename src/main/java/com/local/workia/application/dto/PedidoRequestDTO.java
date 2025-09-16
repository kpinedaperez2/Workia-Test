package com.local.workia.application.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import javax.validation.Valid;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class PedidoRequestDTO {

    @NotBlank(message = "Nombre del cliente es obligatorio")
    private String nombre;

    @NotBlank(message = "Email es obligatorio")
    @Email(message = "Email inválido")
    private String email;

    @NotEmpty(message = "La lista de productos no puede estar vacía")
    @Valid
    private List<ProductoDTO> productos;

    public @NotBlank(message = "Nombre del cliente es obligatorio") String getNombre() {
        return nombre;
    }

    public void setNombre(@NotBlank(message = "Nombre del cliente es obligatorio") String nombre) {
        this.nombre = nombre;
    }

    public @NotBlank(message = "Email es obligatorio") @Email(message = "Email inválido") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "Email es obligatorio") @Email(message = "Email inválido") String email) {
        this.email = email;
    }

    public @NotEmpty(message = "La lista de productos no puede estar vacía") @Valid List<ProductoDTO> getProductos() {
        return productos;
    }

    public void setProductos(@NotEmpty(message = "La lista de productos no puede estar vacía") @Valid List<ProductoDTO> productos) {
        this.productos = productos;
    }
}
