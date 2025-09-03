package servicios;

public abstract class Vehiculo {

    protected IEtapa etapa1;
    protected IEtapa etapa2;
    protected IEtapa etapa3;
    protected IEtapa etapa4;

    

    public Vehiculo(IEtapa etapa1, IEtapa etapa2, IEtapa etapa3) {
        this.etapa1 = etapa1;
        this.etapa2 = etapa2;
        this.etapa3 = etapa3;
        this.etapa4 = null;
    }

    public Vehiculo(IEtapa etapa1, IEtapa etapa2, IEtapa etapa3, IEtapa etapa4) {
        this.etapa1 = etapa1;
        this.etapa2 = etapa2;
        this.etapa3 = etapa3;
        this.etapa4 = etapa4;
    }


    abstract public void fabricar();

}
