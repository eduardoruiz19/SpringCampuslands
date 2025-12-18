package com.campuslands.example.demo.mapper;

import java.util.stream.Collectors;

import com.campuslands.example.demo.dto.ClienteDTO;
import com.campuslands.example.demo.dto.DetalleVentaDTO;
import com.campuslands.example.demo.dto.ProductoDTO;
import com.campuslands.example.demo.dto.VentaDTO;
import com.campuslands.example.demo.model.Cliente;
import com.campuslands.example.demo.model.Producto;
import com.campuslands.example.demo.model.Venta;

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

    public static ClienteDTO toDTO(Cliente c) {
        if (c == null)
            return null;

        ClienteDTO dto = new ClienteDTO();
        dto.setId(c.getId());
        dto.setNombre(c.getNombre());
        dto.setApellido(c.getApellido());
        dto.setEmail(c.getEmail());
        return dto;
    }

    public static Cliente toEntity(ClienteDTO dto) {
        if (dto == null)
            return null;

        Cliente c = new Cliente();
        c.setId(dto.getId());
        c.setNombre(dto.getNombre());
        c.setApellido(c.getApellido());
        c.setEmail(c.getEmail());

        return c;
    }

    // Mapeo de Venta a VentaDTO
    public static VentaDTO toDTO(Venta venta) {
        if (venta == null)
            return null;

        var detalleVenta = venta.getDetalleVenta().stream().map(det -> DetalleVentaDTO.builder()
                .id(det.getId())
                .cantidad(det.getCantidad())
                .precioUnitario(det.getPrecioUnitario())
                .nombreProducto(det.getProducto().getDetalle())
                .build()).collect(Collectors.toList());

        var total = detalleVenta.stream()
                .map(DetalleVentaDTO::getSubtotal)
                .reduce(0.0, Double::sum);

        return VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .total(total)
                .build();
    }
}
