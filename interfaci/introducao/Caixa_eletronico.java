package interfaci.introducao;

import java.util.Locale;
import java.util.Scanner;

public class Caixa_eletronico {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Entre com os dados da conta:");

        System.out.print("Número da conta: ");
        int numero_da_conta = sc.nextInt();
        sc.nextLine();
        System.out.print("Nome do titular: ");
        String nome_do_titular = sc.nextLine();
        System.out.print("Saldo inicial: ");
        Double saldo = sc.nextDouble();

        Conta conta = new Conta(numero_da_conta, nome_do_titular, saldo);

        System.out.println();

        System.out.println(conta);

        System.out.println();

        System.out.print("Digite um valor para depósito: ");
        Double dinheiro = sc.nextDouble();

        conta.Pagar(dinheiro);

        System.out.println();

        System.out.println("Movimentação: ");

        System.out.println(conta);

        sc.close();
    }
}
