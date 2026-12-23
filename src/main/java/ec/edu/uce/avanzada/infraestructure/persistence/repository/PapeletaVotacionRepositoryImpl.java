package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.PapeletaVotacion;
import ec.edu.uce.avanzada.domain.repository.PapeletaVotacionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class PapeletaVotacionRepositoryImpl implements PapeletaVotacionRepository{

     @Inject
    private EntityManager entityManager;

    @Override
    public PapeletaVotacion buscarPorId(Integer id) {
           return this.entityManager.find(PapeletaVotacion.class, id);

    }

    @Override
    public void eliminar(Integer id) {
      PapeletaVotacion papeletaVotacion = this.entityManager.find(PapeletaVotacion.class, id);
        if (papeletaVotacion !=null){
         this.entityManager.remove(papeletaVotacion);
        }
    }

    @Override
    public void actualizar(PapeletaVotacion papeletaVotacion) {
              this.entityManager.merge(papeletaVotacion);

    }

    @Override
    public void insertar(PapeletaVotacion papeletaVotacion) {
       this.entityManager.persist(papeletaVotacion);
    }

}
