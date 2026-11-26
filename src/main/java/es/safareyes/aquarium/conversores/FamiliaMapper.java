package es.safareyes.aquarium.conversores;

import es.safareyes.aquarium.dtos.CrearFamiliaDTO;
import es.safareyes.aquarium.dtos.EditarFamiliaDTO;
import es.safareyes.aquarium.dtos.FamiliaDTO;
import es.safareyes.aquarium.modelos.Familia;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.*;

@Mapper(componentModel = "spring", uses = {TipoOrganismoMapper.class, EspecieMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface FamiliaMapper {


//    Familia toEntity(FamiliaDTO dto);

    @Mapping(source = "orden", target = "ordenFamilia")
    @Mapping(source = "especies", target = "especies")
    @Mapping(source = "tipoOrganismo", target = "tipoOrganismo")
    FamiliaDTO toDTO(Familia entity);

//    List<Familia> toEntity(List<FamiliaDTO> dto);

    List<FamiliaDTO> toDTO(List<Familia> entity);


    @Mapping(target = "tipoOrganismo", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "especies", ignore = true)
    Familia toEntity(CrearFamiliaDTO dto);


    @Mapping(target = "tipoOrganismo", ignore = true)
    @Mapping(target = "especies", ignore = true)
    @Mapping(target = "id", ignore = true)
    void editarDatos(@MappingTarget  Familia familia, EditarFamiliaDTO dto);









//    @Mapping(target = "id",            ignore = true)
//    @Mapping(target = "tipoOrganismo", ignore = true)
//    @Mapping(target = "especies",      ignore = true)
//    Familia toEntity(CrearFamiliaDTO dto);



}
