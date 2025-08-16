package Le.wedone.L19OOPs;

public class Interface {
    public static void main(String[] args) {
        defender df = new defender();
        df.properties();


    }
}

interface car{
    void properties();

}

class maruti implements car {
    public void properties(){
        System.out.println("average car");
    }

}

class defender implements car{
   public void properties(){
       System.out.println("offroading car and luxry");
    }

}
