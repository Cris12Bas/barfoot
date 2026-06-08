package com.barfoot.barfoot.controller;

import com.barfoot.barfoot.model
        .CarritoItem;

import com.barfoot.barfoot.model
        .Producto;

import com.barfoot.barfoot.repository
        .ProductoRepository;

import org.springframework.beans.factory
        .annotation.Autowired;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation
        .GetMapping;

import org.springframework.web.bind.annotation
        .PathVariable;

import java.util.ArrayList;

import java.util.List;

@Controller

public class CarritoController {

    @Autowired
    private ProductoRepository repository;

    // LISTA TEMPORAL

    private List<CarritoItem> carrito =
            new ArrayList<>();

        public List<CarritoItem> getCarrito() {
    return carrito;
}        

    // AGREGAR PRODUCTO

   @GetMapping("/carrito/agregar/{id}")
public String agregarProducto(
        @PathVariable Integer id
) {

    Producto producto =
            repository.findById(id)
                    .orElse(null);

    if(producto != null){

        boolean existe = false;

        for(CarritoItem item : carrito){

            if(item.getProducto()
                   .getIdProducto()
                   .equals(id)){

                item.setCantidad(
                        item.getCantidad() + 1
                );

                existe = true;

                break;
            }
        }

        if(!existe){

            carrito.add(
                    new CarritoItem(
                            producto,
                            1
                    )
            );
        }
    }

    return "redirect:/carrito";
}

    // VER CARRITO

    @GetMapping("/carrito")
public String verCarrito(
        Model model
) {

    double total = 0;

    for(CarritoItem item : carrito){

        total += item.getProducto()
                     .getPrecio()
                     * item.getCantidad();
    }

    model.addAttribute(
            "carrito",
            carrito
    );

    model.addAttribute(
            "total",
            total
    );

    return "carrito";
}

@GetMapping("/carrito/eliminar/{id}")
public String eliminarProducto(
        @PathVariable Integer id
) {

    carrito.removeIf(item ->
            item.getProducto()
                .getIdProducto()
                .equals(id));

    return "redirect:/carrito";
}



// + AND -
@GetMapping("/carrito/aumentar/{id}")
public String aumentarCantidad(
        @PathVariable Integer id
) {

    for(CarritoItem item : carrito){

        if(item.getProducto()
               .getIdProducto()
               .equals(id)){

            item.setCantidad(
                    item.getCantidad() + 1
            );

            break;
        }
    }

    return "redirect:/carrito";
}

@GetMapping("/carrito/disminuir/{id}")
public String disminuirCantidad(
        @PathVariable Integer id
) {

    for(CarritoItem item : carrito){

        if(item.getProducto()
               .getIdProducto()
               .equals(id)){

            if(item.getCantidad() > 1){

                item.setCantidad(
                        item.getCantidad() - 1
                );
            }

            break;
        }
    }

    return "redirect:/carrito";
}
}