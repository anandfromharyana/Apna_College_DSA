package Le.wedone.L19OOPs;
import  java.util.*;

class pen{
    String color ="white"  ;
    int size = 1 ;

    void setColor(String newcolor){
        color = newcolor ;
    }

    void setSize(int newsize){
        size = newsize ;
    }

}

public class OOPs {
    public static void main(String[] args) {

        pen p1 = new pen();
        String clrr = p1.color ;
        System.out.println(clrr);
        p1.setColor("blue");
        clrr = p1.color;
        System.out.println(clrr);

    }
}
// ( dot . ) opreator is uset to call functions