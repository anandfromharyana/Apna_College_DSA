package Le.L20Recursion;

public class fibbonachi {
    public static int nfibbo(int n ){
        if (n == 0 ){
             return n ;
        }
        if (n== 1){
           return n ;
        }


        return nfibbo(n-1) + nfibbo(n-2)  ;
    }

    public static void main(String[] args) {
        System.out.println(nfibbo(40));
    }
}
