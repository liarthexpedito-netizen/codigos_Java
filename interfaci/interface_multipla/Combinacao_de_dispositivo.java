package interfaci.interface_multipla;

public class Combinacao_de_dispositivo extends Dispositivo implements Scanner, Printer {

    public Combinacao_de_dispositivo(String numero_de_serie) {
        super(numero_de_serie);
    }

    @Override
    public void Processar_documento(String documento) {
        System.out.println("a");
    }

    @Override
    public String Escanear() {
        return "b";
    }

    @Override
    public void Imprimir(String documento) {
        System.out.println(documento);
    }
}
