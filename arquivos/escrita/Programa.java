package escrita;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.FileWriter;

public class Programa {
   public static void main(String[] args) {

      String[] linhas = new String[] {"Aprendendo", "Java"};

      //Criando o arquivo
      String caminho = "C:\\Users\\Expedito\\Downloads\\Curso de Java\\out.txt";

      /*
      Cria/recria o arquivo: new FileWriter(caminho)
      Acrescenta ao arquivo existente: new FileWriter(caminho, true)
      */

      try (BufferedWriter gravador_com_buffer = new BufferedWriter(new FileWriter(caminho, true))) {

         for (String line : linhas) {
            gravador_com_buffer.write(line);
            gravador_com_buffer.newLine();
         }

      } catch (IOException e) {
         e.printStackTrace();
      }

   } 
}
