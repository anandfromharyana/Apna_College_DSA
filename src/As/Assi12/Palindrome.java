package As.Assi12;

// weather a number is palindrome or not ;

public class Palindrome {

    public static int palin(int num){
        int rev  =  0 ;

        for (int  i = 1 ; 0 < num ; i ++){
            int rem = num % 10 ;

//            double a = 10 ;
//            double b = i ;

            rev = rev * 10 + rem;
            num = num / 10 ;
        }


        return rev ;
    }

    public static void main(String[] args) {

        int num = 12121 ;
        int re = palin(num);

        if (num == re ){
            System.out.println(" it is palindrome ");
        }else {
            System.out.println(" not a palindrome");
        }
    }
}
