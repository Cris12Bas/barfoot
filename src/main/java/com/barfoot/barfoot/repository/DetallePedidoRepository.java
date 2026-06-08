package com.barfoot.barfoot.repository;

import com.barfoot.barfoot.model.DetallePedido;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetallePedidoRepository
        extends JpaRepository<DetallePedido,Integer> {

    List<DetallePedido> findByPedidoIdPedido(
            Integer idPedido
    );

    
}