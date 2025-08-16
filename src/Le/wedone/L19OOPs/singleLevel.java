package Le.wedone.L19OOPs;

public class singleLevel {
    public static void main(String[] args) {
        System.out.println("Single level Inheritance");
    }
}

class animals{
    String breathe  = "yes";
}

class Mammals extends animals {
    String mammals = "gives the milk " ;
}