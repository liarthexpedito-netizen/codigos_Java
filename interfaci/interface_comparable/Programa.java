package interfaci.interface_comparable;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Programa {
    public static void main(String[] args) {

        List <Funcionario> lista = new ArrayList<>();

        String caminho = "C:\\Users\\Expedito\\Downloads\\Curso de Java\\16 - Interfaces\\nomes.txt";

        try (BufferedReader leitor_com_buffer = new BufferedReader(new FileReader(caminho))) {

            String dados_csv = leitor_com_buffer.readLine();

            while (dados_csv != null) {

                String[] dado = dados_csv.split(",");
                lista.add(new Funcionario(dado[0], Double.parseDouble(dado[1])));
                dados_csv = leitor_com_buffer.readLine();

            }

            Collections.sort(lista);

            for (Funcionario s : lista) {
                System.out.println(s.getNome() + ", " + s.getSalario());
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

