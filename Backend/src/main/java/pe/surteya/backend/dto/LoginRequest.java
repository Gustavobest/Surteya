package pe.surteya.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(

        @NotBlank(message = "Ingrese su Email")
        @Size(max = 50 , message = "el gmail no puede ser mas de 50 caracteres")
        String email,

        @NotBlank(message = "ingrese su contraseña")
        @Size( max = 50 , message = " la contraseña no puede ser mas de 50 caracteres")
        String contrasenia

) {}
