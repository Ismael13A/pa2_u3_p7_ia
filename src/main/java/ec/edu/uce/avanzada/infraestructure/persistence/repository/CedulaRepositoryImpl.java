package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Cedula;
import ec.edu.uce.avanzada.domain.repository.CedulaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class CedulaRepositoryImpl implements CedulaRepository{

    @Inject
    private EntityManager entityManager;

    @Override
    public Cedula buscarPorId(Integer id) {
        return this.entityManager.find(Cedula.class, id);
    }

    @Override
    public void eliminar(Integer id) {
         Cedula cedula = this.entityManager.find(Cedula.class, id);
        if (cedula !=null){
         this.entityManager.remove(cedula);
        }

    }

    @Override
    public void actualizar(Cedula cedula) {
     this.entityManager.merge(cedula);    
    }

    @Override
    public void insertar(Cedula cedula) {
     this.entityManager.persist(cedula); 
    }

}
