package com.barfoot.barfoot.controller;

import com.barfoot.barfoot.model.Mascota;

import com.barfoot.barfoot.repository
        .MascotaRepository;

import com.barfoot.barfoot.repository
        .UsuarioRepository;

import org.springframework.beans.factory
        .annotation.Autowired;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;

@Controller

public class MascotaController {

    @Autowired
    private MascotaRepository mascotaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/mascotas/nuevo")
    public String formularioMascota(
            Model model
    ){

        model.addAttribute(
                "mascota",
                new Mascota()
        );

        model.addAttribute(
                "usuarios",
                usuarioRepository.findAll()
        );

        return "form-mascota";
    }

    @PostMapping("/mascotas/guardar")
    public String guardarMascota(
            @ModelAttribute Mascota mascota
    ){

        mascotaRepository.save(
                mascota
        );

        return "redirect:/mascotas/nuevo";
    }
}