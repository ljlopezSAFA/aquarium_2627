package es.safareyes.aquarium.servicios;

import es.safareyes.aquarium.conversores.FamiliaMapper;
import es.safareyes.aquarium.dtos.CrearFamiliaDTO;
import es.safareyes.aquarium.dtos.EditarFamiliaDTO;
import es.safareyes.aquarium.dtos.FamiliaDTO;
import es.safareyes.aquarium.excepciones.ElementoNoEncontrado;
import es.safareyes.aquarium.excepciones.ReglaNegocioException;
import es.safareyes.aquarium.modelos.Familia;
import es.safareyes.aquarium.modelos.catalogos.TipoOrganismo;
import es.safareyes.aquarium.repositorios.IFamiliaRepository;
import es.safareyes.aquarium.repositorios.ITipoOrganismoRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class FamiliaService {

    private IFamiliaRepository repository;
    private FamiliaMapper mapper;
    private ITipoOrganismoRepository tipoOrganismoRepository;


    public List<FamiliaDTO> consultarTodas() {
        return mapper.toDTO(repository.buscarActivasConTipoOrganismo());
    }


    public List<FamiliaDTO> filtrar(String nombre, String orden, Integer organismo) {
        return mapper.toDTO(repository.filtrar(nombre,orden, organismo));
    }



    public FamiliaDTO findById(Integer id) {
        Familia f = repository.findById(id)
                .orElseThrow(() -> new ElementoNoEncontrado("No se ha encontrado la Familia con el id" + id));

        return mapper.toDTO(f);
    }

    public void eliminar(Integer id) {
        Familia f = repository.findById(id)
                .orElseThrow(() -> new ElementoNoEncontrado("No se ha encontrado la Familia con el id" + id));

        repository.delete(f);
        log.info("Se ha eliminado la familia con id" + id);
    }



    public void crearFamilia(CrearFamiliaDTO dto){
        Familia familia = mapper.toEntity(dto);

        TipoOrganismo tipoOrganismo = tipoOrganismoRepository
                .findById(dto.idOrganismo())
                .orElseThrow(()-> new ElementoNoEncontrado("El organismo buscado no existe"));

        familia.setTipoOrganismo(tipoOrganismo);
        familia.setActiva(true);
        familia.setEspecies(new ArrayList<>());
        repository.save(familia);

    }


    public void eliminarFamilia(Integer id){

        Familia familia = repository.buscarFamiliaConTipoOrganismo(id)
                .orElseThrow(()-> new ElementoNoEncontrado("Estás intentando " +
                        "eliminar una familia que no existe"));


        TipoOrganismo tipoOrganismo = tipoOrganismoRepository
                .findById((short) 1).orElse(null);

        //Regla de negocio
        if(familia.getTipoOrganismo().equals(tipoOrganismo)){
            throw new ReglaNegocioException("No se puede borrar una familia de PEZ");
        }else{
            repository.deleteById(id);
        }

    }



    public void eliminarFamiliaLogico(Integer id){

        Familia familia = repository.buscarFamiliaConTipoOrganismo(id)
                .orElseThrow(()-> new ElementoNoEncontrado("La familia que estás intentando borrar no existe"));

        TipoOrganismo tipoOrganismo = tipoOrganismoRepository
                .findById((short) 1).orElse(null);

        //Regla de negocio
        if(familia.getTipoOrganismo().equals(tipoOrganismo)){
            throw new ReglaNegocioException("No se puede borrar una familia de PEZ");
        }else{
            familia.setActiva(false);
            repository.save(familia);
        }

    }




    public void editarFamilia(Integer id, EditarFamiliaDTO dto){


        Familia familia = repository.findById(id).orElseThrow(
                ()-> new ElementoNoEncontrado("No existe la familia que quieres editar")
        );

        if(familia != null){

            mapper.editarDatos(familia, dto);

            //RELACIONES
            TipoOrganismo tipoOrganismo = tipoOrganismoRepository
                    .findById(dto.idOrganismo())
                    .orElseThrow(()-> new ElementoNoEncontrado("El organismo buscado no existe"));

            familia.setTipoOrganismo(tipoOrganismo);


            repository.save(familia);

        }






    }






















//    @Transactional
//    public FamiliaDTO crear(CrearFamiliaDTO dto) {
//
//        if (repository.existsByNombreIgnoreCase(dto.nombre())) {
//            throw new ElementoDuplicado("Ya existe una familia con el nombre " + dto.nombre());
//        }
//
//        TipoOrganismo tipoOrganismo = tipoOrganismoRepository.findById(dto.idOrganismo())
//                .orElseThrow(() -> new ElementoNoEncontrado(
//                        "No existe el tipo de organismo con el id " + dto.idOrganismo()));
//
//        Familia familia = mapper.toEntity(dto);
//        familia.setTipoOrganismo(tipoOrganismo);
//
//        return mapper.toDTO(repository.save(familia));
//    }

}
