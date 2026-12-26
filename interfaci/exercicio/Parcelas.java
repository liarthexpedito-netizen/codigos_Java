package interfaci.exercicio;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Parcelas {

    private static DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public LocalDate data_de_vencimento;
    public Double quantia;

    public Parcelas() {}

    public Parcelas(LocalDate data_de_vencimento, Double quantia) {
        this.data_de_vencimento = data_de_vencimento;
        this.quantia = quantia;
    }

    public LocalDate getData_de_vencimento() {
        return data_de_vencimento;
    }

    public void setData_de_vencimento(LocalDate data_de_vencimento) {
        this.data_de_vencimento = data_de_vencimento;
    }

    public Double getQuantia() {
        return quantia;
    }

    public void setQuantia(Double quantia) {
        this.quantia = quantia;
    }

    @Override
	public String toString() {
		return data_de_vencimento.format(formato) + " - " + String.format("%.2f", quantia);
 	}
}