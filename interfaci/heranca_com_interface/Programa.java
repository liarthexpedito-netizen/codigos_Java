package interfaci.heranca_com_interface;

import java.util.Locale;
import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Entre com os dados do CIRCULO:");
        System.out.print("Raio: ");
        double raio = sc.nextDouble();
        sc.nextLine();
        System.out.print("cor: ");
        String cor_circulo = sc.nextLine();

        Forma_abstrata circulo = new Circulo(cor_circulo, raio);

        System.out.println(circulo);

        System.out.println();

        System.out.println("Entre com os dados do RETÂNGULO: ");
        System.out.print("Base: ");
        Double base = sc.nextDouble();
        sc.nextLine();
        System.out.print("Altura: ");
        Double altura_retangulo = sc.nextDouble();
        sc.nextLine();
        System.out.print("Cor: ");
        String cor_retangulo = sc.nextLine();

        Forma_abstrata retangulo = new Retangulo(cor_retangulo, base, altura_retangulo);

        System.out.println(retangulo);

        System.out.println();

        System.out.println("Entre com os dados do TRAPÉZIO: ");
        System.out.print("Base menor: ");
        Double base_menor = sc.nextDouble();
        sc.nextLine();
        System.out.print("Base maior: ");
        Double base_maior = sc.nextDouble();
        sc.nextLine();
        System.out.print("Altura: ");
        Double altura_trapezio = sc.nextDouble();

        Trapezio trapezio = new Trapezio(base_menor, base_maior, altura_trapezio);

        System.out.println(trapezio);

        sc.close();
    }   
}
