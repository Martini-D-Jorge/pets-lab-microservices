package com.petslab.ventas_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petslab.ventas_service.dto.DetallePedidoResponseDto;
import com.petslab.ventas_service.model.DetallePedido;
import com.petslab.ventas_service.service.DetallePedidoService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping(
    "/ventas/detalles"
)
public class DetallePedidoController {

    private final
    DetallePedidoService service;

    public DetallePedidoController(
            DetallePedidoService service) {

        this.service = service;

    }

    @GetMapping("/pedido/{pedidoId}")
    public List<DetallePedidoResponseDto>
    obtenerDetallePedido(

        @PathVariable Long pedidoId

    ){

        return service
                .listarDetalles(
                        pedidoId
                );

    }

    @PostMapping
    public DetallePedido guardarDetalle(

            @RequestBody
            DetallePedido detalle

    ){

        return service.guardarDetalle(
                detalle
        );

    }

}
