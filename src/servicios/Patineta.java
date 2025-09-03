package servicios;

public class Patineta extends Vehiculo {

    public Patineta(IEtapa etapa1, IEtapa etapa2, IEtapa etapa3, IEtapa etapa4) {
        super(etapa1, etapa2, etapa3, etapa4);
    }

    @Override
    public void fabricar() {
        System.out.println("Fabricando Patineta...");
        this.etapa1.ejecutar();
        this.etapa2.ejecutar();
        this.etapa3.ejecutar();
        this.etapa4.ejecutar();
        System.out.println("Patineta fabricada exitosamente.");
    }

}
