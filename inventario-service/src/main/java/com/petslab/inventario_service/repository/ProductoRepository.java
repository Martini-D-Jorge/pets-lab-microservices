package com.petslab.inventario_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petslab.inventario_service.model.Producto;
import java.util.Optional;

public interface ProductoRepository
        extends JpaRepository<Producto, Long> {

         Optional<Producto>
    findByCodigoProducto(
            String codigoProducto
    );       

}