package com.barfoot.barfoot.controller;

import com.barfoot.barfoot.model.Usuario;
import com.barfoot.barfoot.repository.UsuarioRepository;
import com.barfoot.barfoot.repository.RolRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @GetMapping("/registro")
    public String mostrarFormulario(Model model){

        model.addAttribute(
                "usuario",
                new Usuario()
        );

        model.addAttribute(
                "roles",
                rolRepository.findAll()
        );

        return "registro";
    }

    @PostMapping("/registro")
    public String guardarUsuario(
            @ModelAttribute Usuario usuario
    ){

        usuarioRepository.save(usuario);

        return "redirect:/registro";
    }
}