package ec.edu.uce.avanzada.application;

import java.lang.annotation.Inherited;

import ec.edu.uce.avanzada.domain.model.PapeletaVotacion;
import ec.edu.uce.avanzada.domain.model.Persona;
import ec.edu.uce.avanzada.domain.repository.PapeletaVotacionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PapeletaVotacionService {
    @Inject
    private PapeletaVotacionRepository papeletaVotacionRepository;

    public PapeletaVotacion buscarPorId(Integer id){
        return  this.papeletaVotacionRepository.buscarPorId(id);
     }
    public void eliminar(Integer id){
        this.papeletaVotacionRepository.eliminar(id);
    }
    public void actualizar (PapeletaVotacion papeletaVotacion){
        this.papeletaVotacionRepository.actualizar(papeletaVotacion);
    }
    public void insertar (PapeletaVotacion papeletaVotacion){
        this.papeletaVotacionRepository.insertar(papeletaVotacion);
    }


}
