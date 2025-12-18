package com.campuslands.example.demo.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.campuslands.example.demo.dto.ClienteDTO;
import com.campuslands.example.demo.exception.BadRequestException;
import com.campuslands.example.demo.service.IClienteService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("api/clientes")
public class ClienteController {
    @Autowired
    private IClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> getClientes() {
        return ResponseEntity.ok(clienteService.getClientes());
    }

    @PostMapping
    public ResponseEntity<ClienteDTO> crearCliente(@Validated @RequestBody ClienteDTO dto) {
        if (dto.getCedula() == null)
            throw new BadRequestException("Cédula es Requerida");
        if (dto.getNombre() == null)
            throw new BadRequestException("Nombre es Requerido");
        if (dto.getApellido() == null)
            throw new BadRequestException("Apellido es Requerido");

        ClienteDTO creado = clienteService.crear(dto);
        return ResponseEntity.created(URI.create("/api/clientes" + creado.getId())).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> actualizarCliente(@PathVariable Long id, @RequestBody ClienteDTO dto) {
        return ResponseEntity.ok(clienteService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ClienteDTO> borrarCliente(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.borrar(id));
    }

}
