package com.petslab.ventas_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.petslab.ventas_service.client.AuthFeignClient;
import com.petslab.ventas_service.dto.PedidoResponseDto;
import com.petslab.ventas_service.dto.UsuarioResponseDto;
import com.petslab.ventas_service.model.Pedido;
import com.petslab.ventas_service.repository.PedidoRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final AuthFeignClient authFeignClient;


    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    public Pedido obtenerPedidoPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElse(null);
    }

    public Pedido guardarPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    public Pedido actualizarPedido(Long id, Pedido pedidoActualizado) {

        return pedidoRepository.findById(id)
                .map(pedido -> {

                    pedido.setFecha(pedidoActualizado.getFecha());
                    pedido.setClienteId(pedidoActualizado.getClienteId());
                    pedido.setTotal(pedidoActualizado.getTotal());
                    pedido.setEstado(pedidoActualizado.getEstado());

                    return pedidoRepository.save(pedido);
                })
                .orElse(null);
    }

    public void eliminarPedido(Long id) {
        pedidoRepository.deleteById(id);
    }

    public List<PedidoResponseDto>
    listarPedidosDto() {

    return pedidoRepository
            .findAll()
            .stream()
            .map(pedido -> {

                UsuarioResponseDto usuario =
                        authFeignClient
                                .obtenerUsuario(
                                        pedido.getClienteId()
                                );

                return new PedidoResponseDto(

                        pedido.getId(),

                        pedido.getFecha(),

                        pedido.getClienteId(),

                        usuario.razonSocial(),

                        pedido.getTotal(),

                        pedido.getEstado().name()

                );

            })
                .toList();

    }
}