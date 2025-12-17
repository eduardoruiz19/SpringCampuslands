package com.campuslands.example.demo.dto;

import com.campuslands.example.demo.model.Producto;
import com.campuslands.example.demo.model.Venta;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetalleVentaDTO {
    private Long id;
    private Venta venta;
    private Producto producto;
    private Integer cantidad;
    private Double precioUnitario;
    private Double subtotal; // * Campo Calculado */
}
