package com.barfoot.barfoot.repository;

import com.barfoot.barfoot.model.Pedido;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;

public interface PedidoRepository
extends JpaRepository<Pedido,Integer>{

    List<Pedido> findByUsuarioIdUsuario(
            Integer idUsuario
    );
    
    @Query("""
    SELECT COALESCE(SUM(p.total),0)
    FROM Pedido p
    """)
    Double obtenerVentasTotales();

}