package Le.wedone.L19OOPs;

public class supraduper {
    public static void main(String[] args) {
        billa b = new billa();
        System.out.println(b.color);




    }
}

class cat {
        String color = "dholi" ;
    cat(){
        System.out.println("meow");
    }
}

class billa extends cat {
    billa(){
    //        super();
//        super.
         color = "chabka aali" ;
        System.out.println("hupp");
    }
}