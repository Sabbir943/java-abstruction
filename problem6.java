abstract class SmartedDevice{
  abstract void trunedOn();
  abstract void trunedOff();
  abstract void showPowerUsage();
}


class Lighte extends SmartedDevice{
    void trunedOn(){
        System.out.println("Light is on");
    }
    void trunedOff(){
        System.out.println("Light is off");
    }
    void showPowerUsage(){
        System.out.println("Light power is : 50 W");
    }
}
class Fans extends SmartedDevice{
    void trunedOn(){
        System.out.println("Fans  is on");
    }
    void trunedOff(){
        System.out.println("Fans is off");
    }
    void showPowerUsage(){
        System.out.println("Fans power is : 50 W");
    }
}
class AirConditoner extends SmartedDevice{
    void trunedOn(){
        System.out.println("Ac is on");
    }
    void trunedOff(){
        System.out.println("Ac is off");
    }
    void showPowerUsage(){
        System.out.println("Ac power is : 50 W");
    }
}

public class problem6 {
    public static void main(String[] args) {
    SmartedDevice d1=new Lighte();
    SmartedDevice d2=new Fans();
    SmartedDevice d3=new AirConditoner();
        System.out.println("\n-----Light Information----");
        d1.trunedOn();
        d1.showPowerUsage();
        d1.trunedOff();

        System.out.println("\n-----Fan Information-----");
        d2.trunedOn();
        d2.showPowerUsage();
        d2.trunedOff();

        System.out.println("\n----AirCodtioner Information-----");
        d3.trunedOn();
        d3.showPowerUsage();
        d3.trunedOff();


    }
}
