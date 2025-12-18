package com.campuslands.example.demo.service;

import java.util.List;

import com.campuslands.example.demo.dto.ClienteDTO;

public interface ClienteServiceImpl {
    // * Definicion de la Logica */
    List<ClienteDTO> getClientes();

    ClienteDTO crear(ClienteDTO clienteDTO);

    ClienteDTO actualizar(ClienteDTO clienteDTO);

    ClienteDTO borrar(ClienteDTO clienteDTO);

}
