package linkedin.publi_cinco;

import java.util.List;
import java.util.ArrayList;
import java.time.Duration;
import java.time.LocalDateTime;

public class Hotel implements Calculo_de_hospedagem {

    //Atributos
    private LocalDateTime data_e_hora_de_chegada;
    private LocalDateTime data_e_hora_de_saida;
    private int numero_do_quarto;

    //COMPOSIÇÃO
    //Um hotel pode ter vários hospedes, então serão armazenados em lista
    private List <Hospede> lista = new ArrayList<>();

    //Construtor padrão
    public Hotel() {}

    //Construtor com argumentos
    public Hotel(LocalDateTime data_e_hora_de_chegada, LocalDateTime data_e_hora_de_saida, int numero_do_quarto) {
        this.data_e_hora_de_chegada = data_e_hora_de_chegada;
        this.data_e_hora_de_saida = data_e_hora_de_saida;
        this.numero_do_quarto = numero_do_quarto;
    }

    public LocalDateTime getData_e_hora_de_chegada() {
        return data_e_hora_de_chegada;
    }

    public void setData_e_hora_de_chegada(LocalDateTime data_e_hora_de_chegada) {
        this.data_e_hora_de_chegada = data_e_hora_de_chegada;
    }

    public LocalDateTime getData_e_hora_de_saida() {
        return data_e_hora_de_saida;
    }

    public void setData_e_hora_de_saida(LocalDateTime data_e_hora_de_saida) {
        this.data_e_hora_de_saida = data_e_hora_de_saida;
    }

    public int getNumero_do_quarto() {
        return numero_do_quarto;
    }

    public void setNumero_do_quarto(int numero_do_quarto) {
        this.numero_do_quarto = numero_do_quarto;
    }

    public List<Hospede> getLista() {
        return lista;
    }

    public Double CalcularTotalDias() {

       var chegada = getData_e_hora_de_chegada();
       var saida = getData_e_hora_de_saida();

       if (chegada == null || saida == null) {
            throw new IllegalStateException("Data e hora de chegada e saída são obrigatórias.");
       }

       Duration duracao = Duration.between(chegada, saida);

       if (duracao.isNegative()) {
            throw new IllegalArgumentException("A saída não pode ser anterior à chegada.");
        }

       double minutos = duracao.toMinutes();
    
       return Math.ceil(minutos / 1440.00);
    }

    public Double CalcularValorHospedagem() {
        return CalcularTotalDias() * 120.00;
    }

}
