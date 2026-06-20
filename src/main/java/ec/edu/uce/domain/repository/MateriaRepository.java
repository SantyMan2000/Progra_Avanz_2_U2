package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Materia;
import java.util.List;

public interface MateriaRepository {
    
    // Método para guardar/crear una materia
    void crear(Materia materia);
    
    // Método para buscar una materia por su ID
    Materia buscarPorId(Integer id);
    
    // Métodos adicionales comunes (opcionales pero recomendados)
    List<Materia> listarTodos();
    
    void actualizar(Materia materia);
    
    void eliminar(Integer id);
}