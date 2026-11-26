package es.safareyes.aquarium.conversores;

import es.safareyes.aquarium.dtos.TipoOrganismoDatosDTO;
import es.safareyes.aquarium.modelos.catalogos.TipoOrganismo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TipoOrganismoMapper {

    TipoOrganismoDatosDTO toEntity(TipoOrganismo tipoOrganismo);

}
