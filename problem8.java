abstract class Delivery{
    double distance=15;
    abstract void calculateCharge();
}

class BikeDelivery  extends Delivery{
    void calculateCharge(){
        double charges=distance*8;
        System.out.println("BikeDelivery Charges: "+ charges);
    }
}

class CarDelivery extends Delivery{
    void calculateCharge(){
        double charges=distance*15;
        System.out.println("CarDelivery Charges: "+ charges);
    }
}

class DroneDelivery extends Delivery{
    void calculateCharge(){
        double charges=distance*25;
        System.out.println("DroneDelivery Charges: "+ charges);
    }
}
public class problem8 {
    public static void main(String[] args) {
       Delivery d1=new BikeDelivery();
       Delivery d2=new CarDelivery();
       Delivery d3=new DroneDelivery();

        System.out.println("\n---ALl charges here---");
        d1.calculateCharge();
        d2.calculateCharge();
        d3.calculateCharge();
    }
}
