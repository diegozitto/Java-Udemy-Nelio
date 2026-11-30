package _13_Heranca_Polimorfismo.exFixacao2.entities;

public class Company extends TaxPayer{
    private Integer numberOfEmployees;

    public Company(String name, Double anualIncome,Integer numberOfEmployees) {
        super(name, anualIncome);
        this.numberOfEmployees = numberOfEmployees;
    }

    @Override
    public double tax() {
        if(numberOfEmployees <= 10){
            return (getAnualIncome() * 0.16);
        } else {
            return (getAnualIncome() * 0.14);
        }
    }
}
