package As.A19OOPs;

public class praticevid {
    static class opd   {
        String str = " doctor " ;
    }

    public static void main(String[] args) {
        System.out.println("hi");
        egg e = new egg() ;     //
        nested ns = new egg() ; //    parent refrence >>> child object
        nested n = new nested(); //

    }
}

    class nested {
       String str = "hey , there !";

   }

   class egg extends nested{
       String etr = " aanda leo" ;
   }
