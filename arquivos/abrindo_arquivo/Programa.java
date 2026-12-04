package abrindo_arquivo;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {

        File arquivo = new File("C:\\Users\\Expedito\\Downloads\\Curso de Java\\in.txt");

        Scanner sc = null;

        try {
            sc = new Scanner(arquivo);
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            if (sc != null) {
                sc.close();
            }
        }
    }
}