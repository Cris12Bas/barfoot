package com.barfoot.barfoot.repository;

import com.barfoot.barfoot.model.Producto;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository
        extends JpaRepository
        <Producto, Integer> {

}