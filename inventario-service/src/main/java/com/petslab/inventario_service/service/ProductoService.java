package com.petslab.inventario_service.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import java.util.Optional;
import com.petslab.inventario_service.dto.ProductoDto;
import com.petslab.inventario_service.model.Producto;
import com.petslab.inventario_service.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    
    public Producto obtenerProductoPorId(Long id) {
        return productoRepository.findById(id)
                .orElse(null);
    }

    
    public Producto guardarProducto(
        Producto producto
) {

    Optional<Producto> existente =

            productoRepository
                    .findByCodigoProducto(
                            producto.getCodigoProducto()
                    );

    if(existente.isPresent()){

        Producto productoExistente =
                existente.get();

        if(!productoExistente.getActivo()){

            throw new RuntimeException(
                    "Ya existe un producto inactivo con el código "
                            + producto.getCodigoProducto()
                            + ". Debe reactivarlo."
            );

        }

        throw new RuntimeException(
                "Ya existe un producto con el código "
                        + producto.getCodigoProducto()
        );

    }

    return productoRepository.save(
            producto
    );

}

    public Producto actualizarProducto(Long id, Producto productoActualizado) {

    return productoRepository.findById(id)
            .map(producto -> {

                producto.setNombre(productoActualizado.getNombre());
                producto.setDescripcion(productoActualizado.getDescripcion());
                producto.setPrecio(productoActualizado.getPrecio());
                producto.setStock(productoActualizado.getStock());
                producto.setCategoria(productoActualizado.getCategoria());
                producto.setCodigoProducto(productoActualizado.getCodigoProducto());
                producto.setLote(productoActualizado.getLote());
                producto.setFechaVencimiento(productoActualizado.getFechaVencimiento());
                producto.setEspecie(productoActualizado.getEspecie());
                producto.setActivo(productoActualizado.getActivo());

                return productoRepository.save(producto);
            })
            .orElse(null);
}
    
    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }

        private ProductoDto convertirADto(
            Producto producto) {

        return new ProductoDto(

                producto.getId(),

                producto.getNombre(),

                producto.getDescripcion(),

                producto.getPrecio(),

                producto.getStock(),

                producto.getCategoria() != null
                        ? producto.getCategoria().name()
                        : null,

                producto.getCodigoProducto(),

                producto.getLote(),

                producto.getFechaVencimiento(),

                producto.getEspecie() != null
                        ? producto.getEspecie().name()
                        : null,

                producto.getActivo()
        );
    }

        public List<ProductoDto> listarProductosDto() {

        return productoRepository.findAll()
                .stream()
                .map(this::convertirADto)
                .collect(Collectors.toList());

    }

        public ProductoDto obtenerProductoDtoPorId(
            Long id) {

        Producto producto =
                productoRepository.findById(id)
                        .orElse(null);

        if(producto == null){

            return null;

        }

        return convertirADto(
                producto
        );
    }

    public Producto descontarStock(

        Long productoId,

        Integer cantidad

        ){

            Producto producto =

                    productoRepository
                            .findById(productoId)
                            .orElseThrow(
                                    () -> new RuntimeException(
                                            "Producto no encontrado"
                                    )
                            );

            if(
                    producto.getStock() < cantidad
            ){

                throw new IllegalArgumentException(
                    "Stock insuficiente"
            );

            }

            producto.setStock(

                    producto.getStock() - cantidad

            );

            return productoRepository.save(
                    producto
            );

        }



}