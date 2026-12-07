package linkedin.publi_quatro;

public class Conta {

    //Atributos
    private Integer numero_da_conta;
    private String titular;
    private Double saldo;
    private Double limite_de_saque;

    //Construtor padrão
    public Conta() {}

    //Construtor com argumentos
    public Conta(Integer numero_da_conta, String titular, Double saldo, Double limite_de_saque) {
        this.numero_da_conta = numero_da_conta;
        this.titular = titular;
        this.saldo = saldo;
        this.limite_de_saque = limite_de_saque;
    }

    //Métodos get e set
    public Integer getNumero_da_conta() {
        return numero_da_conta;
    }

    public void setNumero_da_conta(Integer numero_da_conta) {
        this.numero_da_conta = numero_da_conta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Double getLimite_de_saque() {
        return limite_de_saque;
    }

    public void setLimite_de_saque(Double limite_de_saque) {
        this.limite_de_saque = limite_de_saque;
    }

    //Métodos
    public void Deposito(Double quantia) {
        saldo += quantia;
    }

    public void Saque(Double quantia) {
        ValidacaoSaque(quantia);
        saldo -= quantia;
    }

    //Método próprio para validação de saque
    public void ValidacaoSaque(Double quantia) {

        if (quantia > getLimite_de_saque()) {
            throw new Excecao_personalizada ("Seu limite de saque não pode ultrapassar R$" + String.format("%.2f", limite_de_saque) + " reais");
        }

        if (quantia > getSaldo() ) {
            throw new Excecao_personalizada ("Não há saldo suficiente!");
        }
        
    }

    @Override 
    public String toString() {
        return "Nova saldo: R$" + String.format("%.2f", getSaldo());
    }

}