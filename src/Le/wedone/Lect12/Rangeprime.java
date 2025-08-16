package Le.wedone.Lect12;

public class Rangeprime {
    public static boolean prime(int n ){
        for (int i = 2 ; i <= Math.sqrt(n);i++){
            if (n%i==0){
                return false;
            }
        }

        return true;
    }

    public static void range(int n) {

        int a = 1 ;
        for (int i = 2 ; i<=n ; i++){

              if (prime(i) == true){
                  System.out.println(i);

                  a++;
              }
        } System.out.println("The total no. of prime number are :  "+a);

    }

    public static void main(String[] args) {
        range(20);
    }

}
