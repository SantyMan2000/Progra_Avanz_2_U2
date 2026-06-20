package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.repository.AlumnoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AlumnoService {

    @Inject
    AlumnoRepository alumnoRepository;

    // Método para guardar o insertar un alumno
    public void guardar(Alumno alumno) {
        this.alumnoRepository.crear(alumno);
    }

    // Método para consultar un alumno por su ID
    public Alumno consultarPorId(Integer id) {
        return this.alumnoRepository.buscarPorId(id);
    }
}