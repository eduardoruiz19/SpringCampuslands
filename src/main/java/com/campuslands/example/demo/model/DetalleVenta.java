package com.campuslands.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetalleVenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne // * Muchos detalles pueden estar Asociados a una venta
    private Venta venta;
    @ManyToOne // * Muchos detalles pueden estar Asociados a un Producto
    private Producto producto;
    private Integer cantidad;

    private Double precioUnitario;

}
