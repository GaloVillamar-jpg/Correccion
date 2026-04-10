
package ec.edu.espoch.empresa;

/**
 *
 * @author GALO VILLAMAR and RONNY GREFA
 */
public class Empresa {

    public static void main(String[] args) {
        
        //Conductor
        
        Conductor con1 = new Conductor("julian", "Montes", "0034578", "77747273", 15 );
        con1.Mostrar();
        
        //Auto
        
        Auto au1 = new Auto("123256", "chevrolet", 15, 100 );
        au1.Imprimir();
        
        //Route
        
        Route ru = new Route("12/03/2026", "34km", "23k45", "3.45 h");
        ru.MostrarIp();
        
    }
    
}
