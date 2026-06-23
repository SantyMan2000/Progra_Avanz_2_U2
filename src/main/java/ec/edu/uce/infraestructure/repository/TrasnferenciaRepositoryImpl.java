package ec.edu.uce.infraestructure.repository;

import javax.swing.text.html.parser.Entity;

import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TrasnferenciaRepositoryImpl implements TransferenciaRepository{

    @Inject
    EntityManager em;

     @Override
     public void insertar(Transferencia transferencia) {
        em.persist(transferencia);


     }
}
