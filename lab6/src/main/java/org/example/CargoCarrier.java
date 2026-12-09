package org.example;

public interface CargoCarrier {
    void loadCargo(Cargo cargo); //загрузить
    void unloadCargo(); //разгрузить
    boolean isCargoFragile(); //хрупкость
    double getCargoValue(); //ценность
    Cargo getCargo();
    double getMaxLoad(); //подъёмность
}