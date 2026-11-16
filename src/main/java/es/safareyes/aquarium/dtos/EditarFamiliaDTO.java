package es.safareyes.aquarium.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record EditarFamiliaDTO(



        String nombre,
        String descripcion,
        String orden,

        @Min(1)
        Short idOrganismo
) {
}
