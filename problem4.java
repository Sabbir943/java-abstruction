abstract class RideService{
    double Distance=10;
    double baseFare=50;
    abstract void requestRide();
    abstract void calculateFare();
    abstract void showRideDetails();
}

class BikeRide extends RideService{
    double fare;
    void requestRide(){

        System.out.println("Request for bike ride");
    }

    void calculateFare(){
        fare=baseFare+(Distance*10);
    }

    void showRideDetails(){
        System.out.println("Bike Ride Fare: "+ fare);
    }
}

class  CarRide extends RideService{
    double fare;
    void requestRide(){

        System.out.println("Request for Car ride");
    }

    void calculateFare(){
        fare=baseFare+(Distance*20);
    }

    void showRideDetails(){
        System.out.println("Car Ride Fare: "+ fare);
    }
}
class  LuxuryRide extends RideService{
    double fare;
    void requestRide(){

        System.out.println("Request for Luxuary ride");
    }

    void calculateFare(){
        fare=baseFare+(Distance*35);
    }

    void showRideDetails(){
        System.out.println("Luxuary Ride Fare: "+ fare);
    }
}


public class problem4 {
    public static void main(String[] args) {

         RideService bike   =new BikeRide();
         RideService car    =new CarRide();
         RideService luxury =new LuxuryRide();

         bike.requestRide();
         car.requestRide();
         luxury.requestRide();


        System.out.println("\n-----Calculating fare ---");

        bike.calculateFare();
        car.calculateFare();;
        luxury.calculateFare();

        System.out.println("\n ----- Ride Details-----");
        bike.showRideDetails();
        car.showRideDetails();
        luxury.showRideDetails();
    }
}
