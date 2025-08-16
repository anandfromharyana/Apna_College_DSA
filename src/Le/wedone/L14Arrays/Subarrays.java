package Le.wedone.L14Arrays;

// they are contigous array             ((n*(n/2))
//
//12345  1234 123 12 1
//2345 234  23 2
//345 34 3
//45 4
//5
//
//
//

public class Subarrays {

    public static void sub(int set[]) {
        int l = set.length - 1;
        int count = 0 ;
        int x = 1 ;

        for (int i = 0; i <= l; i++) {

            for (int j = l; j >= 0; j--) {

                for (int k = i; k >= j; k--) {

                    System.out.print("(" + set[k] + ")");

                    if (k == j ){
                        System.out.print(" ");

                    }
                }

            }
            count = count + x;
            x++;
            System.out.println();
        }
        System.out.println(" Total no. of subarrays : " + count);

    }

    public static void main(String[] args) {
        int arry[] = {1,2,3,4,5};

        sub(arry);

    }
}

//
//
//
//    public static void sub(int ary[]){
//        int l = ary.length - 1;
//        for (int i = l ; i >= 0 ; i --){
//
//            for (int j = i ; j >= l - i ; j--){
//
//                for (int k = i ; k >= j ; k-- ){
//
//                    System.out.print("(" + ary[k] + ")");
//
//                }
//                System.out.print(" ");
//
//            }
//            System.out.println();
//        }
//    }


//public class Subarrays {
//
//    public static void sub(int set[]){
//        int l = set.length - 1 ;
//
//        for (int i = l ; i >= 0; i--){
//
//            for (int j = i ; j >= 0  ; j--){
//
//                for (int k = j; k >= j-i ; k --){
//
//                    System.out.print("(" + set[k] + ")");
//                }
//                System.out.print(" ");
//            }
//            System.out.println();
//        }
//
//    }



