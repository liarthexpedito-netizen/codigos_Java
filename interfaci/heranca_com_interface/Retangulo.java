package interfaci.heranca_com_interface;

public class Retangulo extends Forma_abstrata {

    private Double base;
    private Double altura;

    public Retangulo() {super();}

    public Retangulo(String cor, Double base, Double altura) {
        super(cor);
        this.base = base;
        this.altura = altura;
    }

    public Double getBase() {
        return base;
    }

    public void setBase(Double base) {
        this.base = base;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    public Double area() {
        return base * altura;
    }

    @Override
    public String toString() {
        return "Cor: " + super.getCor() + ", Base: " + base + ", Altura: " + altura + ", Área: " + String.format("%.2f", area());
    }
    
}
