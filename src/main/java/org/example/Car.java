package org.example;

public class Car {

    private Engine engine ;
    private int speed = 0  ;

    public Car(Engine engine){
        this.engine = engine ;
    }
    public void setEngine (Engine engine){
        this.engine = engine ;
    }

    public void start(){
        speed = 0  ;
        System.out.println(" The Car Started to move");
    }

    public void stop(){
        speed = 0  ;
        engine.setSpeed(speed);
        System.out.println(" The car stoppped");
    }

    public void accelerate(){
        if (speed < 200) {
            speed+=20 ;
        }else speed = 200 ;
        engine.setSpeed(speed);
    }
    public void brake(){
        if (speed > 0) {
            speed-=20 ;
        }else speed = 0 ;
        engine.setSpeed(speed);
    }

}
