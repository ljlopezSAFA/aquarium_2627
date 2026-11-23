package es.safareyes.aquarium.servicios;


import es.safareyes.aquarium.conversores.UsuarioMapper;
import es.safareyes.aquarium.dtos.LoginDTO;
import es.safareyes.aquarium.dtos.LoginResponse;
import es.safareyes.aquarium.dtos.UsuarioDTO;
import es.safareyes.aquarium.excepciones.ReglaNegocioException;
import es.safareyes.aquarium.modelos.Rol;
import es.safareyes.aquarium.modelos.UsuarioAplicacion;
import es.safareyes.aquarium.repositorios.UsuarioAplicacionRepository;
import es.safareyes.aquarium.security.JWTService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class UsuarioAplicacionService implements UserDetailsService {

    private final PasswordEncoder passwordEncoder;
    private UsuarioAplicacionRepository repository;
    private UsuarioMapper mapper;
    private JWTService jwtService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findByEmailIgnoreCase(username)
                .orElseThrow(()-> new UsernameNotFoundException("No se ha econtrado el usuario"));
    }


    public void guardarUsuario(UsuarioDTO dto){

        if(!dto.password().equals(dto.confirmPassword())){
            throw new ReglaNegocioException("Las contraseñas no coinciden");
        }

        if(repository.existsByEmailIgnoreCase(dto.email())){
            throw new ReglaNegocioException("Ya existe un usuario con ese email");
        }

        UsuarioAplicacion usuarioGuardar = mapper.toEntity(dto);
        usuarioGuardar.setFechaAlta(LocalDateTime.now());
        usuarioGuardar.setRol(Rol.USUARIO);
        usuarioGuardar.setActivo(true);
        usuarioGuardar.setPassword(passwordEncoder.encode(dto.password()));

        repository.save(usuarioGuardar);
    }


    public LoginResponse login(LoginDTO dto){

        if(!repository.existsByEmailIgnoreCase(dto.email())){
            throw new ReglaNegocioException("No existe un usuario con ese email");
        }

        UsuarioAplicacion usuario = repository
                .findByEmailIgnoreCase(dto.email()).get();

        if(!passwordEncoder.matches(dto.password(), usuario.getPassword())){
            throw new ReglaNegocioException("Contraseña errónea");
        }

        String token = jwtService.generar(usuario);

        return new LoginResponse(token);


    }



}
