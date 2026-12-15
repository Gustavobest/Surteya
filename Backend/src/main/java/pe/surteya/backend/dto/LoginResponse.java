package pe.surteya.backend.dto;

import pe.surteya.backend.model.Rol;
import pe.surteya.backend.model.Usuario;

public record LoginResponse (


         String nombre,
         String email ,
         Rol rol

){

    public static LoginResponse from (Usuario usuario){

        return new LoginResponse(

                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol()

        );



    }


}
