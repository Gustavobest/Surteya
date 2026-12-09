package pe.surteya.backend.dto;

import pe.surteya.backend.model.Categoria;

public record CategoriaResponse (

        Long id,
        String nombre,
        String descripcion
){
    public static CategoriaResponse from(Categoria categoria){
        return  new CategoriaResponse(
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion()

        );
    }

}
