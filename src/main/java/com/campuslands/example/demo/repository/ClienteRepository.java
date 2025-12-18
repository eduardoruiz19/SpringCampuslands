package com.campuslands.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.campuslands.example.demo.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    public Cliente findByCedula(String cedula);

    public Cliente findByNombre(String nombre);

}
// https:// meet.google.com/bia-cmen-nem