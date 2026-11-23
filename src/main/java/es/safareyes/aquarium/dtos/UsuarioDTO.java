package es.safareyes.aquarium.dtos;

public record UsuarioDTO(
        String email,
        String password,
        String confirmPassword,
        String nombre
) {
}
