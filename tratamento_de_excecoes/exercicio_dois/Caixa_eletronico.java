package tratamento_de_excecoes.exercicio_dois;

import java.util.Locale;
import java.util.Scanner;

public class Caixa_eletronico {
    
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Entre com os dados da conta: ");
        System.out.print("Número: ");
        int numero_da_conta = sc.nextInt();
        sc.nextLine();
        System.out.print("Titular: ");
        String nome = sc.nextLine();
        System.out.print("Saldo inicial: ");
        Double saldo_inicial = sc.nextDouble();
        System.out.print("Limite de saque: ");
        Double limite_de_saque = sc.nextDouble();

        Conta account = new Conta (numero_da_conta, nome, saldo_inicial, limite_de_saque);

        System.out.println();

        System.out.print("Entre com a quantia que deseja sacar: ");
        Double quantia = sc.nextDouble(); 

        try {

            account.Saque(quantia);
            System.out.println(account);

        } catch (Excecao e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
