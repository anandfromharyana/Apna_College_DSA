package Le.wedone.L19OOPs;

import java.sql.SQLOutput;

public class Abstacts {
    public static void main(String[] args) {

//        Horse h = new Horse(8);
//        Chicken c = new Chicken() ;

//        int chickenleg = c.walk(); // as an input

//        c.walk();  // as functoin
//        h.walk();

        desighode dh = new desighode();   ///// Janwar >> horse >> desighode

//        System.out.println(Chicken.class);  // print the full class

//        System.out.println(chickenleg);
//        System.out.println(h.color);
//        h.changecolor();

    }
}

 abstract class Janwar{
     String color ;
    Janwar (){
          color = "GoraChitta" ;
        System.out.println("Janwar");
    }
    void eat (){
        System.out.println("animal eats ");
    }

    abstract int   walk( ) ;
}

class Horse extends Janwar {

    Horse(){
        System.out.println("horse constructor");
    }

    Horse (int x ){
        String speed = "Chetek k = " + x ;
        System.out.println(speed);
    }
    void changecolor(){
         color = "Dhola" ;
        System.out.println(color);
    }
     int walk(){
        System.out.println("4 legs per chelga");

        return 5 ;
    }
}

class  desighode extends Horse{

    desighode(){
        System.out.println("desighode constructor");
    }

}

class Chicken extends Janwar {
    int  walk(){
        System.out.println("2 legs pr dodega");

        return 2 ;
    }
}
