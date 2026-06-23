package com.petslab.ventas_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petslab.ventas_service.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long>{

}