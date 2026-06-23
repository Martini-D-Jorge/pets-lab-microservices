package com.petslab.inventario_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.petslab.inventario_service.dto.ActualizarStockDto;
import com.petslab.inventario_service.dto.ProductoDto;
import com.petslab.inventario_service.model.Producto;
import com.petslab.inventario_service.service.ProductoService;

@RestController
@RequestMapping("/inventario/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

        @GetMapping
    public List<ProductoDto> listarProductos() {

        return productoService
                .listarProductosDto();

    }

        @GetMapping("/{id}")
    public ResponseEntity<ProductoDto> obtenerProducto(
            @PathVariable Long id) {

        ProductoDto producto =
                productoService.obtenerProductoDtoPorId(id);

        if(producto == null){

            return ResponseEntity.notFound()
                    .build();

        }

        return ResponseEntity.ok(
                producto
        );
    }

    @PostMapping
    public Producto guardarProducto(@RequestBody Producto producto) {
        return productoService.guardarProducto(producto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(
        @PathVariable Long id,
        @RequestBody Producto producto) {

    Producto productoActualizado =
            productoService.actualizarProducto(id, producto);

    if (productoActualizado == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(productoActualizado);
}

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {

        productoService.eliminarProducto(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/descontar-stock")
    public ResponseEntity<?> descontarStock(

        @RequestBody
        ActualizarStockDto dto

        ){

            try{

                return ResponseEntity.ok(

                        productoService
                                .descontarStock(

                                        dto.productoId(),

                                        dto.cantidad()

                                )

                );

            }catch(
                    IllegalArgumentException ex
            ){

                return ResponseEntity
                        .badRequest()
                        .body(
                                ex.getMessage()
                        );

            }

    }

}