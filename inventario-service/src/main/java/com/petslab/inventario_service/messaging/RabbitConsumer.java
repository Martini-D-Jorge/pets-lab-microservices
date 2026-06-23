package com.petslab.inventario_service.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.petslab.inventario_service.dto.StockMessageDto;
import com.petslab.inventario_service.service.ProductoService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RabbitConsumer {

    private final ProductoService productoService;

    @RabbitListener(
            queues = "stock.queue"
    )
    public void consumirStock(

            StockMessageDto dto

    ){

        productoService.descontarStock(

                dto.productoId(),

                dto.cantidad()

        );

        System.out.println(

                "Stock descontado -> Producto: "

                + dto.productoId()

                + " Cantidad: "

                + dto.cantidad()

        );

    }

}