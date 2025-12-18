package com.campuslands.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.campuslands.example.demo.dto.ClienteDTO;
import com.campuslands.example.demo.exception.NotFoundException;
import com.campuslands.example.demo.mapper.Mapper;
import com.campuslands.example.demo.model.Cliente;
import com.campuslands.example.demo.repository.ClienteRepository;

@Service
public class ClienteService implements IClienteService {

    @Autowired
    private ClienteRepository repository; // * Iny. de Dependencias */

    @Override
    public List<ClienteDTO> getClientes() {
        return repository.findAll().stream().map(Mapper::toDTO).toList();

    }

    @Override
    public ClienteDTO crear(ClienteDTO clienteDTO) {

        Cliente c = repository.save(Mapper.toEntity(clienteDTO));
        return Mapper.toDTO(c);
    }

    @Override
    public ClienteDTO actualizar(Long id, ClienteDTO clienteDTO) {
        Cliente c = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Cliente no Encontrado"));
        c.setCedula(clienteDTO.getCedula());
        c.setNombre(clienteDTO.getNombre());
        c.setApellido(clienteDTO.getApellido());
        c.setEmail(clienteDTO.getEmail());

        return Mapper.toDTO(repository.save(c));
    }

    @Override
    public ClienteDTO borrar(Long id) {
        Cliente c = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no Encontrado"));

        repository.deleteById(id);
        return Mapper.toDTO(c);
    }

}
