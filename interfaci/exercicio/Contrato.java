package interfaci.exercicio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Contrato {

    private Integer numero_do_contrato;
    private LocalDate data_do_contrato;
    private Double valor_do_contrato;

    private List <Parcelas> lista_de_parcelas = new ArrayList<>();

    public Contrato() {}

    public Contrato(Integer numero_do_contrato, LocalDate data_do_contrato, Double valor_do_contrato) {
        this.numero_do_contrato = numero_do_contrato;
        this.data_do_contrato = data_do_contrato;
        this.valor_do_contrato = valor_do_contrato;
    }

    public Integer getNumero_do_contrato() {
        return numero_do_contrato;
    }

    public void setNumero_do_contrato(Integer numero_do_contrato) {
        this.numero_do_contrato = numero_do_contrato;
    }

    public LocalDate getData_do_contrato() {
        return data_do_contrato;
    }

    public void setData_do_contrato(LocalDate data_do_contrato) {
        this.data_do_contrato = data_do_contrato;
    }

    public Double getValor_do_contrato() {
        return valor_do_contrato;
    }

    public void setValor_do_contrato(Double valor_do_contrato) {
        this.valor_do_contrato = valor_do_contrato;
    }

    public List<Parcelas> getLista_de_parcelas() {
        return lista_de_parcelas;
    }

}