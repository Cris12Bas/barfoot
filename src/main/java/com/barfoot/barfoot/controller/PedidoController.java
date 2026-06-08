package com.barfoot.barfoot.controller;

import com.barfoot.barfoot.model.Pedido;
import com.barfoot.barfoot.repository.PedidoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;

import com.barfoot.barfoot.model.DetallePedido;
import com.barfoot.barfoot.repository.DetallePedidoRepository;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.PathVariable;

import com.barfoot.barfoot.model.Usuario;
import jakarta.servlet.http.HttpSession;

@Controller
public class PedidoController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private DetallePedidoRepository detalleRepository;

    @Autowired
    private CarritoController carritoController;

   @GetMapping("/pedido/confirmar")
        public String confirmarPedido(
        HttpSession session){

        if(carritoController.getCarrito().isEmpty()){

         return "redirect:/carrito";
}

        double total = 0;

        for(var item : carritoController.getCarrito()) {

            total += item.getSubtotal();
        }

        Usuario usuario =
        (Usuario) session.getAttribute(
                "usuarioLogueado");

        Pedido pedido = new Pedido();

        pedido.setFecha(LocalDateTime.now());

        pedido.setTotal(total);
        
        pedido.setEstado(
        "PENDIENTE"
);

        pedido.setUsuario(usuario);

        pedido = pedidoRepository.save(pedido);

for(var item : carritoController.getCarrito()){

    DetallePedido detalle =
            new DetallePedido();

    detalle.setPedido(pedido);

    detalle.setProducto(
            item.getProducto()
    );

    detalle.setCantidad(
            item.getCantidad()
    );

    detalle.setSubtotal(
            item.getSubtotal()
    );

    detalleRepository.save(
            detalle
    );
}

        carritoController.getCarrito().clear();

        return "redirect:/pedido/exito";
    }

    @GetMapping("/pedido/exito")
public String pedidoExito() {

    return "pedido-exito";
}

@GetMapping("/pedidos")
public String listarPedidos(

        Model model,

        HttpSession session
) {

    Usuario usuario =
            (Usuario) session.getAttribute(
                    "usuarioLogueado"
            );

    if(usuario == null){

        return "redirect:/login";
    }

    model.addAttribute(
            "pedidos",
            pedidoRepository
            .findByUsuarioIdUsuario(
                    usuario.getIdUsuario()
            )
    );

    return "pedidos";
}

@GetMapping("/pedido/{id}")
public String detallePedido(

        @PathVariable Integer id,

        Model model
){

    model.addAttribute(
            "detalles",
            detalleRepository
            .findByPedidoIdPedido(id)
    );

    return "detalle-pedido";
}

@GetMapping("/pedido/enviar/{id}")
public String enviarPedido(
        @PathVariable Integer id
){

    Pedido pedido =
            pedidoRepository
            .findById(id)
            .orElse(null);

    if(pedido != null){

        pedido.setEstado(
                "ENVIADO"
        );

        pedidoRepository.save(
                pedido
        );
    }

    return "redirect:/pedidos";
}

@GetMapping("/pedido/siguiente/{id}")
public String siguienteEstado(
        @PathVariable Integer id
){

    Pedido pedido =
            pedidoRepository
            .findById(id)
            .orElse(null);

    if(pedido != null){

        switch(pedido.getEstado()){

            case "PENDIENTE":

                pedido.setEstado(
                        "PREPARANDO"
                );
                break;

            case "PREPARANDO":

                pedido.setEstado(
                        "ENVIADO"
                );
                break;

            case "ENVIADO":

                pedido.setEstado(
                        "ENTREGADO"
                );
                break;
        }

        pedidoRepository.save(
                pedido
        );
    }

    return "redirect:/pedidos";
}
}