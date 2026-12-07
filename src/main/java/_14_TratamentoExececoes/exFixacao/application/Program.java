package _14_TratamentoExececoes.exFixacao.application;

import _14_TratamentoExececoes.exFixacao.entities.Account;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account data\n");

        System.out.print("Number: ");
            Integer number = sc.nextInt();

        System.out.print("Holder: ");
            sc.nextLine();
            String holder = sc.nextLine();

        System.out.print("Initial balance: ");
            Double balance = sc.nextDouble();

        System.out.print("Withdraw limit: ");
            Double withdrawLimit = sc.nextDouble();

        Account account = new Account(number, holder, balance, withdrawLimit);

        System.out.println();
        System.out.print("Enter amount for withdraw: ");
        Double withdrawAmount = sc.nextDouble();

        try {
            account.withdraw(withdrawAmount);

        } catch (RuntimeException e) {
            System.out.println("Withdraw error: " + e.getMessage());
        }

        sc.close();
    }
}
