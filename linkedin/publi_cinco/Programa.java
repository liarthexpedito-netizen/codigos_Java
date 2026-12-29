package linkedin.publi_cinco;

import java.util.Locale;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Programa {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.print("Digite seu nome: ");
        String nome_do_hospede = sc.nextLine();
        System.out.print("Digite seu telefone: ");
        String telefone = sc.nextLine();
        System.out.print("Qual o dia e hora de chegada no hotel: ");
        LocalDateTime data_e_hora = LocalDateTime.parse(sc.nextLine(), formato);
        System.out.print("Qual o dia e hora de saída do hotel: ");
        LocalDateTime data_hora = LocalDateTime.parse(sc.nextLine(), formato);
        System.out.print("Digite o número do quarto: ");
        int numero_do_quarto = sc.nextInt();

        Hospede hospede = new Hospede(nome_do_hospede, telefone);
        Hotel hotel = new Hotel(data_e_hora, data_hora, numero_do_quarto);
        hotel.getLista().add(hospede);
        hospede.setHotel(hotel);

        System.out.println();

        System.out.println("DADOS DO HÓSPEDE:");
        System.out.println(hospede);

        System.out.println();

        System.out.println("VALOR TOTAL DA HOSPEDAGEM:");
        System.out.println(String.format("%.2f", hotel.CalcularValorHospedagem()));
        
        sc.close();
    }
    
}
