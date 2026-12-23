package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.PapeletaVotacion;

public interface PapeletaVotacionRepository {

    public PapeletaVotacion buscarPorId(Integer id);
    public void eliminar(Integer id);
    public void actualizar (PapeletaVotacion papeletaVotacion);
    public void insertar (PapeletaVotacion papeletaVotacion);


}
