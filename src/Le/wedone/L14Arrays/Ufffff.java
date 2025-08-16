package Le.wedone.L14Arrays;

public class Ufffff {

// time complexity is O(n²)

        public static void sum(int sum[]){

            int l = sum.length -1 ;
            int maxs = 0 ;

            int prefi [] = new int[sum.length];

            for (int i = 1 ; i <=prefi.length-1; i ++){
                prefi[i] = prefi[i-1] + sum[i];

            }



            for (int i = 0 ; i <= l ; i ++){
                for (int j = l ; j>=i; j -- ){

                    int total = i == 0? prefi[j] : prefi[j] - prefi[i-1];



//                    for (int k = j ; k >= i; k--)
//
//
//
//                        total = total + sum[k];
//                    System.out.print(total + " ");

                    if (total > maxs ){
                        maxs = total ;
                    }

                }
                //System.out.println();
            }
           // System.out.println();

            System.out.println(" max array sum : " + maxs);
        }



        public static void main(String[] args) {
            int sub[] = {  1,2,3,4,5 };
            sum(sub);

        }
    }




















//               System.out.print(sum[k]);
//                System.out.print(" ");

// System.out.print(sum[k] + " ");
