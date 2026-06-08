package com.barfoot.barfoot.controller;

import com.barfoot.barfoot.model.Usuario;
import com.barfoot.barfoot.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/login")
    public String mostrarLogin(){

        return "login";
    }

    @PostMapping("/login")
public String procesarLogin(

        @RequestParam String correo,

        @RequestParam String password,

        HttpSession session
){

        Usuario usuario =
                usuarioRepository
                .findByCorreo(correo);

        if(usuario != null &&
           usuario.getPassword()
                  .equals(password)){

            session.setAttribute(
            "usuarioLogueado",
             usuario
        );

        return "redirect:/productos";
        }

        return "redirect:/login";
    }
}