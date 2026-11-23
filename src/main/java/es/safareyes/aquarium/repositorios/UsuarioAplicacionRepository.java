package es.safareyes.aquarium.repositorios;

import es.safareyes.aquarium.modelos.UsuarioAplicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioAplicacionRepository extends JpaRepository<UsuarioAplicacion, Integer> {

    Optional<UsuarioAplicacion> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);


}
