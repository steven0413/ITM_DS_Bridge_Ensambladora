import servicios.EnsamblarCarroceria;
import servicios.EnsamblarChasis;   
import servicios.Pintar;
import servicios.Carro;
import servicios.Vehiculo;
import servicios.Patineta;
import servicios.EnsamblePotencia;


public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Ensambladora de Vehiculos - Patron Bridge");

        // Crear etapas de fabricacion
        Vehiculo ferrari = new Carro(new EnsamblarChasis(), new EnsamblarCarroceria(), new Pintar());
        ferrari.fabricar();
        Vehiculo bmw = new Carro(new EnsamblarChasis(), new EnsamblarCarroceria(), new Pintar());
        bmw.fabricar();
        Vehiculo Patineta = new Patineta(new EnsamblarChasis(), new EnsamblarCarroceria(), new Pintar(), new EnsamblePotencia());
        Patineta.fabricar();

    }
}
