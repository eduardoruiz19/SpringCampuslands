package com.campuslands.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.campuslands.example.demo.dto.DetalleVentaDTO;
import com.campuslands.example.demo.dto.VentaDTO;
import com.campuslands.example.demo.exception.NotFoundException;
import com.campuslands.example.demo.mapper.Mapper;
import com.campuslands.example.demo.model.Cliente;
import com.campuslands.example.demo.model.DetalleVenta;
import com.campuslands.example.demo.model.Producto;
import com.campuslands.example.demo.model.Venta;
import com.campuslands.example.demo.repository.ClienteRepository;
import com.campuslands.example.demo.repository.ProductoRepository;
import com.campuslands.example.demo.repository.VentaRepository;

public class VentaService implements IVentaService {
    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public List<VentaDTO> getventas() {
        List<Venta> ventas = ventaRepository.findAll();
        List<VentaDTO> ventasDTO = new ArrayList<>();
        VentaDTO dto;
        for (Venta v : ventas) {
            dto = Mapper.toDTO(v);
            ventasDTO.add(dto);
        }
        return ventasDTO;
    }

    @Override
    public VentaDTO crear(VentaDTO ventaDTO) {
        // * Validaciones
        if (ventaDTO == null)
            throw new RuntimeException("VentaDTO es null");
        if (ventaDTO.getIdCliente() == null)
            throw new RuntimeException("Debe indicar el Cliente");
        if (ventaDTO.getDetalleVenta() == null || ventaDTO.getDetalleVenta().isEmpty())
            throw new RuntimeException("La venta Debe inclir al menus un producto");

        // *Buscar el Cliente
        Cliente cli = clienteRepository.findById(ventaDTO.getIdCliente()).orElse(null);
        if (cli == null) {
            throw new NotFoundException("Cliente no encontrado");
        }

        // *Crear la venta
        Venta v = new Venta();
        v.setFecha(ventaDTO.getFecha());
        v.setCliente(cli);

        // * Lista Detalle de venta */
        List<DetalleVenta> detalles = new ArrayList<>();
        for (DetalleVentaDTO detalleDto : ventaDTO.getDetalleVenta()) {
            Producto p = productoRepository.findById(detalleDto.getIdProducto()).orElse(null);
            if (p == null) {
                throw new RuntimeException("Producto no Encontrado: " + detalleDto.getIdProducto());
            }
            DetalleVenta detalleVenta = new DetalleVenta();
            detalleVenta.setVenta(v);
            detalleVenta.setProducto(p);
            detalleVenta.setCantidad(detalleDto.getCantidad());
            detalleVenta.setPrecioUnitario(detalleDto.getPrecioUnitario());
            detalles.add(detalleVenta);
        }
        v.setDetalleVenta(detalles);

        // * Guardar en la Base de Datos */
        ventaRepository.save(v);
        // * Mapeo
        VentaDTO vDto = Mapper.toDTO(v);
        return vDto;

    }

    public VentaDTO borrar(Long id) {
        Venta v = ventaRepository.findById(id).orElse(null);
        if (v == null) {
            throw new RuntimeException("Venta no Encontrada: " + id);
        }
        ventaRepository.delete(v);
        return Mapper.toDTO(v);

    }

    @Override
    public VentaDTO actualizar(Long id, VentaDTO ventaDTO) {
        Venta v = ventaRepository.findById(id).orElse(null);
        if (v == null)
            throw new RuntimeException("Venta no Encontrada: " + id);

        // * Si la venta Existe, Actualizar los datos */
        if (ventaDTO.getFecha() != null) {
            v.setFecha(ventaDTO.getFecha());
        }
        if (ventaDTO.getTotal() != null) {
            v.setFecha(ventaDTO.getFecha());
        }

        Cliente cli = clienteRepository.findById(ventaDTO.getIdCliente()).orElse(null);
        if (cli == null) {
            throw new RuntimeException("Cliente no Encontrado: " + ventaDTO.getIdCliente());
        }

        if (ventaDTO.getIdCliente() != null)
            v.setCliente(cli);

        ventaRepository.save(v);
        return Mapper.toDTO(v);
    }
}
