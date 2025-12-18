package com.campuslands.example.demo.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaDTO {

    private Long id;
    private LocalDate fecha;

    private Long idCliente;

    private List<DetalleVentaDTO> detalleVenta;
    // * Total de la Venta */
    private Double total;
}
