package com.campuslands.example.demo.service;

import java.util.List;

import com.campuslands.example.demo.dto.ProductoDTO;
import com.campuslands.example.demo.dto.VentaDTO;

public interface iVentaService {
    List<VentaDTO> getventas();

    VentaDTO crear(VentaDTO ventaDTO);

    VentaDTO actualizar(VentaDTO ventaDTO);

    VentaDTO borrar(VentaDTO ventaDTO);
}
