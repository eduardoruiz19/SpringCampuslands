package com.campuslands.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.campuslands.example.demo.model.Venta;

public interface VentaRepository extends JpaRepository<Venta, Long> {

}
