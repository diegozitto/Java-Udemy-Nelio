package _16_Interfaces.exExemploLocadora.model.entities;

public class Vehicle {

    private String modeloDoCarro;

    public Vehicle(){
    }

    public Vehicle(String modeloDoCarro){
        this.modeloDoCarro = modeloDoCarro;
    }

    public String getModeloDoCarro() {
        return modeloDoCarro;
    }

    public void setModeloDoCarro(String modeloDoCarro) {
        this.modeloDoCarro = modeloDoCarro;
    }
}