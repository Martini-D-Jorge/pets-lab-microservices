package com.petslab.ventas_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.petslab.ventas_service.dto.ProductoResponseDto;

@FeignClient(
    name = "inventario-service"
)
public interface InventarioFeignClient {

    @GetMapping(
        "/inventario/productos/{id}"
    )
    ProductoResponseDto obtenerProducto(
        @PathVariable Long id
    );

}