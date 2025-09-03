package servicios;

public class Moto extends Vehiculo {

    public Moto(IEtapa etapa1, IEtapa etapa2, IEtapa etapa3) {
        super(etapa1, etapa2, etapa3);
    }

    @Override
    public void fabricar() {
        System.out.println("Fabricando una moto...");
        etapa1.ejecutar();
        etapa2.ejecutar();
        etapa3.ejecutar();
        System.out.println("Moto fabricada exitosamente.");
    }

}
