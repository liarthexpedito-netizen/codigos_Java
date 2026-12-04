import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Programa {
    public static void main(String[] args) {

        String caminho = "C:\\Users\\Expedito\\Downloads\\Curso de Java\\in.txt";
        FileReader leitor_de_arquivo = null;
        BufferedReader leitor_com_buffer = null;

        try {

            leitor_de_arquivo = new FileReader(caminho);
            leitor_com_buffer = new BufferedReader(leitor_de_arquivo);

            String ler_linha = leitor_com_buffer.readLine();

            while (ler_linha != null) {
                System.out.println(ler_linha);
                ler_linha = leitor_com_buffer.readLine();
            }

        } catch (IOException e) {
            System.out.println("Erro " + e.getMessage());
        } finally {
            try {

            if (leitor_de_arquivo != null) 
                    leitor_de_arquivo.close();
                
            if (leitor_com_buffer != null) 
                    leitor_com_buffer.close();

            } catch (IOException e) {
            e.printStackTrace();
            }
        }
    }
}
