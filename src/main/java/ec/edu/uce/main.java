package ec.edu.uce;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.CuentaBancariaService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.application.service.TransferenciaService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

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

        @Inject
        private AlumnoService alumnoService;

        @Inject
        private MateriaService materiaService;

        @Inject
        private CuentaBancariaService cuentaBancariaService;

        @Inject
        private TransferenciaService transferenciaService;

        @Override
        @Transactional
        public int run(String... args) {

            /*
             * System.out.println("--- Iniciando Pruebas de Estudiantes ---");
             * // Listar Estudiante
             * estudianteService.listarTodos();
             * // Buscar por nombre
             * estudianteService.consultarPorNombre("santiago");
             * // Buscar por cedula
             * // estudianteService.consultarPorCedula("1234567890");
             * 
             * estudianteService.consultarPorGenero("M");
             * estudianteService.consultarPorGeneroTyped("F");
             * 
             * estudianteService.consultarPorRangoFecha(LocalDate.of(2010, 1, 1),
             * LocalDate.of(2020, 12, 31));
             * 
             * estudianteService.contarEstudiantes();
             * 
             * estudianteService.listarTodosNative();
             * 
             * estudianteService.listarTodosCriteria();
             * 
             * estudianteService.consultarPorNombreCriteria("santiago");
             * 
             * estudianteService.consultarDinamicoCriteria("santiago", null);
             * estudianteService.consultarDinamicoCriteria(null, "Saltos");
             * estudianteService.consultarDinamicoCriteria("santiago", "Saltos");
             * estudianteService.consultarDinamicoCriteria(null, null);
             * 
             * //System.out.println("\n--- PRUEBA CIUDADANO ---");
             * 
             * //Ciudadano c1 = new Ciudadano();
             * //c1.setNombre("Santiago Saltos");
             * // c1.setFechaNacimiento(LocalDateTime.of(2000, 10, 15, 0, 0));
             * 
             * //ciudadanoService.guardar(c1);
             * 
             * //System.out.println("Ciudadano guardado:");
             * 
             * // System.out.println(c1);
             * // c1.setNombre("Juan Carlos Bodoque");
             * 
             * ///EMPLEADO///////////////////////
             * // System.out.println("\n--- PRUEBA EMPLEADO ---");
             * // System.out.println("\n--- PRUEBA EMPLEADO ---");
             * 
             * /*
             * Empleado e = new Empleado();
             * e.setSalario(null);
             * e.setFechaIngreso(LocalDateTime.now());
             * e.setCiudadano(c1);
             * 
             * empleadoService.guardar(e);
             */
            // Empleado e = new Empleado();
            // e.setSalario(null);
            // e.setFechaIngreso(LocalDateTime.now());
            // e.setCiudadano(c1);

            // empleadoService.guardar(e);

            // System.out.println("Empleado guardado:");
            // System.out.println(e);

            // System.out.println("Ciudadano asociado:");
            // System.out.println(e.getCiudadano());
            ////////////////
            /// ///////////*/
            /*
             * System.out.println("ONE TO MANY");
             * Cliente c= new Cliente();
             * c.setNombre("Santiago");
             * c.setCedula("1721670105");
             * 
             * Pedido p1 = new Pedido();
             * p1.setTotal(Double.valueOf(10));
             * p1.setCliente(c);
             * p1.setFecha(LocalDate.of(2026, 10, 10));
             * 
             * Pedido p2 = new Pedido();
             * p2.setTotal(Double.valueOf(100));
             * p2.setCliente(c);
             * p2.setFecha(LocalDate.of(2026, 1, 5));
             * 
             * List<Pedido> pedidos = new ArrayList<>();
             * pedidos.add(p1);
             * pedidos.add(p2);
             * 
             * this.clienteService.guardar(c);
             * 
             * /////////
             * ///
             * ///
             */
            /// //ALUMNO QUE TOMO 2 MATERIA

            /*
             * Alumno a1 = new Alumno();
             * a1.setNombre("santiago");
             * 
             * Materia m1 = new Materia();
             * m1.setNombre("P.Avanzada");
             * m1.setNumeroCreditos(4);
             * 
             * Materia m2 = new Materia();
             * m2.setNombre("P.Web");
             * m2.setNumeroCreditos(6);
             * 
             * List listaMaterias=List.of(m1,m2);
             * 
             * 
             * a1.setMaterias(listaMaterias);
             * 
             * //insert service alumno
             * 
             * this.alumnoService.guardar(a1);
             * 
             * 
             * 
             * Materia m3 = new Materia();
             * m3.setNombre("P.Distribuida");
             * m3.setNumeroCreditos(8);
             * 
             * Alumno a2 = new Alumno();
             * a2.setNombre("David");
             * a2.setMaterias(List.of(m3));
             * 
             * Alumno a3 = new Alumno();
             * a3.setNombre("Carlos");
             * a3.setMaterias(List.of(m3));
             * 
             * m3.setAlumnos(List.of(a2,a3));
             * 
             * //service de materia para insetrat materia 3
             * this.materiaService.guardar(m3);
             * 
             * 
             * //crear dentro de servicemateria
             * //consultar una materia por su id
             * 
             * //imprimir los alumnos de esa materia
             * 
             * // --- PRUEBA BÚSQUEDA MATERIA Y SUS ALUMNOS ---
             * /* Materia m = materiaService.consultarPorId(1);
             * 
             * if (m != null) {
             * System.out.println("\nMateria: " + m.getNombre());
             * 
             * // Validamos que la lista no sea nula antes del for
             * if (m.getAlumnos() != null && !m.getAlumnos().isEmpty()) {
             * for (Alumno a : m.getAlumnos()) {
             * System.out.println("- Alumno: " + a.getNombre());
             * }
             * } else {
             * System.out.println("- Esta materia aún no tiene alumnos asignados.");
             * }
             * } else {
             * System.out.println("Materia no encontrada.");
             * }
             * 
             * //debe imprimir las materias que tiene el alumno
             * 
             * // --- PRUEBA: IMPRIMIR LAS MATERIAS DE UN ALUMNO ---
             * // Buscamos al alumno por su ID usando el alumnoService injectado
             * 
             * Alumno al = alumnoService.consultarPorId(1);
             * 
             * if (al != null) {
             * System.out.println("\nAlumno: " + al.getNombre());
             * System.out.println("Materias asignadas:");
             * 
             * // For para recorrer e imprimir las materias del alumno
             * for (Materia mat : al.getMaterias()) {
             * System.out.println("- " + mat.getNombre() + " (" + mat.getNumeroCreditos() +
             * " créditos)");
             * }
             * } else {
             * System.out.println("Alumno no encontrado.");
             * }
             */

            System.out.println("EJERCICIO CUENTA BANCARIA ");
            CuentaBancaria cuenta1 = new CuentaBancaria();
            cuenta1.setNumeroCuenta("001");
            cuenta1.setSaldo(new BigDecimal("1000.00"));

            CuentaBancaria cuenta2 = new CuentaBancaria();
            cuenta2.setNumeroCuenta("002");
            cuenta2.setSaldo(new BigDecimal("500.00"));

            this.cuentaBancariaService.guardar(cuenta1);
            this.cuentaBancariaService.guardar(cuenta2);

            System.out.println("\nSALDOS INICIALES");
            System.out.println("Cuenta 001: $" + cuenta1.getSaldo());
            System.out.println("Cuenta 002: $" + cuenta2.getSaldo());

            this.transferenciaService.realizarTransferencia(
                    cuenta1.getId(),
                    cuenta2.getId(),
                    new BigDecimal("200.00"));

            CuentaBancaria origen = this.cuentaBancariaService.buscarPorId(cuenta1.getId());

            CuentaBancaria destino = this.cuentaBancariaService.buscarPorId(cuenta2.getId());

            System.out.println("\nSALDOS DESPUÉS DE LA TRANSFERENCIA");
            System.out.println("Cuenta 001: $" + origen.getSaldo());
            System.out.println("Cuenta 002: $" + destino.getSaldo());
            return 0;
        }
    }
}
