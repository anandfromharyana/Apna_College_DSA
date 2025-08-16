package Le.wedone.L19OOPs;

public class chaingconst {

    chaingconst (){

        System.out.println("this is chaining constructor ");
    }
    chaingconst (String str){
        this();
        System.out.println(str);
    }

    chaingconst(int x) {
        this("sdsf");
        System.out.println("inpput the integer value");
    }


    public static void main(String[] args) {
        chaingconst ch = new chaingconst(3) ;


    }
}


