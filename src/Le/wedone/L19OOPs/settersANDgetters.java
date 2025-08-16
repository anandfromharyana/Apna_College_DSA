package Le.wedone.L19OOPs;

public class settersANDgetters {
    public static void main(String[] args) {
        object car = new object() ;

        System.out.println(car.getmodel(6646));
        System.out.println(car.getname("asd"));
       // System.out.println(car.getClass());   this wiil give the details of the given class
    }
}

  class MyClass {
    private int value;

    public MyClass() {
        this(0); // Calls the parameterized constructor with a default value
    }

    public MyClass(int value) {
        this.value = value;
    }
}


   class object {
    int model = 2001 ;
    String name = "Mercides";

      int  getmodel(int  model){
          model =  this.model ;

        return    model ;
    }

      String getname(String name ){
        return  this.name  ;
    }
}
