package org.example;

public interface Maintainable {
    void repair(); //ремонт
    void refuel(double amount); //заправить
    double getFuel(); //колво топлива
}