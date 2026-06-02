package ec.edu.uce.infraestructure.repository;
 
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.swing.text.html.parser.Entity;
 
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
 
@ApplicationScoped
@Transactional
public class EstudianteRepositoryImpl implements EstudianteRepository {
 
    @Inject
    private EntityManager em;
 
    @Override
    public void crear(Estudiante estudiante) {
        this.em.persist(estudiante);
    }
 
    @Override
    public Estudiante seleccionarPorId(Integer id) {
        return this.em.find(Estudiante.class, id);
 
    }
 
    @Override
    public void actualizar(Estudiante estudiante) {
 
        this.em.merge(estudiante);
 
    }
 
    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.seleccionarPorId(id));
 
    }

    @Override
    public List<Estudiante> seleccionarTodos() {
        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e", Estudiante.class);
        return miQuery.getResultList();
   
    }
 
    @Override
    public List<Estudiante> seleccionarPorNombre(String nombre) {
        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.nombre = :nombre1", Estudiante.class);
        miQuery.setParameter("nombre1", nombre);
        return miQuery.getResultList();
    }
 
    @Override
    public Estudiante seleccionarPorCedula(String cedula) {
       TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.cedula = :cedula", Estudiante.class);
       miQuery.setParameter("cedula", cedula);
       //return miQuery.getSingleResult();
       //return miQuery.getResultList().get(1);
      // return miQuery.getResultList().getFirst();
       return miQuery.getResultList().getLast();
    }

   
   //named query
    @Override
    public List<Estudiante> seleccionarPorGenero(String genero) {
        Query myQuery = this.em.createNamedQuery("Estudiante.buscarPorGenero");
 
        myQuery.setParameter("genero", genero);
        return (List<Estudiante>) myQuery.getResultList();
    
}

      @Override
    public List<Estudiante> seleccionarPorGeneroTyped(String genero) {
        TypedQuery<Estudiante> myQuery = this.em.createNamedQuery("Estudiante.buscarPorGenero", Estudiante.class);
         myQuery.setParameter("genero", genero);
        return  myQuery.getResultList();
}

    @Override
    public List<Estudiante> seleccionarPorRangoFecha(LocalDate fechaInicio, LocalDate fechaFin) {
        TypedQuery<Estudiante> myQuery = this.em.createNamedQuery("Estudiante.buscarPorRangoFecha", Estudiante.class);
        myQuery.setParameter("inicio", fechaInicio);
        myQuery.setParameter("fin", fechaFin);
        return  myQuery.getResultList();
    }

    @Override
    public Long seleccionarContar() {
        TypedQuery<Long> myQuery = this.em.createNamedQuery("Estudiante.contar", Long.class);
       return  myQuery.getSingleResult();
    }
    //NATIVEQUERY

    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarTodosNative() {
       Query myQuery = this.em.createNativeQuery("SELECT * FROM estudiante", Estudiante.class);
       return myQuery.getResultList();
    }

     ///3 CRITERIAPI QUERY
    /// //ME PERMITE CONTRSUTIR QUERYS DINAMICOS APARTIR DEL USO DE METODOS Y CLASES 
    /// PROVISTAS POR CRITERIA API QUERY
    /// //YO VOY A CONTRUIR MI SENTENCIA SQL USANDO CLASES  Y METODOS DE MANERA PROGRAMATICA
    /// USAMOS CONJUNTO DE CLASES Y METODOS 
    

    @Override
    public List<Estudiante> seleccionarTodosCriteria() {

        //crear una instancia de la clase que va a ser la encargada de esta contruccion
        CriteriaBuilder cb = this.em.getCriteriaBuilder();

        //Definir el tipo de objeto que va ha retornar mi consulta
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);

        //Se define las entidades del FROM
        Root<Estudiante> root = myQuery.from(Estudiante.class);
        
       //defino con que tipo de sql voy a trabajar: SELECT.
       myQuery.select(root);

       //hasta aqui terminamos de construir mi Query

       //myQuery lo trasnformo a un Query ejecutable
       TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
         return query.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorNombreCriteria(String nombre) {

        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = myQuery.from(Estudiante.class);

        //WHERE e.apellido = 'Saltos'
        //queal1 que voy a comparar
        //queal2 con que lo voy a comparar
        Predicate p1= cb.equal(root.get("nombre"),nombre);
        myQuery.select(root).where(p1);
        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
         return query.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarDinamicoCriteria(String nombre, String apellido) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = myQuery.from(Estudiante.class);

        List<Predicate> condiciones = new ArrayList<>();

        if(nombre == null){
            
        Predicate p1= cb.equal(root.get("nombre"),nombre);
        condiciones.add(p1);
        }
        if(apellido == null){
             Predicate p2= cb.equal(root.get("apellido"),apellido);
             condiciones.add(p2);
        }  

      
        myQuery.select(root).where(condiciones);
        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
         return query.getResultList();
    }

   
    


    



   


}
 
