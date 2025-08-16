//package Le.wedone.L19OOPs;

public class Hierarchial {
    public static void main(String[] args) {
        bird r = new bird() ;
        r.breathe("cock ");
          r.fly();
        System.out.println(r.leg);

    }
}

class    Animal{
     void breathe(String s) {

        System.out.println(s + "can breathing and eating");
    }
}

class  bird extends Animal{
    int leg = 2 ;
    public void fly(){
        System.out.println("can fly");
    }
}class  fish extends Animal{
        int legs = 0 ;
     void swim(){
        System.out.println("can swim");
    }
}class  humans extends Animal{
    int legs = 2 ;
    void walk(){
        System.out.println("can walks");
    }
}