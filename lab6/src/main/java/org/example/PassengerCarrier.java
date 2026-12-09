package org.example;

public interface PassengerCarrier {
    void board(int passengers); //посадить
    void disembark(); //высадить
    int getPassengerCount(); //пассажиры
    int getSeatCount(); //места
}