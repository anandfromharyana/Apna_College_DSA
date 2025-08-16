package Le.wedone.L14Arrays;

public class Sumsubarrays {

    public static void sum(int sum[]){

        int l = sum.length -1 ;
        int maxs = 0 ;
        for (int i = 0 ; i <= l ; i ++){
            for (int j = l ; j>=i; j -- ){

                int total = 0 ;
                 for (int k = j ; k >= i; k--)

//               System.out.print(sum[k]);
//                System.out.print(" ");


                 // System.out.print(sum[k] + " ");


               total = total + sum[k];
                System.out.print(total + " ");

                if (total > maxs ){
                    maxs = total ;
                }

            }
            System.out.println();
        }
        System.out.println();

        System.out.println(" max array sum : " + maxs);
    }



    public static void main(String[] args) {
        int sub[] = {1,-2,6,-1,3};
        sum(sub);

    }
}
