package pe.surteya.backend.dto;
import pe.surteya.backend.model.Producto;

import java.math.BigDecimal;

public record ProductoResponse (

        Long id,

        String nombre,

        String descripcion,

        BigDecimal precio,

        Integer stock,

        Long categoriaId,

        String categoriaNombre

){
    public static ProductoResponse from(Producto producto){
        return new ProductoResponse(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getCategoria().getId(),
                producto.getCategoria().getNombre()
        );
    }

}
