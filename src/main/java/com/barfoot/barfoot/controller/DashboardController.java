package com.barfoot.barfoot.controller;

import com.barfoot.barfoot.repository.PedidoRepository;
import com.barfoot.barfoot.repository.ProductoRepository;
import com.barfoot.barfoot.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @GetMapping("/admin/dashboard")
    public String dashboard(
            Model model
    ) {

        model.addAttribute(
                "totalProductos",
                productoRepository.count()
        );

        model.addAttribute(
                "totalUsuarios",
                usuarioRepository.count()
        );

        model.addAttribute(
                "totalPedidos",
                pedidoRepository.count()
        );

        model.addAttribute(
                "ventasTotales",
                pedidoRepository
                        .obtenerVentasTotales()
        );

        return "dashboard";
    }
}