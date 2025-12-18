package com.campuslands.example.demo.mapper;

import com.campuslands.example.demo.dto.ProductoDTO;
import com.campuslands.example.demo.model.Producto;

public class Mapper {
    // * Mapeo de Cliente a ClienteDTO *//
    public static ProductoDTO toDTO(Producto p) {
        if (p == null)
            return null;

        ProductoDTO dto = new ProductoDTO();
        dto.setId(p.getId());
        dto.setDetalle(p.getDetalle());
        dto.setDisponible(p.isDisponible());
        dto.setPrecio(p.getPrecio());
        return dto;
    }

    public static Producto toEntity(ProductoDTO dto) {
        if (dto == null)
            return null;

        Producto p = new Producto();
        p.setId(dto.getId());
        p.setDetalle(dto.getDetalle());
        p.setPrecio(dto.getPrecio());
        p.setDisponible(dto.isDisponible());
        return p;
    }
}
