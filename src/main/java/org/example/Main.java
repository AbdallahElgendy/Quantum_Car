package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CarFactory carFactory = new CarFactory() ;

        System.out.println("____________GAS ENGINE CAR__________________");
        Car car1 = carFactory.createCar(CarFactory.EngineType.GAS) ;
        car1.start();
        car1.accelerate();
        car1.accelerate();
        car1.accelerate();
        car1.brake();
        car1.brake();
        car1.stop();
        System.out.println("____________ELECTRIC ENGINE CAR__________________");
        Car car2 = carFactory.createCar(CarFactory.EngineType.ELECTRIC) ;
        car2.start();
        car2.accelerate();
        car2.accelerate();
        car2.accelerate();
        car2.brake();
        car2.brake();
        car2.stop();
        System.out.println("____________HYBRID ENGINE CAR__________________");
        Car car3 = carFactory.createCar(CarFactory.EngineType.HYBRID) ;
        car3.start();
        car3.accelerate();
        car3.accelerate();
        car3.accelerate();
        car3.brake();
        car3.brake();
        car3.stop();
        System.out.println("___________REPLACING ENGINE FOR THE GAS CAR_____________");
        carFactory.replaceEngine(car1 ,CarFactory.EngineType.ELECTRIC);
        car1.start();
        car1.accelerate();

    }
}