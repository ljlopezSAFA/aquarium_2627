package es.safareyes.aquarium.dtos;
import java.util.*;

public record FamiliaDTO(
        Integer id,
        String nombre,
        String ordenFamilia,
        List<EspecieDatosDTO> especies,
        TipoOrganismoDatosDTO tipoOrganismo
) {
}
