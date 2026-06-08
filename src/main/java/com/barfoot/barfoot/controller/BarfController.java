package com.barfoot.barfoot.controller;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BarfController {

    @GetMapping("/barf")
    public String formularioBarf(){

    return "barf";
    }

    @GetMapping("/barf/calcular")
    public String calcularBarf(

        @RequestParam String raza,
        @RequestParam Double peso,
        @RequestParam Integer edad,

            Model model
    ){

        double porcentaje;

        if(edad < 1){

            porcentaje = 0.06;

        }else if(edad >= 7){

            porcentaje = 0.02;

        }else{

            porcentaje = 0.03;
        }

        double porcionKg =
                peso * porcentaje;

        double gramos =
                porcionKg * 1000;
        
        String recomendacion;

if(raza.toLowerCase().contains("bulldog")){

    recomendacion =
            "BARF Bulldog Premium";

}else if(raza.toLowerCase()
        .contains("criollo")){

    recomendacion =
            "BARF Criollo Activo";

}else if(edad < 1){

    recomendacion =
            "BARF Cachorro Growth";

}else if(edad >= 7){

    recomendacion =
            "BARF Senior Care";

}else{

    recomendacion =
            "BARF Energía Plus";
}

        model.addAttribute(
                "peso",
                peso
        );

        model.addAttribute(
                "edad",
                edad
        );

        model.addAttribute(
                "gramos",
                gramos
        );

        model.addAttribute(
        "raza",
        raza
);

model.addAttribute(
        "recomendacion",
        recomendacion
);

        return "resultado-barf";
    }
}