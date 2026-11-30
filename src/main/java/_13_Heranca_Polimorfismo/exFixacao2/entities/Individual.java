package _13_Heranca_Polimorfismo.exFixacao2.entities;

public class Individual extends TaxPayer{
    private Double healthExpenditures;

    public Individual(String name, Double anualIncome, Double healthExpenditures) {
        super(name, anualIncome);
        this.healthExpenditures = healthExpenditures;
    }

    @Override
    public double tax() {
        if(getAnualIncome() < 20000.00){
            return (getAnualIncome() * 0.15) - (healthExpenditures/2);
        } else {
            return (getAnualIncome() * 0.25) - (healthExpenditures/2);
        }
    }
}
