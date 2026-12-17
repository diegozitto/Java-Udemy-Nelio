package _15_TrabalhandoComArquivos.exApplicationFileBufferedWriter;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Program {
    public static void main(String[] args) {
        String[] lines = new String[] { "Good morning", "Good afternoon", "Good night" };
        String path = "C:\\temp\\out.txt";
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
//      try (BufferedWriter bw = new BufferedWriter(new FileWriter(path,true))) { --> quando não quiser recriar o
//            arquivo e apenas adicionar ao final do existente
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
