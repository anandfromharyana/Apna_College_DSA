package Le.wedone.L19OOPs;

public class Overridding {
    public static void main(String[] args) {
        int at = 1;
        if (3<at ){
            animalss a = new animalss();
            a.eat();


        }else {

            Deer d = new Deer();
            d.eat();
        }

    }
}

class animalss{
   public void eat(){
        System.out.println("Eat kuch be ");
    }
}

class Deer extends animalss{
    public void eat(){
        System.out.println("Eat only grass");
    }
}
