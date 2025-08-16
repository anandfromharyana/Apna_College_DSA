package Le.L20Recursion;

public class print1toN {
    public static void onetoN(int n ){
         if(n==1){
             System.out.println(1);
             return;
         }
        onetoN(n-1);
        System.out.println(n);

    }
    public static void main(String[] args) {
        int n = 10 ;
        onetoN(n);

    }
}
