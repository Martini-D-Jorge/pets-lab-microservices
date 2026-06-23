package com.petslab.ventas_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.petslab.ventas_service.client.InventarioFeignClient;
import com.petslab.ventas_service.dto.DetallePedidoResponseDto;
import com.petslab.ventas_service.dto.ProductoResponseDto;
import com.petslab.ventas_service.dto.StockMessageDto;
import com.petslab.ventas_service.messaging.RabbitProducer;
import com.petslab.ventas_service.model.DetallePedido;
import com.petslab.ventas_service.repository.DetallePedidoRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class DetallePedidoService {

    private final
    DetallePedidoRepository repository;
    private final InventarioFeignClient inventarioFeignClient;
    private final RabbitProducer rabbitProducer;

    

    public List<DetallePedidoResponseDto>
listarDetalles(
        Long pedidoId
) {

    return repository
            .findByPedidoId(
                    pedidoId
            )
            .stream()
            .map(detalle -> {

                ProductoResponseDto producto =
                        inventarioFeignClient
                                .obtenerProducto(
                                        detalle.getProductoId()
                                );

                return new DetallePedidoResponseDto(

                        detalle.getProductoId(),

                        producto.codigoProducto(),

                        producto.nombre(),

                        detalle.getCantidad(),

                        detalle.getPrecioUnitario(),

                        detalle.getSubtotal()

                );

            })
            .toList();

}

        public DetallePedido guardarDetalle(
        DetallePedido detalle
        ){

        DetallePedido detalleGuardado =

                repository.save(
                        detalle
                );

        rabbitProducer.enviarStock(

                new StockMessageDto(

                        detalle.getProductoId(),

                        detalle.getCantidad()

                )

        );

        return detalleGuardado;

        }

}
