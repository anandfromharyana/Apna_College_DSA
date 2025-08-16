package Le.wedone.Lect12;

public class dectoBin {

    public static void main(String[] args) {


        for(int i = 1 ; i <= 5 ; i++ ){
            for (int j = i ; j >0; j--){
                System.out.print(i);
            }

            System.out.println();
        }

        int number = 9 ;
        System.out.println(dec(number));


    }

    public  static  int dec(int num){


        int bin =  0;

        for (int i = 0 ; num > 0 ; i++){


            int rem = num % 2 ;
            num = num / 2 ;

            double a = 10 ;
            double b = i ;

            rem =  (int)Math.pow(a,b) * rem;

            bin = bin + rem ;

        }

         return bin  ;

    }

}
