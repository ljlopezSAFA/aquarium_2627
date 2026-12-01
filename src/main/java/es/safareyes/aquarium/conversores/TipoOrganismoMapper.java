package es.safareyes.aquarium.conversores;

import es.safareyes.aquarium.dtos.TipoOrganismoDTO;
import es.safareyes.aquarium.modelos.catalogos.TipoOrganismo;
import org.mapstruct.Mapper;
import java.util.*;

@Mapper(componentModel = "spring")
public interface TipoOrganismoMapper {

    TipoOrganismoDTO toDTO(TipoOrganismo entity);

    List<TipoOrganismoDTO> toDTO(List<TipoOrganismo> tipoOganismo);


}
