package com.campuslands.example.demo.service;

import java.util.List;

import com.campuslands.example.demo.dto.ProductoDTO;

public interface IProductoService {

    List<ProductoDTO> getProductos();

    ProductoDTO crear(ProductoDTO productoDTO);

    ProductoDTO actualizar(Long id, ProductoDTO productoDTO);

    ProductoDTO borrar(Long id);

}
