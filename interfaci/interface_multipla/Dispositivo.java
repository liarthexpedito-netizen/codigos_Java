package interfaci.interface_multipla;

public abstract class Dispositivo {

    private String numero_de_serie;

    public Dispositivo() {}

    public Dispositivo(String numero_de_serie) {
        this.numero_de_serie = numero_de_serie;
    }

    public String getNumero_de_serie() {
        return numero_de_serie;
    }

    public void setNumero_de_serie(String numero_de_serie) {
        this.numero_de_serie = numero_de_serie;
    }

    public abstract void Processar_documento(String documento);
 
}
