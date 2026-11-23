package es.safareyes.aquarium.controladores;


import es.safareyes.aquarium.dtos.LoginDTO;
import es.safareyes.aquarium.dtos.LoginResponse;
import es.safareyes.aquarium.dtos.UsuarioDTO;
import es.safareyes.aquarium.servicios.UsuarioAplicacionService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/usuarios")
public class UsuarioApliacionController {

    private UsuarioAplicacionService service;


    @PostMapping("/registro")
    public void registrarUsuario(@RequestBody  UsuarioDTO dto){
        service.guardarUsuario(dto);
    }


    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginDTO dto){
       return  service.login(dto);
    }





}
