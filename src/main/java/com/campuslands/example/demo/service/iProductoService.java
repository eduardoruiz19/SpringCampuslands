package com.campuslands.example.demo.service;

import java.util.List;

import com.campuslands.example.demo.dto.ProductoDTO;

public interface iProductoService {
    List<ProductoDTO> getProductos();

    ProductoDTO crear(ProductoDTO clienteDTO);

    ProductoDTO actualizar(ProductoDTO clienteDTO);

    ProductoDTO borrar(ProductoDTO clienteDTO);

}
