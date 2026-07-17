package uce.edu.ec.pa;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;


@QuarkusMain
public class Main {
    
    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        
        
        

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexion a la base de datos POSTGRES!");

            //Factura fac = this.facturaService.buscarPorId(1);
            //System.err.println("Numero: "+ fac.getNumero());
            
            Quarkus.waitForExit();
            return 0;        
        }
    }
}