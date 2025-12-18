package com.campuslands.example.demo.mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.campuslands.example.demo.dto.ClienteDTO;
import com.campuslands.example.demo.dto.DetalleVentaDTO;
import com.campuslands.example.demo.dto.ProductoDTO;
import com.campuslands.example.demo.dto.VentaDTO;
import com.campuslands.example.demo.model.Cliente;
import com.campuslands.example.demo.model.DetalleVenta;
import com.campuslands.example.demo.model.Producto;
import com.campuslands.example.demo.model.Venta;

import tools.jackson.databind.ObjectMapper;

public class Mapper {
    // * Mapeo de Cliente a ClienteDTO *//
    public static ProductoDTO toDTO(Producto p) {
        if (p == null)
            return null;

        ProductoDTO dto = new ProductoDTO();
        dto.setId(p.getId());
        dto.setRef(p.getRef());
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
        p.setRef(dto.getRef());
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
        dto.setCedula(c.getCedula());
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
        c.setCedula(dto.getCedula());
        c.setNombre(dto.getNombre());
        c.setApellido(dto.getApellido());
        c.setEmail(dto.getEmail());

        return c;
    }

    // Mapeo de Venta a VentaDTO
    public static VentaDTO toDTO(Venta venta) {
        if (venta == null)
            return null;

        List<DetalleVenta> detalleVent = venta.getDetalleVenta();
        List<DetalleVentaDTO> detalleVentaDto = new ArrayList<>();
        DetalleVentaDTO dvDto;
        Double totalFactura = 0d;
        for (DetalleVenta dv : detalleVent) {
            dvDto = new DetalleVentaDTO();
            dvDto.setId(dv.getId());
            dvDto.setIdProducto(dv.getProducto().getId());
            dvDto.setCantidad(dv.getCantidad());
            dvDto.setPrecioUnitario(dv.getPrecioUnitario());
            dvDto.setNombreProducto(dv.getProducto().getDetalle());
            dvDto.setSubtotal(dv.getCantidad() * dv.getPrecioUnitario());
            totalFactura = totalFactura + dv.getCantidad() * dv.getPrecioUnitario();
            detalleVentaDto.add(dvDto);
        }

        var detalleVenta = venta.getDetalleVenta().stream().map(det -> DetalleVentaDTO.builder()
                .id(det.getId())
                .cantidad(det.getCantidad())
                .subtotal(det.getCantidad() * det.getPrecioUnitario())
                .idProducto(det.getProducto().getId())
                .precioUnitario(det.getPrecioUnitario())
                .nombreProducto(det.getProducto().getDetalle())
                .build()).collect(Collectors.toList());

        VentaDTO ventaDTO = VentaDTO.builder()
                .id(venta.getId())
                .idCliente(venta.getCliente().getId())
                .fecha(venta.getFecha())
                .total(totalFactura)
                .detalleVenta(detalleVenta)
                .build();

        // System.out.println("ventaDTO en el mapper");
        // mapper = new ObjectMapper();
        // System.out.println(mapper.writerWithDefaultPrettyPrinter()
        // .writeValueAsString(ventaDTO));
        return ventaDTO;
    }
}
