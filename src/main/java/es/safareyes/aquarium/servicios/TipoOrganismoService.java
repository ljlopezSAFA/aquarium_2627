package es.safareyes.aquarium.servicios;

import es.safareyes.aquarium.conversores.TipoOrganismoMapper;
import es.safareyes.aquarium.dtos.TipoOrganismoDTO;
import es.safareyes.aquarium.modelos.catalogos.TipoOrganismo;
import es.safareyes.aquarium.repositorios.ITipoOrganismoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TipoOrganismoService {

    private ITipoOrganismoRepository repository;
    private TipoOrganismoMapper mapper;


    public List<TipoOrganismoDTO> buscarTodos(){
         return mapper.toDTO(repository.findAll());
    }









}
