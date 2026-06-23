package com.petslab.ventas_service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoResponseDto(

    Long id,

    LocalDateTime fecha,

    Long clienteId,

    String razonSocial,

    BigDecimal total,

    String estado

) {}