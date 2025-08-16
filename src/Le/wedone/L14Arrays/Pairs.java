package Le.wedone.L14Arrays;

public class Pairs {

    // time complexity = O(N²)

    public static void pair(int set[]){

        int l = set.length;
        int lim = l-1;

        int p = lim ;

        for (int i = 0 ; i <= lim ; i++){

            for (int j = i+ 1 ; j <= p ; j++  ){
                System.out.print( "("+set[i] +","+ set[j] +")");
            }
            System.out.println();

        }

    }


    public static void main(String[] args) {
        int ex[] = {2,4,6,8,10};
        pair(ex);
    }
}
