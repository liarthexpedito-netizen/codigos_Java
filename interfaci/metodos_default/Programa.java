package interfaci.metodos_default;

import java.util.Locale;
import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("CALCULO DE JUROS BRASIL");
        System.out.print("Quantia: ");
        Double quantia = sc.nextDouble();
        System.out.print("Meses: ");
        int meses = sc.nextInt();

        Juros_composto jc = new Imposto_Brasil(2.0); 
        double pagamento = jc.Calcular_juros(quantia, meses);

        System.out.println("Pagamento após " + meses + " meses:");
        System.out.println(String.format("%.2f", pagamento));

        sc.close();
    }
}
