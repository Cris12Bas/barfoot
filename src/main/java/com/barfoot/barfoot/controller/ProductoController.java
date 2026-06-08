package com.barfoot.barfoot.controller;

import com.barfoot.barfoot.model.Producto;

import com.barfoot.barfoot.repository
        .ProductoRepository;

import org.springframework.beans.factory
        .annotation.Autowired;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation
        .GetMapping;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.web.bind.annotation.PathVariable;



@Controller

public class ProductoController {

    @Autowired
    private ProductoRepository repository;


// lista de productos en web
    @GetMapping("/productos")

    public String listarProductos(
            Model model
    ) {

        List<Producto> lista =
                repository.findAll();

        model.addAttribute(
                "productos",
                lista
        );

        return "productos";
    }


// admin/productos SIRVE GUARDAR-EDITAR

@PostMapping("/admin/productos/guardar")
public String guardarProducto(
        @ModelAttribute Producto producto
){

    repository.save(producto);

    return "redirect:/admin/productos";
}

// panel administrador
    @GetMapping("/admin/productos")
public String adminProductos(Model model){

    model.addAttribute(
            "productos",
            repository.findAll()
    );

    return "admin-productos";
}


// ELIMINAR PRODUCTO
@GetMapping("/admin/productos/eliminar/{id}")
public String eliminarProducto(
        @PathVariable Integer id
){

    repository.deleteById(id);

    return "redirect:/admin/productos";
}

// EDITAR PRODUCTOS
@GetMapping("/admin/productos/editar/{id}")
public String editarProducto(
        @PathVariable Integer id,
        Model model
){

    Producto producto =
            repository.findById(id)
                    .orElse(null);

    model.addAttribute(
            "producto",
            producto
    );

    return "form-producto";
}

// CREAR PRODUCTO
@GetMapping("/admin/productos/nuevo")
public String mostrarFormulario(Model model){

    model.addAttribute(
            "producto",
            new Producto()
    );

    return "form-producto";
}
}