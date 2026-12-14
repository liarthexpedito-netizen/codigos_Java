package interfaci.problema_com_interface;

public class Fatura {

    private Double pagamento_simples;
    private Double taxa;

    public Fatura() {}

    public Fatura(Double pagamento_simples, Double taxa) {
        this.pagamento_simples = pagamento_simples;
        this.taxa = taxa;
    }

    public Double getPagamento_simples() {
        return pagamento_simples;
    }

    public void setPagamento_simples(Double pagamento_simples) {
        this.pagamento_simples = pagamento_simples;
    }

    public Double getTaxa() {
        return taxa;
    }

    public void setTaxa(Double taxa) {
        this.taxa = taxa;
    }

    //Total do aluguel
    public Double getTotal() {
        return getPagamento_simples() + getTaxa();
    }

}
