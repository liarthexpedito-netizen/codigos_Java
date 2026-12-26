package interfaci.heranca_com_interface;

public class Circulo extends Forma_abstrata {

    private Double raio;

    public Circulo() {super();}

    public Circulo(String cor, Double raio) {
        super(cor);
        this.raio = raio;
    }

    public Double getRaio() {
        return raio;
    }

    public void setRaio(Double raio) {
        this.raio = raio;
    }

    public Double area() {
        return Math.PI * raio * raio;
    }

    @Override
    public String toString() {
        return "Cor: " + super.getCor() + ", Raio: " + raio + ", Área: " + String.format("%.2f", area());
    }
    
}
