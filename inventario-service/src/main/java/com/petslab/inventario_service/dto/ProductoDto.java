package com.petslab.inventario_service.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ProductoDto(

    Long id,

    String nombre,

    String descripcion,

    BigDecimal precio,

    Integer stock,

    String categoria,

    String codigoProducto,

    String lote,

    LocalDate fechaVencimiento,

    String especie,

    Boolean activo

) {}