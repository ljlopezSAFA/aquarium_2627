package es.safareyes.aquarium.controladores;

import es.safareyes.aquarium.dtos.TipoOrganismoDTO;
import es.safareyes.aquarium.servicios.TipoOrganismoService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/organismos")
@AllArgsConstructor
public class TipoOrganismoController{


    private TipoOrganismoService service;

    @GetMapping
    public List<TipoOrganismoDTO> todos(){
        return service.buscarTodos();
    }



}
