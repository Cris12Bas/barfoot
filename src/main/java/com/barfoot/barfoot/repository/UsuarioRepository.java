package com.barfoot.barfoot.repository;

import com.barfoot.barfoot.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository
        extends JpaRepository<Usuario,Integer> {
                
                Usuario findByCorreo(String correo);
}