package ec.edu.uce;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import  jakarta.persistence.criteria.CriteriaBuilder.In;

 
@QuarkusMain
public class main {
        public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {
       
          
       
      
 
        @Override
        public int run(String... arg) {
                System.out.println("conexion a base de datos");
              

            return 0;
        }
    }
}

