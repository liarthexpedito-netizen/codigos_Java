package leitura_de_arquivo;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Programa {
    public static void main(String[] args) {

        String caminho = "C:\\Users\\Expedito\\Downloads\\Curso de Java\\in.txt";

        //É um bloco try que declara um ou mais recursos, e garante que esses recursos serão fechados ao final do bloco.

        try (BufferedReader leitor_com_buffer = new BufferedReader(new FileReader(caminho))) {

            String ler_linha = leitor_com_buffer.readLine();

            while (ler_linha != null) {
                System.out.println(ler_linha);
                ler_linha = leitor_com_buffer.readLine();
            }

        } catch (IOException e) {
            System.out.println("Erro " + e.getMessage());
        } 

    }
}
