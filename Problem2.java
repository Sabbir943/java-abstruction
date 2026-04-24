abstract class Restaurant{
    abstract void placeOrder();
    abstract void prepareFood();
    abstract void estimateDeliveryTime();
}

class FastFoodResturant extends Restaurant{
    void placeOrder(){
        System.out.println("Fast Food order placed");
    }
    void prepareFood(){
        System.out.println("Preparing fast food quickly using pre-cooked item");
    }
    void estimateDeliveryTime(){
        System.out.println("Delivary time: 20 minutes");
    }


}

class TraditionalRestaurant extends Restaurant{
    void placeOrder(){
        System.out.println("Traditional food order placed");
    }
    void prepareFood(){
        System.out.println("Preparing freshly cooked traditional food");
    }
    void estimateDeliveryTime(){
        System.out.println("Delivary time : 45 minuties");
    }

}

class DessertShop extends Restaurant{
    void placeOrder(){
        System.out.println("Deserts order placed");
    }
    void prepareFood(){
        System.out.println("Preparing and decording deserts items");
    }
    void estimateDeliveryTime(){
        System.out.println("Delivary time: 30 minutes");
    }
}


public class Problem2 {
    public static void main(String[] args) {
    Restaurant r1=new FastFoodResturant();
    Restaurant r2=new TraditionalRestaurant();
    Restaurant r3=new DessertShop();

    //Process Order

     r1.placeOrder();
     r1.prepareFood();
     r1.estimateDeliveryTime();

     System.out.println();

     r2.placeOrder();
     r2.prepareFood();
     r2.estimateDeliveryTime();

     System.out.println();

     r3.placeOrder();
     r3.prepareFood();
     r3.estimateDeliveryTime();

    }
}
