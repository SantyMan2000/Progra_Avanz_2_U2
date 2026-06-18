package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private EstudianteService estudianteService;

        @Inject
        private CiudadanoService ciudadanoService;

        @Inject
        private EmpleadoService empleadoService;

        @Inject
        private ClienteService clienteService;

        @Override
        public int run(String... args) {

            /*  System.out.println("--- Iniciando Pruebas de Estudiantes ---");
            // Listar Estudiante
            estudianteService.listarTodos();
            // Buscar por nombre
            estudianteService.consultarPorNombre("santiago");
            // Buscar por cedula
            // estudianteService.consultarPorCedula("1234567890");

            estudianteService.consultarPorGenero("M");
            estudianteService.consultarPorGeneroTyped("F");

            estudianteService.consultarPorRangoFecha(LocalDate.of(2010, 1, 1), LocalDate.of(2020, 12, 31));

            estudianteService.contarEstudiantes();

            estudianteService.listarTodosNative();

            estudianteService.listarTodosCriteria();

            estudianteService.consultarPorNombreCriteria("santiago");

            estudianteService.consultarDinamicoCriteria("santiago", null);
            estudianteService.consultarDinamicoCriteria(null, "Saltos");
            estudianteService.consultarDinamicoCriteria("santiago", "Saltos");
            estudianteService.consultarDinamicoCriteria(null, null);

            //System.out.println("\n--- PRUEBA CIUDADANO ---");

            //Ciudadano c1 = new Ciudadano();
            //c1.setNombre("Santiago Saltos");
          //  c1.setFechaNacimiento(LocalDateTime.of(2000, 10, 15, 0, 0));

            //ciudadanoService.guardar(c1);

            //System.out.println("Ciudadano guardado:");

           // System.out.println(c1);
           // c1.setNombre("Juan Carlos Bodoque");

            ///EMPLEADO///////////////////////
           // System.out.println("\n--- PRUEBA EMPLEADO ---");
            // System.out.println("\n--- PRUEBA EMPLEADO ---");

            /*
             * Empleado e = new Empleado();
             * e.setSalario(null);
             * e.setFechaIngreso(LocalDateTime.now());
             * e.setCiudadano(c1);
             * 
             * empleadoService.guardar(e);
             */
            //Empleado e = new Empleado();
            //e.setSalario(null);
            //e.setFechaIngreso(LocalDateTime.now());
            //e.setCiudadano(c1);

            //empleadoService.guardar(e);

            //System.out.println("Empleado guardado:");
            //System.out.println(e);

            //System.out.println("Ciudadano asociado:");
            //System.out.println(e.getCiudadano());
            ////////////////
            /// ///////////*/
            System.out.println("ONE TO MANY");
            Cliente c= new Cliente();
            c.setNombre("Santiago");
            c.setCedula("1721670105");

            Pedido p1 = new Pedido();
            p1.setTotal(Double.valueOf(10));
            p1.setCliente(c);
            p1.setFecha(LocalDate.of(2026, 10, 10));

             Pedido p2 = new Pedido();
            p2.setTotal(Double.valueOf(100));
            p2.setCliente(c);
            p2.setFecha(LocalDate.of(2026, 1, 5));

            List<Pedido> pedidos = new ArrayList<>();
            pedidos.add(p1);
            pedidos.add(p2);

            this.clienteService.guardar(c);

            /////////
            

            return 0;
        }
    }
}
