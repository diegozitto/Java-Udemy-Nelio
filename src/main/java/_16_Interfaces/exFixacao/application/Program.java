package _16_Interfaces.exFixacao.application;

import _16_Interfaces.exFixacao.model.entities.Contract;
import _16_Interfaces.exFixacao.model.entities.Installment;
import _16_Interfaces.exFixacao.model.services.ContractService;
import _16_Interfaces.exFixacao.model.services.PaypalService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main (String[] args){
        Locale.setDefault(Locale.US);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Scanner sc = new Scanner(System.in);

        System.out.println("Entre os dados do contrato: ");
        System.out.print("Numero: ");
        int contractNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Data (dd/MM/yyyy): ");
        LocalDate contractDate = LocalDate.parse(sc.nextLine(),dtf);

        System.out.print("Valor do contrato: ");
        double contractValue = sc.nextDouble();

        Contract contract = new Contract(contractNumber,contractDate,contractValue);

        System.out.print("Entre com o numero de parcelas: ");
        int installments = sc.nextInt();

        PaypalService ps = new PaypalService();

        ContractService contractService = new ContractService(ps);

        contractService.processContract(contract,installments);

        System.out.println("Parcelas: ");
        for (Installment i : contract.getInstallments()) {
            System.out.println(i);
        }

        sc.close();
    }
}
