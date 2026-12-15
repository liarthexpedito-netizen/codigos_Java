package interfaci.introducao;

public class Conta implements Pagamento {

    private int numero_da_conta;
    private String nome_do_titular;
    private double saldo;

    public Conta() {}

    public Conta(int numero_da_conta, String nome_do_titular, double saldo) {
        this.numero_da_conta = numero_da_conta;
        this.nome_do_titular = nome_do_titular;
        this.saldo = saldo;
    }

    public int getNumero_da_conta() {
        return numero_da_conta;
    }

    public void setNumero_da_conta(int numero_da_conta) {
        this.numero_da_conta = numero_da_conta;
    }

    public String getNome_do_titular() {
        return nome_do_titular;
    }

    public void setNome_do_titular(String nome_do_titular) {
        this.nome_do_titular = nome_do_titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    //Método da interface
    public void Pagar(Double valor) {
        saldo += valor;
    }

    public String toString() {
        return getNome_do_titular() + " possui R$" + String.format("%.2f", getSaldo()) + " reais de saldo.";
    }
    
}
