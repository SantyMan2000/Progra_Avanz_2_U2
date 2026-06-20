package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Alumno; // Puedes remover esta importación si no usas Alumno en este servicio
import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.repository.MateriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MateriaService {

    @Inject
    MateriaRepository materiaRepository;

    public void guardar(Materia materia) {
        this.materiaRepository.crear(materia);
    }

    // Nuevo método: Consultar una materia por su ID
    public Materia consultarPorId(Integer id) {
        // Asegúrate de que el método en MateriaRepository se llame igual (ej. buscarPorId, obtener, o findById)
        return this.materiaRepository.buscarPorId(id); 
    }

}