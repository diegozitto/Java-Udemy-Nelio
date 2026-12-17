package _15_TrabalhandoComArquivos.exProposto;

import java.io.*;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o caminho de leitura: ");
        String strPath = sc.nextLine();
        System.out.println(" ");
//      C:/temp/inSummary.csv

        File path = new File(strPath);

//      Criação da pasta "\\out":
        System.out.println(" ");
        boolean criacaoDePastas = new File(path.getParent() + "\\out").mkdir();

//        Leitura e escrita:
        try (BufferedReader br = new BufferedReader(new FileReader(path));
             BufferedWriter bw = new BufferedWriter(new FileWriter(path.getParent() + "\\out\\summary.csv"))) {

            String line = br.readLine();

            while (line != null) {
                System.out.println(line + " --> inSummary.csv - original");

                String[] fields = line.split(",");

                String nome = fields[0];
                double preco = Double.parseDouble(fields[1]);
                int quantidade = Integer.parseInt(fields[2]);

                double precoFinal = preco * quantidade;

                System.out.println(" ");

                System.out.println(nome + "," + String.format("%.2f",precoFinal) + " --> summary.csv - destino");

                System.out.println(" ");

                bw.write(nome + "," + precoFinal);
                bw.newLine();

                line = br.readLine();
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }


        sc.close();
    }
}
