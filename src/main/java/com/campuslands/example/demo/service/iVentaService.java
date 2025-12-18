package com.campuslands.example.demo.service;

import java.util.List;

import com.campuslands.example.demo.dto.VentaDTO;

public interface IVentaService {
    List<VentaDTO> getventas();

    VentaDTO crear(VentaDTO ventaDTO);

    VentaDTO actualizar(Long id, VentaDTO ventaDTO);

    VentaDTO borrar(Long id);
}
