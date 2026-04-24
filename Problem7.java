abstract class GameCharacter{
    abstract void attack();
    abstract void displayStatus();
}

class Warrior extends GameCharacter{
    int power=50;
    void attack(){
        int Damage=power*2;
        System.out.println("Warrior attacks with damage: "+ Damage );
    }
    void displayStatus(){
        System.out.println("Warrior power: "+ power);
    }
}
class Mage extends GameCharacter{
    int power=40;
    void attack(){
        int Damage=power*3;
        System.out.println("Mage attacks with damage: "+ Damage );
    }
    void displayStatus(){
        System.out.println("Warrior power: "+ power);
    }
}
class Archer extends GameCharacter{
    double power=35;
    void attack(){
        double Damage=power*1.5;
        System.out.println("Archer attack with damage: "+Damage);
    }
    void displayStatus(){
        System.out.println("Archer Power: " + power);
    }
}



public class Problem7 {
    public static void main(String[] args) {
       GameCharacter c1=new Warrior();
       GameCharacter c2=new Mage();
       GameCharacter c3=new Archer();
       System.out.println("\n-----Warriror status----");
       c1.displayStatus();
       c1.attack();

        System.out.println("\n-----Mage status----");
        c2.displayStatus();
        c2.attack();

        System.out.println("\n-----Archer status----");
        c3.displayStatus();
        c3.attack();



    }
}
