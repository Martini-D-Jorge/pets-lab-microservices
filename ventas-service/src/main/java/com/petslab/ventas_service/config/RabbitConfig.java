package com.petslab.ventas_service.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String STOCK_QUEUE =
            "stock.queue";

    @Bean
    Queue stockQueue(){

        return new Queue(
                STOCK_QUEUE,
                true
        );

    }

    @Bean
    public JacksonJsonMessageConverter
    messageConverter(){

        return new JacksonJsonMessageConverter();

    }

}
