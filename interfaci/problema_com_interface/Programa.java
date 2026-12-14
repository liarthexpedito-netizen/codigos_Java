package interfaci.problema_com_interface;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.Locale;
import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Entre com os dados do aluguel: ");
        System.out.print("Modelo do carro: ");
        String modelo = sc.nextLine();
        System.out.print("Retirada do veículo (dd/MM/yyyy HH:mm): ");
        LocalDateTime inicio = LocalDateTime.parse(sc.nextLine(), formato);
        System.out.print("Retorno do veículo (dd/MM/yyyy HH:mm): ");
        LocalDateTime termino = LocalDateTime.parse(sc.nextLine(), formato);

        Aluguel_do_carro aluguel = new Aluguel_do_carro(inicio, termino, new Veiculo(modelo));

        System.out.print("Entre com o preço por hora: ");
        Double preco_por_hora = sc.nextDouble();
        System.out.print("Entre com o preço por dia: ");
        Double preco_por_dia = sc.nextDouble();

        Servico_de_aluguel servico_de_aluguel = new Servico_de_aluguel(preco_por_hora, preco_por_dia, new Calculo_da_taxa());

        servico_de_aluguel.Processo_Fatura(aluguel);

        System.out.println("FATURA: ");
        System.out.println("Pagamento básico: " + String.format("%.2f", aluguel.getFatura().getPagamento_simples()));
        System.out.println("Imposto: " + String.format("%.2f", aluguel.getFatura().getTaxa()));
        System.out.println("Pagamento total: " + String.format("%.2f", aluguel.getFatura().getTotal()));

        sc.close();
    }
}
