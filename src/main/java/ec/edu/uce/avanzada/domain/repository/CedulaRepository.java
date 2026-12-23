package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Cedula;

public interface CedulaRepository {

    public Cedula buscarPorId(Integer id);
    public void eliminar(Integer id);
    public void actualizar (Cedula cedula);
    public void insertar (Cedula cedula);

}
