package tratamento_de_excecoes.exercicio_um.tratamento_de_excecao_ruim.tratamento_de_excecao_boa;

import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        try {

            System.out.print("Número do quarto: ");
            int numero_do_quarto = sc.nextInt();
            System.out.print("Dia de entrada no hotel: ");
            Date dia_de_entrada = formato.parse(sc.next());
            System.out.print("Dia de saída no hotel: ");
            Date dia_de_saida = formato.parse(sc.next());
            
            Reserva reserva = new Reserva(numero_do_quarto, dia_de_entrada, dia_de_saida);
            
            System.out.println("Reserva: " + reserva);

            System.out.println();
            System.out.println("Digite os dados para atualizar a reserva");
            System.out.print("Dia de entrada no hotel: ");
            dia_de_entrada = formato.parse(sc.next());
            System.out.print("Dia de saída no hotel: ");
            dia_de_saida = formato.parse(sc.next());

            reserva.AtualizarData(dia_de_entrada, dia_de_saida);
            System.out.println("Reserva: " + reserva);

        } catch (ParseException e) {
            System.out.println("Formato de dado inválido");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro na reserva: " + e.getMessage());
        }

        sc.close();
    }
}

