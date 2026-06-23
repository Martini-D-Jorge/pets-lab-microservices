package com.petslab.auth_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petslab.auth_service.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {


     Optional<Usuario> findByCorreo(String correo);

    Optional<Usuario> findByRuc(String ruc);

}
