package interfaci.problema_com_interface;

import java.time.Duration;

public class Servico_de_aluguel {
    
    private Double valor_por_hora;
    private Double valor_por_dia;

    private Taxa_de_servico taxa_servico;

    public Servico_de_aluguel(Double valor_por_hora, Double valor_por_dia, Taxa_de_servico taxa_servico) {
        this.valor_por_hora = valor_por_hora;
        this.valor_por_dia = valor_por_dia;
        this.taxa_servico = taxa_servico;
    }

    public void Processo_Fatura(Aluguel_do_carro aluguel_do_carro) {

        double minutos = Duration.between(aluguel_do_carro.getInicio(), aluguel_do_carro.getTermino()).toMinutes();
        double horas = minutos / 60.00;

        double pagamento_basico;

        if (horas <= 12.00) {
            pagamento_basico = valor_por_hora * Math.ceil(horas);
        } else {
            pagamento_basico = valor_por_dia * Math.ceil(horas / 24.00);
        }

        double tax = taxa_servico.taxa(pagamento_basico);

        aluguel_do_carro.setFatura(new Fatura(pagamento_basico, tax));

    }

}
