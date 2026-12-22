package _16_Interfaces.exExemploLocadora.model.entities;

public class Invoice {

    private double tax;
    private double basicPayment;

    public Invoice() {
    }

    public Invoice(double tax, double basicPayment) {
        this.tax = tax;
        this.basicPayment = basicPayment;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getBasicPayment() {
        return basicPayment;
    }

    public void setBasicPayment(Double basicPayment) {
        this.basicPayment = basicPayment;
    }

    public double getPagamentoTotal() {
        return getBasicPayment() + getTax();
    }
}