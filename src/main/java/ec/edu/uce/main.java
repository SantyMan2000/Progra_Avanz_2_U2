package ec.edu.uce;
 
import java.time.LocalDate;
 
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.inject.Inject;
 
@QuarkusMain
public class main {
 
    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }
 
    @ApplicationScoped
    public static class App implements QuarkusApplication {
 
        @Inject
        private EstudianteService estudianteService;
 
        @Override
 
        public int run(String... args) {
 
            System.out.println("conexion a base de datos");

            ///Integer idABuscar = 1;
 
            Estudiante est = new Estudiante();
            est.setNombre("Santiago");
            est.setApellido("Saltos");
            est.setFechaNacimiento(LocalDate.of(2000, 10, 29));
            est.setGenero("M");
            this.estudianteService.guardar(est);

              Estudiante est2 = new Estudiante();
            
            est2.setNombre("Sofia");
            est2.setApellido("Romero");
            est2.setFechaNacimiento(LocalDate.of(2000, 12, 19));
            est2.setGenero("F");
            this.estudianteService.guardar(est2);

            System.out.println("estudiante guardado" + est.getId());
            System.out.println("estudiante guardado" + est2.getId());

            Integer id = est.getId();

            ///////consultar
           
           Estudiante estudianteConsultado = this.estudianteService.buscarPorId(id);
    System.out.println("2. [READ] Estudiante recuperado: " + estudianteConsultado.getNombre() + " " + estudianteConsultado.getApellido());
        

    //////ectualizar
    if (estudianteConsultado != null) {
           estudianteConsultado.setApellido("Romero Pasquel");
    estudianteConsultado.setGenero("Femenino");
    
    this.estudianteService.modificar(estudianteConsultado);
    System.out.println(" Datos actualizados en la base de datos.");
    }
    ///////eliminar
     this.estudianteService.borrar(id);
    System.out.println(" Estudiante con ID " + id + " eliminado definitivamente.");
 
            return 0;
 
        }
    }

    }


 