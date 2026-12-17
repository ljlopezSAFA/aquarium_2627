package es.safareyes.aquarium.controladores;


import es.safareyes.aquarium.dtos.LoginDTO;
import es.safareyes.aquarium.dtos.TokenDTO;
import es.safareyes.aquarium.dtos.UsuarioDTO;
import es.safareyes.aquarium.dtos.UsuarioDatosDTO;
import es.safareyes.aquarium.servicios.UsuarioAplicacionService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@AllArgsConstructor
public class UsuarioController {

    private UsuarioAplicacionService service;


    @PostMapping("/registro")
    public void registrarUsuario(@Valid @RequestBody UsuarioDTO dto){
         service.registrarUsuario(dto);
    }
    @PostMapping("/login")
    public TokenDTO login(@Valid @RequestBody LoginDTO dto){
        return service.login(dto);
    }

    @GetMapping("/me")
    public UsuarioDatosDTO getDatos(@RequestHeader("Authorization") String authHeader){
      return service.loadUserByToken(authHeader);
    }







}
