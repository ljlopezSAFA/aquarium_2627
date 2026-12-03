package es.safareyes.aquarium.repositorios;


import es.safareyes.aquarium.modelos.UsuarioAplicacion;
import org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUsuarioAplicacionRepository extends JpaRepository<UsuarioAplicacion, Integer> {


    UsuarioAplicacion findUsuarioAplicacionByEmail(String email);

    Boolean existsByEmailEqualsIgnoreCase(String email);


}
