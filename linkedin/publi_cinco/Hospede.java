package linkedin.publi_cinco;

public class Hospede {

    //Atributos
    private String nome;
    private String telefone;
    private Hotel hotel;

    //Construtor padrão
    public Hospede() {}

    //Contrutor com argumentos
    public Hospede(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    //Métodos get e set
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    @Override
    public String toString() {
    return "Nome: " + getNome() +
           "\nTelefone: " + getTelefone() +
           "\nNúmero do quarto: " + hotel.getNumero_do_quarto() +
           "\nTotal de dias: " + String.format("%.0f", hotel.CalcularTotalDias());
}

}
