package org.example;

public class CarFactory {

    public Car createCar(EngineType type){
        switch (type){
            case GAS -> {
                return new Car(new GasEngine()) ;
            }
            case ELECTRIC -> {
                return new Car(new ElectricEngine()) ;
            }
            default -> {
                return new Car(new HybridEngine()) ;
            }
        }
    }
    public void replaceEngine(Car car , EngineType type){
        switch (type){
            case GAS -> {
                car.setEngine(new GasEngine()); ;
            }
            case ELECTRIC -> {
                car.setEngine(new ElectricEngine()); ;
            }
            default -> {
                car.setEngine(new HybridEngine()); ;
            }
        }
    }

    public enum EngineType {
        GAS,
        ELECTRIC,
        HYBRID
    }
}
