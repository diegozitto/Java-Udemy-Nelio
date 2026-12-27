package _16_Interfaces.exFixacao.model.services;

public class PaypalService implements OnlinePaymentService{

    public PaypalService() {
    }

    @Override
    public double interest(double amount, int months) {
        return (amount * 0.01) * months;
    }

    @Override
    public double paymentFee(double amount) {
        return  amount * 0.02;
    }

}
