//package Le;

public class multiLevel {
    public static void main(String[] args) {
        System.out.println("Multi Level Inhertiance ");
        System.out.println("efwe");
         Dogs n = new Dogs();

    }
}

 class Animals {
    String breathe = "yesss";

    void setBreathe(){
        System.out.println(breathe);
    }

}
class Mamls extends Animals {
    String milk = "yes";
    void setMilk(){
        System.out.println(milk);
    }

}
class Dogs extends Mamls{
    String Dogs = "y" ;
     static void Dogs(){
        System.out.println("hi");
    }
    void setDog(){
        System.out.println(Dogs);
    }

}
