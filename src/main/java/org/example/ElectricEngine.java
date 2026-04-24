package org.example;

public class ElectricEngine implements Engine{

    private int speed = 0  ;

    @Override
    public void increase() {
        speed++ ;
        System.out.println(" The speed of the ELECTRIC ENGINE is : " + speed);
    }

    @Override
    public void decrease() {
        if(speed>0){
            speed-- ;
        }
        System.out.println(" The speed of the ELECTRIC ENGINE is : " + speed);
    }

    @Override
    public void setSpeed(int speed){
        this.speed = speed ;
        System.out.println(" The speed of the ELECTRIC ENGINE is : " + speed);
    }
}
