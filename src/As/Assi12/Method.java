package As.Assi12;
// write a method named i isEven that accepts an it argument . the method
// should retun true if argument is wvwn , or false otherwise . Also write a program to test your method

public class Method {

    public  static boolean isEeven (int a ) {
        boolean x = false;
        if (a % 2 == 0) {
            x = true ;
            System.out.println(x);
        }

        return x ;
    }

    public static void main(String[] args) {
        System.out.println(isEeven(5));
    }


}
