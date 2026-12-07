package linkedin.publi_quatro;

import java.util.Scanner;
import java.util.Locale;

public class Caixa_eletronico {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Entre com os dados da conta: ");
        System.out.print("Número da conta: ");
        int numero_da_conta = sc.nextInt();
        sc.nextLine();
        System.out.print("Nome do titular: ");
        String nome_do_titular = sc.nextLine();
        System.out.print("Saldo incial: ");
        Double saldo = sc.nextDouble();
        System.out.print("Limite de saque: ");
        Double limite_de_saque = sc.nextDouble();

        Conta conta = new Conta(numero_da_conta, nome_do_titular, saldo, limite_de_saque);

        System.out.println();

        System.out.print("Entre com a quantia que deseja sacar: ");
        Double quantia = sc.nextDouble();

        try {

        conta.Saque(quantia);
        System.out.println(conta);
        
        } catch (Excecao_personalizada e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
    
}
