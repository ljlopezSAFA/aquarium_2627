package es.safareyes.aquarium.conversores;


import es.safareyes.aquarium.dtos.UsuarioDTO;
import es.safareyes.aquarium.modelos.UsuarioAplicacion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "password", ignore = true)
    UsuarioAplicacion toEntity(UsuarioDTO dto);


}
