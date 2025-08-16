package Le.L20Recursion;

public class powerofN {

    public  static  int power(int num , int pow){

//        double no = Math.pow(num , pow/2) ;
//        if (pow==1){
//            return  num;
//        }
//
//        return no * no ;



    if(pow == 0){
        return 1 ;
    }
    int halfpower = power( num  , pow/2 ) ;
    int halfpoersqr = halfpower*halfpower;

    if (pow % 2 == 0){
        halfpoersqr = num*halfpoersqr;
    }
    return halfpoersqr;


//        if (pow == 1 ){
//            return num ;
//        }
//        return num*power(num,pow-1) ;
    }

    public static void main(String[] args) {
        int x = 2 ;
        int n = 10 ;
        System.out.println( power(x,n));
    }
}
