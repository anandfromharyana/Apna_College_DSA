package Le.L20Recursion;

public class TilesProblem {

   public static int tiling(int n) { // for 2*n tiles  and size of tile is 2*1

        // base case
        if (n==0 || n==1 ){
            return 1 ;
        }

        int verti = tiling(n-1) ;
        int hori = tiling(n-2) ;

        int ways = verti + hori ;

        return ways ;
    }

    public static void main(String[] args) {
        System.out.println(tiling(4));

    }
}
