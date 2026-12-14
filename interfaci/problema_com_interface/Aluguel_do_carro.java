package interfaci.problema_com_interface;

import java.time.LocalDateTime;

public class Aluguel_do_carro {

    private LocalDateTime inicio;
    private LocalDateTime termino;

    //'Veiculo e 'Fatura' estão contidos em Aluguel_do_carro'
    private Veiculo veiculo_alugado;
    private Fatura fatura;

    public Aluguel_do_carro() {}

    public Aluguel_do_carro(LocalDateTime inicio, LocalDateTime termino, Veiculo veiculo_alugado) {
        this.inicio = inicio;
        this.termino = termino;
        this.veiculo_alugado = veiculo_alugado;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }
    public void setInicio(LocalDateTime inicio) {
        this.inicio = inicio;
    }
    public LocalDateTime getTermino() {
        return termino;
    }
    public void setTermino(LocalDateTime termino) {
        this.termino = termino;
    }

    public Veiculo getVeiculo_alugado() {
        return veiculo_alugado;
    }

    public void setVeiculo_alugado(Veiculo veiculo_alugado) {
        this.veiculo_alugado = veiculo_alugado;
    }

    public Fatura getFatura() {
        return fatura;
    }

    public void setFatura(Fatura fatura) {
        this.fatura = fatura;
    }

}
