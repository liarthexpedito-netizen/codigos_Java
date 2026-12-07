package informacoes_do_caminho;
import java.io.File;
import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Entre com o caminho de uma pasta: ");
        String caminho_pasta = sc.nextLine();

        File caminho = new File(caminho_pasta);

        System.out.println("Caminho completo: " + caminho.getPath());
        System.out.println("CAminho simples: " + caminho.getParent());
        System.out.println("Nome: " + caminho.getName());
        
        sc.close();
    }
}
