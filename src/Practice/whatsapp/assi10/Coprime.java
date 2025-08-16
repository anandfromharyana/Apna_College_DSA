package Practice.whatsapp.assi10;
// check weather the numbers are co prime or not

public class Coprime{

    // com prime means  their hcf are one


    public  static int hcf( int  x , int y ){
        int hcf = 1 ;
        int li = y ;

        for (int i = 2 ; i <= li ; i++ ){

            if (x % i == 0 && y % i == 0){

                hcf = hcf * i ;

                x = x / i ;
                y = y / i ;

                i = i - 1 ;

            }
        }
    return hcf ;
    }

    public static void main(String[] args) {

        int a = 11 ;
        int b = 12 ;
        int hf = hcf(a,b);

        if (hf == 1 ){
            System.out.println(" they are co prime");
        }else
        System.out.println( " they are not a co prime ");
    }






}



















//         pta nhi kya h ye , only true in 2 and 3

// {
//
//    public  static boolean Prime(int n )
//    {
//        boolean prime = true;
//        int i = 2 ;
//
//         while (i<=n){
//
//             if (i == n )
//             {
//                 return prime ;
//             }
//             else
//             {
//                 int rem = n % i ;
//                 if ( rem == 0 )
//                 {
//                     prime = false;
//                     return  prime ;
//                 }
//                 else
//                 {
//                     i++;
//                 }
//
//             }
//         }
//
//        return  prime ;
//
//    }
//
//    public static boolean coprime(int x , int y ) {
//        boolean check = true;
//
//        if (x - y == 1 || y - x == 1) {
//            if (Prime(x) == true) {
//
//                if (Prime(y) == true) {
//
//                    check = true;
//
//                    return check;
//                }
//
//            }
//
//        } else {
//            check = false;              //x - y != 1 || y - x != 1
//            return check;
//        }
//
//            return check;
//    }
//
//    public static void main(String[] args)
//    {
//        int a = 5 ;
//        int b = 3 ;
//
//       boolean cc = coprime(a,b);;
//        System.out.println(cc);
//    }
// }

