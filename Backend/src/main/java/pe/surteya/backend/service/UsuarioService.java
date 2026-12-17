package pe.surteya.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.surteya.backend.dto.LoginRequest;
import pe.surteya.backend.dto.LoginResponse;
import pe.surteya.backend.dto.RegistroRequest;
import pe.surteya.backend.dto.UsuarioResponse;
import pe.surteya.backend.exception.CredencialesInvalidasException;
import pe.surteya.backend.exception.EmailYaRegistradoException;
import pe.surteya.backend.model.Rol;
import pe.surteya.backend.model.Usuario;
import pe.surteya.backend.repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public UsuarioResponse registrar(RegistroRequest request) {
        String email = request.email().trim().toLowerCase();

        if (request.rol() == Rol.ADMIN) {
            throw new IllegalArgumentException("No se puede registrar como ADMIN");
        }

        if (usuarioRepository.existsByEmail(email)) {
            throw new EmailYaRegistradoException(email);
        }

        Usuario usuario = Usuario.builder()
                .nombre(request.nombre().trim())
                .email(email)
                .passwordHash(passwordEncoder.encode(request.password()))
                .telefono(request.telefono())
                .rol(request.rol())
                .build();

        Usuario guardado = usuarioRepository.save(usuario);
        return UsuarioResponse.from(guardado);
    }

    @Transactional
    public LoginResponse login (LoginRequest request){

        Usuario usuario = usuarioRepository.findByEmail(request.email().toLowerCase().trim())
                .orElseThrow(CredencialesInvalidasException::new);




        if (!passwordEncoder.matches(request.contrasenia(),usuario.getPasswordHash())){
            throw new CredencialesInvalidasException();
        }

        String token = jwtService.generacionToken(usuario);


        return LoginResponse.from(usuario , token);



    }




}