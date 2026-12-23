package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Cedula;
import ec.edu.uce.avanzada.domain.model.Persona;
import ec.edu.uce.avanzada.domain.repository.CedulaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CedulaService {
    @Inject
    private CedulaRepository cedulaRepository;
    public Cedula buscarPorId(Integer id){
        return  this.cedulaRepository.buscarPorId(id);
     }
    public void eliminar(Integer id){
        this.cedulaRepository.eliminar(id);
    }
    public void actualizar (Cedula cedula){
        this.cedulaRepository.actualizar(cedula);
    }
    public void insertar (Cedula cedula){
        this.cedulaRepository.insertar(cedula);
    }

}
