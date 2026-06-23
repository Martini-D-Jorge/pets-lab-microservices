package com.petslab.auth_service.service;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.petslab.auth_service.dto.LoginRequest;
import com.petslab.auth_service.dto.LoginResponse;
import com.petslab.auth_service.dto.UsuarioDto;
import com.petslab.auth_service.model.Usuario;
import com.petslab.auth_service.repository.UsuarioRepository;
import com.petslab.auth_service.security.JwtService;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UsuarioService(
        UsuarioRepository usuarioRepository,
        BCryptPasswordEncoder passwordEncoder,
        JwtService jwtService) {

    this.usuarioRepository = usuarioRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtService = jwtService;
}

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public Usuario obtenerUsuarioPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElse(null);
    }

    public Usuario guardarUsuario(Usuario usuario) {

    usuario.setPassword(
            passwordEncoder.encode(
                    usuario.getPassword()));

    return usuarioRepository.save(usuario);
    }

    public Usuario actualizarUsuario(Long id, Usuario usuarioActualizado) {

        return usuarioRepository.findById(id)
                .map(usuario -> {

                    usuario.setRazonSocial(usuarioActualizado.getRazonSocial());
                    usuario.setRuc(usuarioActualizado.getRuc());
                    usuario.setCorreo(usuarioActualizado.getCorreo());
                    usuario.setPassword(usuarioActualizado.getPassword());
                    usuario.setRol(usuarioActualizado.getRol());
                    usuario.setActivo(usuarioActualizado.getActivo());

                    return usuarioRepository.save(usuario);
                })
                .orElse(null);
    }

    public void eliminarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }

    public LoginResponse login(LoginRequest request) {

    Usuario usuario = usuarioRepository
            .findByCorreo(request.getCorreo())
            .orElse(null);

    if (usuario == null) {
        return new LoginResponse(
                "Usuario no encontrado",
                null,
                null,
                null);
    }

    if (!passwordEncoder.matches(
            request.getPassword(),
            usuario.getPassword())) {

        return new LoginResponse(
                "Contraseña incorrecta",
                null,
                null,
                null);
    }

    String token = jwtService.generarToken(
            usuario.getCorreo());

    return new LoginResponse(
            "Login correcto",
            usuario.getRazonSocial(),
            usuario.getRol().name(),
            token);
}

private UsuarioDto convertirADto(
        Usuario usuario){

    return new UsuarioDto(

            usuario.getId(),

            usuario.getRazonSocial()

    );

}

public UsuarioDto obtenerUsuarioDtoPorId(
        Long id){

    Usuario usuario =
            usuarioRepository
                    .findById(id)
                    .orElse(null);

    if(usuario == null){

        return null;

    }

    return convertirADto(
            usuario
    );

}

}