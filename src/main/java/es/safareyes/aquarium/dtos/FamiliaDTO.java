package es.safareyes.aquarium.dtos;

public record FamiliaDTO(
        Integer id, String nombre, String descripcion, TipoOrganismoDTO tipoOrganismo
) {
}
