package org.example;

public enum FlightStatus {
    PARKED, //свободен
    LOADING, //загрузка
    UNLOADING, //разгрузка
    REFUELING, //заправка
    IN_FLIGHT, //в пути
    UNDER_REPAIR, //ремонт
    READY_FOR_DEPARTURE, //готов
    NEEDS_REPAIR //требуется ремонт
}
