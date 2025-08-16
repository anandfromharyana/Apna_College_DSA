package As.A20recursion;

public class intoString {

    public  static void conversion(int num , String str){
        String count[] = {"zero","one" , "two" , "three" , "four" , "five" , "six" , "seven" , "eight" , "nine"};
        if (num ==0 ){
            return ;
        }


        float x =  (float)num %  10 ;
        str =  count[(int) x]  + " "+ str   ;
        num = num/10 ;

        conversion(num , str);
        if (num == 0 ){
            System.out.println( (char)34 + str +(char)34);
        }


    }



    public static void main(String[] args) {
        int number = 2014 ;
        conversion(number , "");
//        float x =  (float)number % ( 10) ;
//        float x =  (float)number   / 10 ;
//        System.out.println((int) x);
    }
}
