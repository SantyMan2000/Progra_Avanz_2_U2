package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Ciudadano;

public interface CiudadanoRepository {

    public void crear(Ciudadano ciudadano);
    
    public Ciudadano seleccionarPorId(Integer id);

     public void actualizar(Ciudadano ciudadano);  
        
    }


