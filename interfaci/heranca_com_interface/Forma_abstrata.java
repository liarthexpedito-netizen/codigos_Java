package interfaci.heranca_com_interface;

public abstract class Forma_abstrata implements Forma {

    private String cor;

    public Forma_abstrata() {}

    public Forma_abstrata(String cor) {
        this.cor = cor;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }
}
