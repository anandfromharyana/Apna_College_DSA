package Le.wedone.Lect12;
// product

public class Product {

    public static int multi(int x , int y ){

        int ans = x*y ;

       // System.out.println(ans);
        return ans ;
    }

    public static void main(String[] args) {
        int x = 4 ;
        int y = 5 ;
        int pro = multi(x,y);

        System.out.println(pro);

    }
}
