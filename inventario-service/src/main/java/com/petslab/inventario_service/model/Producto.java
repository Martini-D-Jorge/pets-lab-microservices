package com.petslab.inventario_service.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.petslab.inventario_service.model.enums.CategoriaProducto;
import com.petslab.inventario_service.model.enums.Especie;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false)
    private Integer stock;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private CategoriaProducto categoria;

    @Column(unique = true, length = 50)
    private String codigoProducto;

    @Column(length = 50)
    private String lote;

    private LocalDate fechaVencimiento;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private Especie especie;

    @Column(nullable = false)
    private Boolean activo;
}