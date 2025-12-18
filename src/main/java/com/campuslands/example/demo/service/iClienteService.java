package com.campuslands.example.demo.service;

import java.util.List;

import com.campuslands.example.demo.dto.ClienteDTO;

public interface IClienteService {
    // * Definicion de la Logica */
    List<ClienteDTO> getClientes();

    ClienteDTO crear(ClienteDTO clienteDTO);

    ClienteDTO actualizar(Long id, ClienteDTO clienteDTO);

    ClienteDTO borrar(Long id);

}
