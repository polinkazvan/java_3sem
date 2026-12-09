package org.example;
//груз: масса, хрупкость, ценность, описание

public class Cargo {
    private final double weight; //масса
    private final boolean fragile; //хрупкость
    private final double value; //ценность
    private final String description; //описание

    public Cargo(double weight, boolean fragile,
                 double value, String description){
        if(weight<=0){
            throw new IllegalArgumentException("Cargo weight must be positive");
        }
        if (value<0){
            throw new IllegalArgumentException("Cargo value must be positive");
        }
        this.weight = weight;
        this.fragile = fragile;
        this.value = value;
        this.description = description;
    }

    public double getWeight(){
        return weight;
    }
    public boolean isFragile() {
        return fragile;
    }

    public double getValue() {
        return value;
    }

    public String getDescription() {
        return description;
    }


    @Override
    public String toString(){
        return description + " (" +weight+
                " t, fragile=" +fragile+
                ", value=" +value+ ")";
    }
}
