package com.campuslands.example.demo.dto;

import java.time.LocalDate;
import java.util.List;

import com.campuslands.example.demo.model.Cliente;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VentaDTO {

    private Long id;
    private LocalDate fecha;
    private Cliente cliente;
    private Long total;

    private List<DetalleVentaDTO> detalleVenta;

}
