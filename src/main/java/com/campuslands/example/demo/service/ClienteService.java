package com.campuslands.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.campuslands.example.demo.dto.ClienteDTO;
import com.campuslands.example.demo.repository.ClienteRepository;

@Service
public class ClienteService implements iClienteService {

    @Autowired
    private ClienteRepository repository; // * Iny. de Dependencias */

    @Override
    public List<ClienteDTO> getClientes() {
        return repository.findAll().stream().map()(Mapper::toDTO).toList();

    }

    @Override
    public ClienteDTO crear(ClienteDTO clienteDTO) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'crear'");
    }

    @Override
    public ClienteDTO actualizar(ClienteDTO clienteDTO) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public ClienteDTO borrar(ClienteDTO clienteDTO) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'borrar'");
    }

}
