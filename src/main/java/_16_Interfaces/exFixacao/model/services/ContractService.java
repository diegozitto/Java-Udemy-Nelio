package _16_Interfaces.exFixacao.model.services;

import _16_Interfaces.exFixacao.model.entities.Contract;
import _16_Interfaces.exFixacao.model.entities.Installment;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class ContractService {
    private OnlinePaymentService paymentService;
    private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public ContractService(OnlinePaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void processContract(Contract contract, int months) {

        LocalDate contractDate = contract.getDate();

        double installmentValuePerMonth = contract.getTotalValue() / months;
        double interest = 0.0;
        double paymentFee = 0.0;

        for(int i = 1; i <= months; i++){
            LocalDate installmentDate = contractDate.plusMonths(i);

            interest = installmentValuePerMonth + paymentService.interest(installmentValuePerMonth,i);

            paymentFee = paymentService.paymentFee(interest);

            double finalInstallment = interest + paymentFee;

            Installment installment = new Installment(installmentDate,finalInstallment);

            contract.getInstallments().add(installment);

        }
    }

}