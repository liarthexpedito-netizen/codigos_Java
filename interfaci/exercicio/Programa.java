package interfaci.exercicio;

import java.util.Locale;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Programa {
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Entre com os dados do contrato: ");
        System.out.print("Digite o número do contrato: ");
        int numero_da_conta = sc.nextInt();
        System.out.print("Digite da data do contrato (dd/MM/yyyy): ");
        LocalDate data = LocalDate.parse(sc.next(), formato);
        System.out.print("Entre com o valor do contrato: ");
        double valor_do_contrato = sc.nextDouble();

        Contrato contrato = new Contrato(numero_da_conta, data, valor_do_contrato);

        System.out.print("Entre com o número de parcelas: ");
        int numero_de_parcelas = sc.nextInt();

        Servico_de_contrato servico_de_contrato = new Servico_de_contrato(new Paypal_servico());

        servico_de_contrato.Processamento_de_Contrato(contrato, numero_de_parcelas);

        System.out.println("PARCELAS: ");
        for (Parcelas parcelas : contrato.getLista_de_parcelas()) {
            System.out.println(parcelas);
        }

        sc.close();
    }
}
