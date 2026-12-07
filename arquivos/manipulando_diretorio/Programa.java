package manipulando_diretorio;
import java.util.Scanner;
import java.io.File;

public class Programa {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Entre com o caminho de uma pasta: ");
        String caminho_pasta = sc.nextLine();

        File pasta = new File(caminho_pasta);

        File[] pastas = pasta.listFiles(File::isDirectory); //File::isDirectory verifica o caminho e seleciona somente as pastas encontradas.

        System.out.println("PASTAS:");

        for (File folder : pastas) {
            System.out.println(folder);
        }

        File[] arquivos = pasta.listFiles(File::isFile);
        System.out.println("ARQUIVOS: ");
        for (File arquivo : arquivos) {
            System.out.println(arquivo);
        }

        //Criando uma subpasta
        boolean sucesso = new File(caminho_pasta + "\\subpasta").mkdir();

        System.out.println("Diretório criado com sucesso: " + sucesso);

        sc.close();
    }
}
