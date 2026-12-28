package interfaci.metodos_default;

public class Imposto_Brasil implements Juros_composto {

    private double juros;

    public Imposto_Brasil(double juros) {
        this.juros = juros;
    }

    public double getJuros() {
        return juros;
    }
    
}
