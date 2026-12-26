package interfaci.heranca_com_interface;

public class Trapezio implements Forma {

    private Double base_menor;
    private Double base_maior;
    private Double altura;

    public Trapezio() {}

    public Trapezio(Double base_menor, Double base_maior, Double altura) {
        this.base_menor = base_menor;
        this.base_maior = base_maior;
        this.altura = altura;
    }

    public Double getBase_menor() {
        return base_menor;
    }

    public void setBase_menor(Double base_menor) {
        this.base_menor = base_menor;
    }

    public Double getBase_maior() {
        return base_maior;
    }

    public void setBase_maior(Double base_maior) {
        this.base_maior = base_maior;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    public Double area() {
        return (base_maior + base_menor) * altura / 2;
    }

    @Override
    public String toString() {
        return "Base menor: " + base_menor + ", Base maior: " + base_maior + ", Altura: " + altura + ", Área: " + String.format("%.2f", area());
    }

}
