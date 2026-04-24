package org.example;

public class HybridEngine implements Engine{

    private int speed  ;
    GasEngine gasEngine ;
    ElectricEngine electricEngine ;
    Engine currentEngine  ;

    public HybridEngine(){
        this.speed = 0 ;
        this.gasEngine = new GasEngine() ;
        this.electricEngine = new ElectricEngine() ;
        currentEngine = electricEngine ;
    }
    @Override
    public void increase() {
        speed++ ;
        System.out.println("The speed of the HYBRID ENGINE IS : " + speed);
    }

    @Override
    public void decrease() {
        if (speed > 0) {
            speed-- ;
        }
        System.out.println("The speed of the HYBRID ENGINE IS : " + speed);
    }

    @Override
    public void setSpeed(int speed) {
        if( speed < 50 ){
            currentEngine = electricEngine ;
            currentEngine.setSpeed(speed);
        }else {
            currentEngine = gasEngine ;
            currentEngine.setSpeed(speed);
        }
    }
}
