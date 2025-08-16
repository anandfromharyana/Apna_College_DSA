package Le.L20Recursion;

public class printTEN {
    public static void printt(int n ){

        if (n == 0 ){    // if there is no base case then this will be stack overflow condition in which lead to the program crashes
            return ;
        }

        System.out.println(n);
        printt(n-1);
    }

    public static void main(String[] args) {
        int n = 10 ;
        printt(n);
    }
}
