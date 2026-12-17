package es.safareyes.aquarium.servicios;


import es.safareyes.aquarium.conversores.UsuarioMapper;
import es.safareyes.aquarium.dtos.LoginDTO;
import es.safareyes.aquarium.dtos.TokenDTO;
import es.safareyes.aquarium.dtos.UsuarioDTO;
import es.safareyes.aquarium.dtos.UsuarioDatosDTO;
import es.safareyes.aquarium.excepciones.ReglaNegocioException;
import es.safareyes.aquarium.modelos.Rol;
import es.safareyes.aquarium.modelos.UsuarioAplicacion;
import es.safareyes.aquarium.repositorios.IUsuarioAplicacionRepository;
import es.safareyes.aquarium.seguridad.JWTService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
@AllArgsConstructor
public class UsuarioAplicacionService implements UserDetailsService {

    private final PasswordEncoder passwordEncoder;
    private IUsuarioAplicacionRepository repository;
    private UsuarioMapper mapper;
    private JWTService jwtService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findUsuarioAplicacionByEmail(username);
    }

    public UsuarioAplicacion loadByUsername(String username){
        return repository.findUsuarioAplicacionByEmail(username);
    }


    public void registrarUsuario(UsuarioDTO dto) {

        if (repository.existsByEmailEqualsIgnoreCase(dto.email())) {
            throw new ReglaNegocioException("Ya hay un usuario con ese email");
        }

        UsuarioAplicacion nuevoUsuario = mapper.toEntity(dto);
        nuevoUsuario.setPassword(passwordEncoder.encode(dto.password()));
        nuevoUsuario.setActivo(true);
        nuevoUsuario.setRol(Rol.USUARIO);
        nuevoUsuario.setFechaAlta(LocalDateTime.now());

        repository.save(nuevoUsuario);

    }


    public TokenDTO login(LoginDTO dto) {

        UsuarioAplicacion usuario = repository
                .findUsuarioAplicacionByEmail(dto.email());

        if (usuario != null) {

            //Comprobar que las constraseñas coinciden
            if (passwordEncoder.matches(dto.password(), usuario.getPassword())) {

                String token = jwtService.generar(usuario);
                return new TokenDTO(token);

            } else {

                return new TokenDTO("Las constraseñas no coinciden");
            }

        }
        return new TokenDTO("No se ha podido generar el Token");

    }


    public UsuarioDatosDTO loadUserByToken(String authHeader) {
        Jwt token = jwtService.validar(authHeader.substring("Bearer ".length()));
        UsuarioAplicacion usuario = loadByUsername(Objects.requireNonNull(token.getSubject()));
        return mapper.toDTO(usuario);

    }






}
