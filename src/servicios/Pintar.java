package servicios;

public class Pintar implements IEtapa {
    @Override
    public void ejecutar() {
        System.out.println("Pintando el vehiculo...");
    }

}
