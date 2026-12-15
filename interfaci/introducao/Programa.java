package interfaci.introducao;

import java.util.Locale;
import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Pix pix = new Pix();

        System.out.print("Entre com um valor para enviar um pix: ");
        Double valor = sc.nextDouble();

        pix.Pagar(valor);
        
        sc.close();
    }
}
