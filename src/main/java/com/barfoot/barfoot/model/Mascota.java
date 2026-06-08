package com.barfoot.barfoot.model;

import jakarta.persistence.*;

@Entity
@Table(name="mascotas")

public class Mascota {

    @Id

    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )

    @Column(name="id_mascota")
    private Integer idMascota;

    private String nombre;

    private String raza;

    private Double peso;

    private Integer edad;

    @ManyToOne

    @JoinColumn(name="id_usuario")

    private Usuario usuario;

    public Integer getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(
            Integer idMascota
    ) {
        this.idMascota = idMascota;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(
            String nombre
    ) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(
            String raza
    ) {
        this.raza = raza;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(
            Double peso
    ) {
        this.peso = peso;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(
            Integer edad
    ) {
        this.edad = edad;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(
            Usuario usuario
    ) {
        this.usuario = usuario;
    }
}