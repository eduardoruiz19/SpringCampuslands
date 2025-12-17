package com.campuslands.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.campuslands.example.demo.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
