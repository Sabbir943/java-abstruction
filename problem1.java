abstract class SmartDevice{
    abstract void trunOn();
    abstract void trunOff();
    abstract void showStatus();
}

class Light extends SmartDevice{
    int brightness;
    void trunOn(){
        brightness=70;
        System.out.println("Light is On");

    }
    void trunOff(){
     brightness=0;
        System.out.println("Light is off");
    }
    void  showStatus(){
        System.out.println("Light brightness: "+brightness+ "%");
    }
}

class Fan extends SmartDevice{
    int speed;
    void trunOn(){
    speed=3;
        System.out.println("Fan is On");
    }
    void trunOff(){
        speed=0;
        System.out.println("Fan is Off");

    }

    void showStatus(){
        System.out.println("Fan speed: "+ speed);

    }

}

class AirConditioner extends SmartDevice{
    int temp;
    void trunOn(){
    temp=24;
        System.out.println("Ac in on");
    }
    void trunOff(){
        temp=0;
        System.out.println("Ac is Off");

    }

    void showStatus(){
        System.out.println("Ac temperature: "+temp + "c");

    }
}

public class problem1 {
    public static void main(String[] args) {
        SmartDevice d1=new Light();
        SmartDevice d2=new Fan();
        SmartDevice d3=new AirConditioner();

        d1.trunOn();
        d2.trunOn();
        d3.trunOn();

        System.out.println("\nDevice Status");

        d1.showStatus();
        d2.showStatus();
        d3.showStatus();

        System.out.println("\nTruning Off All device");
        d1.trunOff();
        d2.trunOff();
        d3.trunOff();

        System.out.println("\nDevice Status");

        d1.showStatus();
        d2.showStatus();
        d3.showStatus();

    }
}
