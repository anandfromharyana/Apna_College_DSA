package Le.L20Recursion;

public class friendsPairing {

    public static int frindpair(int n){

        if (n==1 || n==2){
            return n ;
        }

        return  frindpair(n-1) + (n-1)*frindpair(n-2);
    }
    public static void main(String[] args) {
        System.out.println(frindpair(4));

    }
}
