package com.campuslands.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.campuslands.example.demo.dto.ProductoDTO;
import com.campuslands.example.demo.exception.NotFoundException;
import com.campuslands.example.demo.mapper.Mapper;
import com.campuslands.example.demo.model.Producto;
import com.campuslands.example.demo.repository.ProductoRepository;

@Service
public class ProductoService implements IProductoService {

    @Autowired
    private ProductoRepository repository;

    @Override
    public List<ProductoDTO> getProductos() {
        return repository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO crear(ProductoDTO productoDTO) {

        Producto p = repository.save(Mapper.toEntity(productoDTO));
        return Mapper.toDTO(p);
    }

    @Override
    public ProductoDTO actualizar(Long id, ProductoDTO productoDTO) {
        Producto p = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no Encontrado"));

        p.setRef(productoDTO.getRef());
        p.setDetalle(productoDTO.getDetalle());
        p.setDisponible(productoDTO.isDisponible());
        p.setPrecio(productoDTO.getPrecio());

        return Mapper.toDTO(repository.save(p));
    }

    @Override
    public ProductoDTO borrar(Long id) {
        Producto p = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no Encontrado"));

        repository.deleteById(id);
        return Mapper.toDTO(p);
    }

}
