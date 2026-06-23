package com.petslab.ventas_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.petslab.ventas_service.dto.UsuarioResponseDto;

@FeignClient(
    name = "auth-service"
)
public interface AuthFeignClient {

    @GetMapping(
        "/auth/usuarios/{id}"
    )
    UsuarioResponseDto obtenerUsuario(
            @PathVariable Long id
    );

}