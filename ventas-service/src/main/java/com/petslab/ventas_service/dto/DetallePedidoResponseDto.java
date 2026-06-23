package com.petslab.ventas_service.dto;

import java.math.BigDecimal;

public record DetallePedidoResponseDto(

    Long productoId,

    String codigoProducto,

    String nombreProducto,

    Integer cantidad,

    BigDecimal precioUnitario,

    BigDecimal subtotal

) {}