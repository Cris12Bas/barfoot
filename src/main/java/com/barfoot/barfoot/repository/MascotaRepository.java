package com.barfoot.barfoot.repository;

import com.barfoot.barfoot.model.Mascota;

import org.springframework.data.jpa.repository
        .JpaRepository;

public interface MascotaRepository
extends JpaRepository<Mascota,Integer>{

}