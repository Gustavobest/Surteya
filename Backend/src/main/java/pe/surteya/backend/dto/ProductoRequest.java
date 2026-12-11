package pe.surteya.backend.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductoRequest (

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 50, message = "El nombre no puede tener mas de 50 caracteres")
        String nombre,

        @Size(max = 250, message = "La descripcion no puede tener mas de 250 caracteres")
        String descripcion,

        @Positive
        @NotNull(message = "El precio no puede estar vacio")
        BigDecimal precio,

        @PositiveOrZero
        @NotNull(message = "El stock no puede estar vacio")
        Integer stock,


        @NotNull(message = "La categoria ID no puede estar vacia")
        Long categoriaId

)
{}
