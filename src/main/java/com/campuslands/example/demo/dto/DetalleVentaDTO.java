package com.campuslands.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetalleVentaDTO {
    private Long id;

    private Long idProducto;
    private Integer cantidad;
    private Double precioUnitario;
    private Double subtotal; // * Campo Calculado */
    private String nombreProducto;
}
