package Le.wedone.L14Arrays;

public class Largest {
    public static int large(int let[]){
        int l = let[0] ;
        int s = let[0];

        for (int i = 1 ; i < let.length ; i++){        //  complexity of time = O(n)

            if ( l <= let[i]){
                l = let[i];
            }

            if (s >= let[i]){
                s = let[i];

            }
        }
        System.out.println(" the smallest number is : "+s);
        System.out.print(" the largest number is : ");
        return  l ;
    }

    public static void main(String[] args) {

        int list[] = { 12,45,78,56,98,23,64,997,31,14,74,8,52,36,9};

        int big = large(list);

        System.out.println(big);

    }
}
