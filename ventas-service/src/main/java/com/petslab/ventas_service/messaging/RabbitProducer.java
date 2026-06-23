package com.petslab.ventas_service.messaging;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.petslab.ventas_service.config.RabbitConfig;
import com.petslab.ventas_service.dto.StockMessageDto;

@Service
public class RabbitProducer {

    private final RabbitTemplate rabbitTemplate;

    public RabbitProducer(
            RabbitTemplate rabbitTemplate
    ) {

        this.rabbitTemplate =
                rabbitTemplate;

    }

    public void enviarStock(

            StockMessageDto dto

    ){

        rabbitTemplate.convertAndSend(

                RabbitConfig.STOCK_QUEUE,

                dto

        );

    }

}