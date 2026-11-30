package _13_Heranca_Polimorfismo.exFixacao2.application;

import _13_Heranca_Polimorfismo.exFixacao2.entities.Company;
import _13_Heranca_Polimorfismo.exFixacao2.entities.Individual;
import _13_Heranca_Polimorfismo.exFixacao2.entities.TaxPayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<TaxPayer> taxPayers = new ArrayList<>();
        System.out.print("Enter the number of tax payers: ");
        int n = sc.nextInt();

        for (int i = 1; i <= 3; i++) {
            System.out.println("Tax payer #" + i + " data:");
            System.out.println("Individual or company (i/c)?");
            char taxPayer = sc.next().charAt(0);
            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Anual income: ");
            Double anualIncome = sc.nextDouble();

            if (taxPayer == 'i'){
                System.out.print("Health expenditures: ");
                Double healthExpenditures = sc.nextDouble();
                taxPayers.add(new Individual(name,anualIncome,healthExpenditures));
            } else {
                System.out.print("Number of employees: ");
                Integer numberOfEmployees = sc.nextInt();
                taxPayers.add(new Company(name,anualIncome,numberOfEmployees));
            }
        }

        System.out.println();
        System.out.println("TAXES PAID:");
        for(TaxPayer t : taxPayers){
            System.out.println(t.getName() + ": $ " + String.format("%.2f",t.tax()));
        }

        System.out.println();
        double totalTaxes = 0.0;
        System.out.println("TOTAL TAXES: ");

        for(TaxPayer t : taxPayers){
           totalTaxes += t.tax();
        }

        System.out.printf("$ %.2f",totalTaxes);

        sc.close();
    }
}
