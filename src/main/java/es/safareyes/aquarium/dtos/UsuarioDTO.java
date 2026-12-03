package es.safareyes.aquarium.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioDTO(
        @Email
        @NotBlank
        String email,
        @NotBlank
        String password,
        @NotBlank
        String nombre
) {
}
