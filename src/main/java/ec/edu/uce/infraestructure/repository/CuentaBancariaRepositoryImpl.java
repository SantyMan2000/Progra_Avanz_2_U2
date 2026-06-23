    package ec.edu.uce.infraestructure.repository;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class CuentaBancariaRepositoryImpl  implements CuentaBancariaRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public void insertar(CuentaBancaria cuenta) {
        entityManager.persist(cuenta);
    }

    @Override
    public void actualizar(CuentaBancaria cuenta) {
        entityManager.merge(cuenta);
    }

    @Override
    public CuentaBancaria buscarPorId(Integer id) {
        return entityManager.find(CuentaBancaria.class, id);
    }
}