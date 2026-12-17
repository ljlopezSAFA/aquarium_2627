package es.safareyes.aquarium.conversores;

import es.safareyes.aquarium.dtos.UsuarioDTO;
import es.safareyes.aquarium.dtos.UsuarioDatosDTO;
import es.safareyes.aquarium.modelos.UsuarioAplicacion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.security.core.userdetails.UserDetails;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "password", ignore = true)
    UsuarioAplicacion toEntity(UsuarioDTO dto);

    UsuarioDatosDTO toDTO(UsuarioAplicacion details);

}
