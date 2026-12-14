package es.safareyes.aquarium.repositorios;


import es.safareyes.aquarium.dtos.EspeciesPorFamilia;
import es.safareyes.aquarium.modelos.Familia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IFamiliaRepository extends JpaRepository<Familia, Integer> {

    Boolean existsByNombreIgnoreCase(String nombre);


    @Query(nativeQuery = true, value = "select f.nombre as familia, count(e.*) as especies  from especie e \n" +
            "join familia f on e.id_familia  = f.id \n" +
            "group by f.nombre")
    List<EspeciesPorFamilia> buscarNumeroEspeciesPorFamilia();


    @Query("""
            select f from Familia f
            join fetch f.tipoOrganismo
            where (cast(:nombre as string) is null
                   or lower(f.nombre) like lower(concat('%', cast(:nombre as string), '%')))
              and (cast(:orden as string) is null
                   or lower(f.orden) like lower(concat('%', cast(:orden as string), '%')))
              and (:organismo is null or f.tipoOrganismo.id = :organismo)
                         and f.activa
            order by f.nombre
            """)
    List<Familia> filtrar(@Param("nombre") String nombre,
                          @Param("orden") String orden,
                          @Param("organismo") Integer organismo);


    @Query("select f from Familia f" +
            " join fetch f.tipoOrganismo" +
            " where f.id = :id")
    Optional<Familia> buscarFamiliaConTipoOrganismo(@Param("id") Integer id);


    @Query("select f from Familia f" +
            " join fetch f.tipoOrganismo" +
            " where f.activa")
    List<Familia> buscarActivasConTipoOrganismo();


}
