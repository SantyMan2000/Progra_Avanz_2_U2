package ec.edu.uce.infraestructure.repository;

import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.repository.MateriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class MateriaRepositoryImpl implements MateriaRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional // Requerido para operaciones de escritura (INSERT)
    public void crear(Materia materia) {
        this.em.persist(materia);
    }

    @Override
    public Materia buscarPorId(Integer id) {
        // em.find devuelve null si no encuentra el registro
        return this.em.find(Materia.class, id);
    }

    @Override
    public List<Materia> listarTodos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarTodos'");
    }

    @Override
    public void actualizar(Materia materia) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public void eliminar(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminar'");
    }

    
    
}